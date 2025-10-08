package com.tencent.thumbplayer.caputure;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import com.tencent.thumbplayer.core.common.TPSystemInfo;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPThreadPool;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import je0.a;
import je0.c;

/* loaded from: classes15.dex */
public class TPSysPlayerImageCapture {
    private static final int EV_CAP_IMAGE = 1;
    private static final int EV_STOP_CAP_IMAGE = 2;
    private static final String TAG = "TPSysPlayerImageCapture";
    private static TPSysPlayerImageCapture gInstance;
    private byte _hellAccFlag_;
    private EventHandler mCapHandler;
    private HandlerThread mHandlerThread;
    private MediaMetadataRetriever mRetriever = null;
    private int mBaseID = 0;

    public interface CaptureMediaImageListener {
        void onCaptureFailed(int i16, int i17);

        void onCaptureSucceed(int i16, long j16, int i17, int i18, Bitmap bitmap, long j17);
    }

    public static class CaptureMsg {
        private AssetFileDescriptor assetFileDescriptor;
        private FileDescriptor fileDescriptor;
        private int height;

        /* renamed from: id, reason: collision with root package name */
        private int f202154id;
        protected CaptureMediaImageListener lis;
        private long positionMs;
        private String url;
        private int width;

        private CaptureMsg() {
        }
    }

    public class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IOException {
            int i16 = message.what;
            if (i16 == 1) {
                TPLogUtil.i(TPSysPlayerImageCapture.TAG, "eventHandler EV_CAP_IMAGE");
                TPSysPlayerImageCapture.this.doRealCaptureImage((CaptureMsg) message.obj);
            } else {
                if (i16 != 2) {
                    TPLogUtil.i(TPSysPlayerImageCapture.TAG, "eventHandler unknow msg");
                    return;
                }
                TPLogUtil.i(TPSysPlayerImageCapture.TAG, "eventHandler EV_STOP_CAP_IMAGE");
                if (TPSysPlayerImageCapture.this.mRetriever != null) {
                    TPSysPlayerImageCapture.this.mRetriever.release();
                    TPSysPlayerImageCapture.this.mRetriever = null;
                }
            }
        }
    }

    public static class TPSysImageCaptureParams {
        public AssetFileDescriptor assetFileDescriptor;
        public FileDescriptor fileDescriptor;
        public int height;
        public long positionMs;
        public String url;
        public int width;
    }

    private TPSysPlayerImageCapture() {
        this.mHandlerThread = null;
        this.mCapHandler = null;
        try {
            this.mHandlerThread = TPThreadPool.getInstance().obtainShareThread();
            this.mCapHandler = new EventHandler(this.mHandlerThread.getLooper());
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6);
            this.mCapHandler = new EventHandler(Looper.getMainLooper());
        }
    }

    public static synchronized TPSysPlayerImageCapture GetImageCaptureInstance() {
        if (gInstance == null) {
            gInstance = new TPSysPlayerImageCapture();
        }
        return gInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRealCaptureImage(CaptureMsg captureMsg) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                MediaMetadataRetriever mediaMetadataRetriever2 = this.mRetriever;
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                    this.mRetriever = null;
                }
                this.mRetriever = new MediaMetadataRetriever();
                if (captureMsg.fileDescriptor != null) {
                    this.mRetriever.setDataSource(captureMsg.fileDescriptor);
                } else if (captureMsg.assetFileDescriptor != null) {
                    this.mRetriever.setDataSource(captureMsg.assetFileDescriptor.getFileDescriptor(), captureMsg.assetFileDescriptor.getStartOffset(), captureMsg.assetFileDescriptor.getLength());
                } else {
                    this.mRetriever.setDataSource(captureMsg.url, new HashMap());
                }
                MediaMetadataRetriever mediaMetadataRetriever3 = this.mRetriever;
                long j16 = captureMsg.positionMs * 1000;
                a aVar = new a();
                ThreadLocal threadLocal = c.f279565a;
                aVar.c(2);
                aVar.c(Long.valueOf(j16));
                ie0.a.d(mediaMetadataRetriever3, aVar.b(), "com/tencent/thumbplayer/caputure/TPSysPlayerImageCapture", "doRealCaptureImage", "(Lcom/tencent/thumbplayer/caputure/TPSysPlayerImageCapture$CaptureMsg;)V", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                c.f279565a.set(aVar);
                Bitmap frameAtTime = mediaMetadataRetriever3.getFrameAtTime(((Long) aVar.a(0)).longValue(), ((Integer) c.a().a(1)).intValue());
                ie0.a.e(mediaMetadataRetriever3, frameAtTime, "com/tencent/thumbplayer/caputure/TPSysPlayerImageCapture", "doRealCaptureImage", "(Lcom/tencent/thumbplayer/caputure/TPSysPlayerImageCapture$CaptureMsg;)V", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (frameAtTime != null) {
                    captureMsg.lis.onCaptureSucceed(captureMsg.f202154id, captureMsg.positionMs, captureMsg.width, captureMsg.height, frameAtTime, jCurrentTimeMillis2);
                } else {
                    captureMsg.lis.onCaptureFailed(captureMsg.f202154id, TPGeneralError.FAILED);
                }
                mediaMetadataRetriever = this.mRetriever;
                if (mediaMetadataRetriever == null) {
                    return;
                }
            } catch (Exception e16) {
                TPLogUtil.e(TAG, e16);
                TPLogUtil.e(TAG, "doRealCaptureImage, Exception: " + e16.toString());
                captureMsg.lis.onCaptureFailed(captureMsg.f202154id, TPGeneralError.FAILED);
                mediaMetadataRetriever = this.mRetriever;
                if (mediaMetadataRetriever == null) {
                    return;
                }
            }
            mediaMetadataRetriever.release();
            this.mRetriever = null;
        } catch (Throwable th6) {
            MediaMetadataRetriever mediaMetadataRetriever4 = this.mRetriever;
            if (mediaMetadataRetriever4 != null) {
                mediaMetadataRetriever4.release();
                this.mRetriever = null;
            }
            throw th6;
        }
    }

    public int captureImageWithPosition(TPSysImageCaptureParams tPSysImageCaptureParams, CaptureMediaImageListener captureMediaImageListener) {
        TPLogUtil.i(TAG, "captureImageWithPosition, position: " + tPSysImageCaptureParams.positionMs + ", width: " + tPSysImageCaptureParams.width + ", height: " + tPSysImageCaptureParams.height);
        this.mBaseID = this.mBaseID + 1;
        if (!TextUtils.isEmpty(TPSystemInfo.getDeviceName()) && TPSystemInfo.getDeviceName().equals("Lenovo+K900")) {
            TPLogUtil.i(TAG, "captureImageWithPosition, Lenovo+K900 no incompatible");
            return -1;
        }
        CaptureMsg captureMsg = new CaptureMsg();
        captureMsg.f202154id = this.mBaseID;
        captureMsg.fileDescriptor = tPSysImageCaptureParams.fileDescriptor;
        captureMsg.assetFileDescriptor = tPSysImageCaptureParams.assetFileDescriptor;
        captureMsg.url = tPSysImageCaptureParams.url;
        captureMsg.positionMs = tPSysImageCaptureParams.positionMs;
        captureMsg.width = tPSysImageCaptureParams.width;
        captureMsg.height = tPSysImageCaptureParams.height;
        captureMsg.lis = captureMediaImageListener;
        Message message = new Message();
        message.what = 1;
        message.obj = captureMsg;
        if (!this.mCapHandler.sendMessage(message)) {
            TPLogUtil.i(TAG, "captureImageWithPosition, send msg failed ");
        }
        return this.mBaseID;
    }
}
