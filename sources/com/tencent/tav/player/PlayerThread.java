package com.tencent.tav.player;

import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.tav.Utils;
import com.tencent.tav.core.AssetExtension;
import com.tencent.tav.core.AudioCompositionDecoderTrack;
import com.tencent.tav.core.CGMathFunctions;
import com.tencent.tav.core.composition.VideoComposition;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.Filter;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.LookUpFilter;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.RenderContextParams;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.player.IPlayer;
import com.tencent.tav.report.PreviewReportSession;
import ie0.a;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import je0.c;
import t0.o;

/* loaded from: classes13.dex */
public class PlayerThread implements Handler.Callback {
    static final int ACTION_FINISH = -1;
    static final int ACTION_GET_TAV_EXTRA_INFO = 25;
    static final int ACTION_PAUSE = 3;
    static final int ACTION_PLAY = 2;
    static final int ACTION_PREPARE = 1;
    static final int ACTION_QUIT = 850;
    static final int ACTION_READ_SAMPLE = 12;
    static final int ACTION_READ_SNAP_SHOOT_BITMAP = 24;
    static final int ACTION_REFRESH_SURFACE = 26;
    static final int ACTION_RELEASE = 6;
    static final int ACTION_SEEK = 5;
    static final int ACTION_SEEK_PRE_SAMPLE = 9;
    static final int ACTION_SET_VOLUME = 7;
    static final int ACTION_STOP = 4;
    static final int ACTION_UPDATE_ALLPROPERTIES = 20;
    static final int ACTION_UPDATE_AUDIOCLIP_PROPERTIES = 22;
    static final int ACTION_UPDATE_AUDIOVOLUME_PROPERTIES = 23;
    static final int ACTION_UPDATE_COMPOSITION = 11;
    static final int ACTION_UPDATE_PROPERTIES = 10;
    static final int ACTION_UPDATE_SIZE = 21;
    static final int STATUS_FINISH = 3;
    static final int STATUS_INIT_CODEC = 2;
    static final int STATUS_NONE = 1;
    public static final String TAG = "PlayerThreadMain";
    private static final long UNIT_TIME = 1000;
    public static o map;
    private byte _hellAccFlag_;
    private AudioCompositionDecoderTrack aDecoderTrack;
    private boolean enableLut;
    private Filter filter;
    private CMTime frameDuration;
    private CGRect glViewportRect;
    private VideoComposition.RenderLayoutMode layoutMode;
    private Bitmap lutBitmap;
    private PlayerThreadAudio mAudioThread;
    private Surface mDisplayTarget;
    private boolean mLooper;
    private Handler mMainHandler;
    private boolean mPause;
    private Handler mPlayHandler;
    private CMTimeRange mPlayRange;
    private Player mPlayer;
    private PlayerItem mPlayerItem;
    private long mStartTime;
    private HandlerThread mThread;
    private OnGetTavExtraListener onGetTavExtraListener;
    private OnReadSnapShootListener onReadSnapShootListener;
    private RenderContext renderContext;
    private RenderContextParams renderContextParams;
    private CGSize renderSize;
    private PreviewReportSession reportSession;
    private CGSize surfaceSize;
    private IDecoderTrack vDecoderTrack;
    private volatile long lastSyncMessageId = 0;
    private long decoderConsumerTimeUs = 0;
    private CMTime mPosition = CMTime.CMTimeZero;
    private int mStatus = 1;
    private float rate = 1.0f;
    private volatile boolean mEnableScheduleNext = false;
    private long startTimeUsMark = getCurrentUsTime();

    /* renamed from: com.tencent.tav.player.PlayerThread$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PlayerThread.this.mLooper) {
                PlayerThread.this.syncAudioOtherMsg(2, null);
            }
        }
    }

    /* renamed from: com.tencent.tav.player.PlayerThread$2 */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$tav$core$composition$VideoComposition$RenderLayoutMode;

        static {
            int[] iArr = new int[VideoComposition.RenderLayoutMode.values().length];
            $SwitchMap$com$tencent$tav$core$composition$VideoComposition$RenderLayoutMode = iArr;
            try {
                iArr[VideoComposition.RenderLayoutMode.aspectFit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$tav$core$composition$VideoComposition$RenderLayoutMode[VideoComposition.RenderLayoutMode.aspectFill.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        o oVar = new o(10);
        map = oVar;
        oVar.g(1, "\u521d\u59cb\u5316");
        map.g(2, "\u64ad\u653e");
        map.g(3, "\u6682\u505c");
        map.g(4, "\u505c\u6b62");
        map.g(5, "\u62d6\u52a8");
        map.g(12, "\u8bfb\u53d6\u4e0b\u4e00\u5e27");
        map.g(6, "\u7ed3\u675f\u7ebf\u7a0b");
        map.g(26, "\u5237\u65b0\u6e32\u67d3");
    }

    public PlayerThread(IDecoderTrack iDecoderTrack, AudioCompositionDecoderTrack audioCompositionDecoderTrack, CGSize cGSize, Surface surface, Handler handler, Player player) {
        this.frameDuration = new CMTime(1L, 30);
        this.vDecoderTrack = iDecoderTrack;
        this.aDecoderTrack = audioCompositionDecoderTrack;
        this.mDisplayTarget = surface;
        this.mMainHandler = handler;
        this.renderSize = cGSize;
        if (iDecoderTrack != null) {
            this.frameDuration = iDecoderTrack.getFrameDuration();
        }
        this.mPlayer = player;
        this.mPlayerItem = player.getCurrentItem();
        initThread();
    }

    private void applyViewport() {
        CGRect cGRect;
        RenderContext renderContext = this.renderContext;
        if (renderContext == null || (cGRect = this.glViewportRect) == null || cGRect.origin == null || cGRect.size == null) {
            return;
        }
        renderContext.updateViewport(cGRect);
    }

    private String catLog(int i16) {
        String str = (String) map.e(i16, null);
        return TextUtils.isEmpty(str) ? String.valueOf(i16) : str;
    }

    private void checkCopyPixelBuffer(CMTime cMTime) {
        if (this.onReadSnapShootListener != null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.renderContext.width() * this.renderContext.height() * 4);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocateDirect.rewind();
            GLES20.glReadPixels(0, 0, this.renderContext.width(), this.renderContext.height(), NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferAllocateDirect);
            int iWidth = this.renderContext.width();
            int iHeight = this.renderContext.height();
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(iHeight));
            arrayList.add(Integer.valueOf(iWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/tav/player/PlayerThread", "checkCopyPixelBuffer", "(Lcom/tencent/tav/coremedia/CMTime;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            a.e(obj, bitmapCreateBitmap, "com/tencent/tav/player/PlayerThread", "checkCopyPixelBuffer", "(Lcom/tencent/tav/coremedia/CMTime;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            byteBufferAllocateDirect.rewind();
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
            this.onReadSnapShootListener.onSuccess(Utils.flipYBitmap(bitmapCreateBitmap), cMTime);
            this.onReadSnapShootListener = null;
        }
    }

    private long getCurrentUsTime() {
        return System.nanoTime() / 1000;
    }

    private CMTime getLastSeekPosAndRemoveOther() throws NoSuchFieldException, SecurityException {
        CMTime cMTime = CMTime.CMTimeInvalid;
        MessageQueue queue = this.mPlayHandler.getLooper().getQueue();
        Field declaredField = MessageQueue.class.getDeclaredField("mMessages");
        declaredField.setAccessible(true);
        Message message = (Message) declaredField.get(queue);
        ArrayList arrayList = new ArrayList();
        while (message != null) {
            if (message.what == 5) {
                Object obj = message.obj;
                if (obj instanceof PlayerMessage) {
                    cMTime = (CMTime) ((PlayerMessage) obj).bizMsg1;
                    arrayList.add(message);
                }
                Field declaredField2 = Message.class.getDeclaredField("next");
                declaredField2.setAccessible(true);
                message = (Message) declaredField2.get(message);
            }
            if (message.getTarget() == this.mPlayHandler) {
                break;
            }
            Field declaredField22 = Message.class.getDeclaredField("next");
            declaredField22.setAccessible(true);
            message = (Message) declaredField22.get(message);
        }
        if (cMTime != CMTime.CMTimeInvalid) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Message message2 = (Message) it.next();
                this.mPlayHandler.removeMessages(message2.what, message2.obj);
            }
        }
        return cMTime;
    }

    private long getWaitTime(CMTime cMTime, boolean z16, boolean z17) {
        long timeUs = this.frameDuration.getTimeUs();
        long timeUs2 = cMTime.getTimeUs();
        if (z16 || z17) {
            Logger.d("PlayerThreadMain", "getWaitTime - 0 " + z16 + "  |  " + z17);
            return 0L;
        }
        long jAbs = (long) (timeUs / Math.abs(this.rate));
        long j16 = jAbs - this.decoderConsumerTimeUs;
        Logger.v("PlayerThreadMain", "getWaitTime--position-->" + timeUs2 + " rate = " + this.rate + "--decoderConsumerTimeUs-->" + this.decoderConsumerTimeUs + "--frameDurationMs-->" + timeUs + "--realTime-->" + jAbs + "--nextFrameTime-->" + (timeUs2 + jAbs) + "--sleepTime-->" + j16 + "  mStartTime = " + this.mStartTime);
        return j16;
    }

    private void initDecoderTrack(Object obj) {
        CGSize cGSize;
        if (this.renderContext == null && this.mDisplayTarget != null) {
            RenderContextParams renderContextParams = this.renderContextParams;
            EGLContext eGLContext = (renderContextParams == null || !(renderContextParams.getParam("share_context") instanceof EGLContext)) ? null : (EGLContext) this.renderContextParams.getParam("share_context");
            if (eGLContext != null) {
                CGSize cGSize2 = this.surfaceSize;
                this.renderContext = new RenderContext((int) cGSize2.width, (int) cGSize2.height, this.mDisplayTarget, eGLContext);
            } else {
                CGSize cGSize3 = this.surfaceSize;
                this.renderContext = new RenderContext((int) cGSize3.width, (int) cGSize3.height, this.mDisplayTarget);
            }
            this.renderContext.setParams(this.renderContextParams);
        }
        VideoComposition videoComposition = this.mPlayerItem.getVideoComposition();
        if (videoComposition != null) {
            this.renderSize = videoComposition.getRenderSize();
            this.layoutMode = videoComposition.getRenderLayoutMode();
        }
        RenderContext renderContext = this.renderContext;
        if (renderContext != null && (cGSize = this.renderSize) != null) {
            renderContext.setHeight((int) cGSize.height);
            this.renderContext.setWidth((int) this.renderSize.width);
        }
        initViewport();
        updateProgressPreNextAction(this.mPosition);
        IDecoderTrack iDecoderTrack = this.vDecoderTrack;
        if (iDecoderTrack != null) {
            try {
                iDecoderTrack.setFrameRate((int) (r5.timeScale / this.frameDuration.getValue()));
                this.vDecoderTrack.start(this.renderContext);
                if (!this.mLooper) {
                    if (this.mPosition == CMTime.CMTimeInvalid) {
                        this.mPosition = this.vDecoderTrack.getDuration();
                    }
                    this.vDecoderTrack.seekTo(this.mPosition, false, true);
                    readSample(-1);
                }
                onCompositionUpdate(obj, true);
                Logger.v("PlayerThreadMain", "prepare: init codec-->" + Thread.currentThread().getName() + "--vDecoderTrack-->" + this.vDecoderTrack);
            } catch (Exception e16) {
                Logger.v("PlayerThreadMain", "init composition cause exception: " + e16);
                this.vDecoderTrack.release();
                this.vDecoderTrack = null;
                onCompositionUpdate(obj, false);
            }
        } else {
            onCompositionUpdate(obj, false);
        }
        AudioCompositionDecoderTrack audioCompositionDecoderTrack = this.aDecoderTrack;
        if (audioCompositionDecoderTrack != null) {
            audioCompositionDecoderTrack.start();
            this.aDecoderTrack.seekTo(this.mPosition, false, false);
        }
        updateStatus(2);
        synAudioComposition();
        notifyProgressChange();
    }

    private void initThread() {
        HandlerThread handlerThread = new HandlerThread("PlayerVideoThread");
        this.mThread = handlerThread;
        handlerThread.start();
        this.mPlayHandler = new Handler(this.mThread.getLooper(), this);
        this.mAudioThread = new PlayerThreadAudio(this.aDecoderTrack, this.mMainHandler, getPlayHandler());
    }

    private void initViewport() {
        CGSize cGSize = this.renderSize;
        if (cGSize == null) {
            cGSize = this.surfaceSize;
        }
        if (this.layoutMode == null) {
            this.glViewportRect = CGMathFunctions.initGLViewportDefault(this.surfaceSize, cGSize);
        } else {
            initViewportByLayoutMode(cGSize);
        }
        applyViewport();
        this.mMainHandler.obtainMessage(3, this.glViewportRect).sendToTarget();
    }

    private void initViewportByLayoutMode(CGSize cGSize) {
        int i16 = AnonymousClass2.$SwitchMap$com$tencent$tav$core$composition$VideoComposition$RenderLayoutMode[this.layoutMode.ordinal()];
        if (i16 == 1) {
            this.glViewportRect = CGMathFunctions.initGLViewportFit(this.surfaceSize, cGSize);
        } else if (i16 != 2) {
            this.glViewportRect = CGMathFunctions.initGLViewportDefault(this.surfaceSize, cGSize);
        } else {
            this.glViewportRect = CGMathFunctions.initGLViewportFill(this.surfaceSize, cGSize);
        }
    }

    private void isNeedEnsureLooper(int i16) {
        if (i16 == 2) {
            this.mLooper = true;
        }
    }

    private boolean needNotifyProgressChange() throws NoSuchFieldException, SecurityException {
        try {
            MessageQueue queue = this.mPlayHandler.getLooper().getQueue();
            Field declaredField = MessageQueue.class.getDeclaredField("mMessages");
            declaredField.setAccessible(true);
            Message message = (Message) declaredField.get(queue);
            if (message != null) {
                int i16 = message.what;
                if (i16 == 3 || i16 == 4 || i16 == 1 || i16 == ACTION_QUIT || i16 == 6) {
                    return false;
                }
            }
            return true;
        } catch (Exception e16) {
            Logger.e("PlayerThreadMain", "needNotifyProgressChange", e16);
            return false;
        }
    }

    private void notifyProgressChange() {
        if (needNotifyProgressChange()) {
            this.mMainHandler.obtainMessage(2, this.mPosition).sendToTarget();
        }
    }

    private void notifyStatus(IPlayer.PlayerStatus playerStatus, String str) {
        this.mMainHandler.obtainMessage(1, new PlayerStatusMsg(playerStatus, str)).sendToTarget();
    }

    private void onCompositionUpdate(Object obj, boolean z16) {
        if (obj instanceof OnCompositionUpdateListener) {
            ((OnCompositionUpdateListener) obj).onUpdated(this.mPlayer, z16);
        }
    }

    private void pause() {
        this.mLooper = false;
        this.mPause = true;
        enableScheduleNext(false);
        removePendingMessage(12);
        notifyStatus(IPlayer.PlayerStatus.PAUSED, "");
    }

    private void play() {
        int i16 = this.mStatus;
        if (i16 == 1) {
            if (this.vDecoderTrack == null && this.aDecoderTrack == null) {
                return;
            }
            sendMessage(1, "not can play");
            sendMessage(2, "not can play");
            return;
        }
        if (i16 == 3) {
            IDecoderTrack iDecoderTrack = this.vDecoderTrack;
            if (iDecoderTrack != null) {
                if (this.mPosition.smallThan(iDecoderTrack.getDuration())) {
                    this.vDecoderTrack.seekTo(this.mPosition, false, true);
                } else {
                    this.vDecoderTrack.seekTo(CMTime.CMTimeZero, false, true);
                }
            }
            updateStatus(2);
        }
        removePendingMessage(12);
        this.mLooper = true;
        enableScheduleNext(true);
        sendMessage(12, 2, AssetExtension.SCENE_PLAY);
        notifyStatus(IPlayer.PlayerStatus.PLAYING, "");
        Logger.v("PlayerThreadMain", "playm() called start play-->" + this.mStatus);
    }

    private void playerFinish() {
        Logger.d("PlayerThreadMain", "playFinish");
        IDecoderTrack iDecoderTrack = this.vDecoderTrack;
        updateProgressPreNextAction(iDecoderTrack != null ? iDecoderTrack.getDuration() : this.mPlayer.duration());
        notifyProgressChange();
        updateStatus(3);
        syncAudioOtherMsg(-1, null);
        IDecoderTrack iDecoderTrack2 = this.vDecoderTrack;
        if (iDecoderTrack2 != null) {
            iDecoderTrack2.seekTo(CMTime.CMTimeZero, false, true);
        }
        this.mStartTime = 0L;
        this.mLooper = false;
        notifyStatus(IPlayer.PlayerStatus.FINISHED, "");
    }

    private void prepare(Object obj) {
        if (this.mStatus == 1) {
            initDecoderTrack(obj);
            enableScheduleNext(true);
        } else {
            sendMessage(4, Boolean.FALSE, "prepare");
            sendMessage(1, obj, "prepare");
        }
    }

    private void readSample(int i16) {
        readSample(i16, (this.mAudioThread.lastSyncMessgeId > this.lastSyncMessageId ? 1 : (this.mAudioThread.lastSyncMessgeId == this.lastSyncMessageId ? 0 : -1)) == 0 ? this.mAudioThread.getCurrentPlayingState() : CMTime.CMTimeInvalid);
    }

    private CMSampleBuffer readSampleBuffer(int i16, CMTime cMTime, CMTime cMTime2) {
        if (i16 == 5) {
            return this.vDecoderTrack.seekTo(cMTime, true, true);
        }
        CMTime cMTimeMulti = this.frameDuration.multi(this.rate);
        if (cMTime2.smallThan(cMTime.sub(cMTimeMulti.multi(3.0f)))) {
            Logger.v("PlayerThreadMain", "readSampleBuffer: sampleTime = // " + cMTime2.add(this.frameDuration));
            return this.vDecoderTrack.readSample(cMTime.divide(cMTimeMulti).multi(cMTimeMulti));
        }
        if (!cMTime2.bigThan(cMTime.add(cMTimeMulti)) || !cMTime.bigThan(CMTime.CMTimeZero) || !this.mAudioThread.isFinished()) {
            Logger.v("PlayerThreadMain", "readSampleBuffer: sampleTime = " + cMTime2.add(cMTimeMulti));
            return this.vDecoderTrack.readSample(cMTime2.add(cMTimeMulti));
        }
        syncAudioOtherMsg(2, cMTime2);
        Logger.v("PlayerThreadMain", "readSampleBuffer: sampleTime = /// " + cMTime2.add(cMTimeMulti));
        return this.vDecoderTrack.readSample(cMTimeMulti);
    }

    private void refreshSurface(Callback callback) {
        if (this.mStatus == 1) {
            return;
        }
        if (this.vDecoderTrack != null) {
            removePendingMessage(12, 26);
            IDecoderTrack iDecoderTrack = this.vDecoderTrack;
            renderSampleBuffer(iDecoderTrack.readSample(iDecoderTrack.getCurrentSampleTime()));
        }
        if (callback != null) {
            callback.call();
        }
    }

    private void release(Message message) {
        Logger.d("PlayerThreadMain", "release player - " + this);
        this.renderContext.makeCurrent();
        Object obj = message.obj;
        if (obj instanceof PlayerMessage) {
            Object obj2 = ((PlayerMessage) obj).bizMsg1;
            if (obj2 instanceof Runnable) {
                ((Runnable) obj2).run();
            }
        }
        removePendingMessage(new int[0]);
        releaseAudioThread(message.what, message.obj);
        updateStatus(1);
        PreviewReportSession previewReportSession = this.reportSession;
        if (previewReportSession != null) {
            previewReportSession.flush();
            this.reportSession = null;
        }
    }

    private void releaseAudioThread(int i16, Object obj) {
        if (i16 == 6) {
            this.lastSyncMessageId = System.currentTimeMillis();
            Logger.d("PlayerThreadMain", "releaseAudioThread SyncMessageId = " + this.lastSyncMessageId + "  action = " + i16 + "  obj =  " + obj);
            this.mAudioThread.sendMessage(i16, obj, "syncAudioStatus", this.lastSyncMessageId);
        }
    }

    private void releaseComposition() {
        if (this.vDecoderTrack == null) {
            return;
        }
        if (this.mPlayerItem.getCustomVideoCompositor() != null) {
            this.mPlayerItem.getCustomVideoCompositor().release();
        }
        this.vDecoderTrack.release();
        this.aDecoderTrack.release();
    }

    private void removePendingMessage(int... iArr) {
        StringBuilder sb6 = new StringBuilder("handleMessage() called with: removeInt = [");
        sb6.append(iArr.length == 0 ? "null" : Integer.valueOf(iArr[0]));
        sb6.append("]");
        Logger.v("PlayerThreadMain", sb6.toString());
        if (iArr.length != 0) {
            for (int i16 : iArr) {
                this.mPlayHandler.removeMessages(i16);
            }
            return;
        }
        synchronized (this.mPlayHandler) {
            if (this.mPlayHandler.hasMessages(ACTION_QUIT)) {
                this.mPlayHandler.removeCallbacksAndMessages(null);
                this.mPlayHandler.sendEmptyMessage(ACTION_QUIT);
            } else {
                this.mPlayHandler.removeCallbacksAndMessages(null);
            }
        }
    }

    private void renderSampleBuffer(CMSampleBuffer cMSampleBuffer) {
        Logger.v("PlayerThreadMain", "renderSampleBuffer() called with: sampleBuffer = [" + cMSampleBuffer + "]");
        if (cMSampleBuffer.getTextureInfo() != null) {
            if (this.filter == null) {
                if (this.enableLut) {
                    this.filter = new LookUpFilter(this.lutBitmap);
                } else {
                    this.filter = new Filter();
                }
                this.filter.setRendererWidth(this.renderContext.width());
                this.filter.setRendererHeight(this.renderContext.height());
            }
            this.renderContext.makeCurrent();
            TextureInfo textureInfo = cMSampleBuffer.getTextureInfo();
            OnGetTavExtraListener onGetTavExtraListener = this.onGetTavExtraListener;
            if (onGetTavExtraListener != null) {
                onGetTavExtraListener.getTextureInfo(textureInfo);
                return;
            }
            applyViewport();
            this.filter.setBgColor(this.mPlayer.getBgColor());
            this.filter.applyFilter(textureInfo, null, textureInfo.getTextureMatrix());
            checkCopyPixelBuffer(cMSampleBuffer.getTime());
            this.renderContext.setPresentationTime(cMSampleBuffer.getTime().getTimeUs());
            this.renderContext.swapBuffers();
        }
    }

    private void scheduleNextWork(long j16) {
        if (!this.mEnableScheduleNext) {
            Logger.i("PlayerThreadMain", "disable scheduleNextWork ignore");
            return;
        }
        long j17 = j16 / 1000;
        if (j17 <= 0) {
            sendMessage(12, "schedule next");
            return;
        }
        Logger.v("scheduleNextWork", "waitTime" + j17);
        sendMessageDelay(12, j17, "schedule next");
    }

    private void seek(CMTime cMTime) {
        if (this.mStatus == 1) {
            return;
        }
        CMTime lastSeekPosAndRemoveOther = CMTime.CMTimeInvalid;
        try {
            lastSeekPosAndRemoveOther = getLastSeekPosAndRemoveOther();
        } catch (Exception e16) {
            Logger.e("PlayerThreadMain", "getLastSeekPosAndRemoveOther", e16);
        }
        if (lastSeekPosAndRemoveOther.getValue() > -1) {
            cMTime = lastSeekPosAndRemoveOther;
        }
        if (this.vDecoderTrack == null) {
            syncAudioOtherMsg(5, cMTime);
            return;
        }
        removePendingMessage(12);
        this.mPosition = cMTime;
        notifyProgressChange();
        syncAudioOtherMsg(3, cMTime);
        syncAudioOtherMsg(5, cMTime);
        readSample(5, cMTime);
        this.mPlayHandler.postDelayed(new Runnable() { // from class: com.tencent.tav.player.PlayerThread.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (PlayerThread.this.mLooper) {
                    PlayerThread.this.syncAudioOtherMsg(2, null);
                }
            }
        }, 10L);
    }

    private void seekPreSample() {
        CMTime currentSampleTime = this.vDecoderTrack.getCurrentSampleTime();
        if (currentSampleTime != CMTime.CMTimeInvalid) {
            seek(currentSampleTime);
        }
    }

    private void stop(boolean z16) {
        releaseComposition();
        Filter filter = this.filter;
        if (filter != null) {
            filter.release();
            this.filter = null;
        }
        this.mStartTime = 0L;
        enableScheduleNext(false);
        updateStatus(1);
        if (z16) {
            notifyStatus(IPlayer.PlayerStatus.STOPPED, "");
            removePendingMessage(new int[0]);
            this.mLooper = false;
        }
    }

    private void synAudioComposition() {
        if (this.aDecoderTrack != null) {
            this.lastSyncMessageId = System.currentTimeMillis();
            Logger.d("PlayerThreadMain", "synAudioComposition SyncMessageId = " + this.lastSyncMessageId);
            this.mAudioThread.sendMessage(1, null, "syncAudioStatus composition", this.lastSyncMessageId);
        }
    }

    public void syncAudioOtherMsg(int i16, Object obj) {
        if (i16 == 3 || i16 == 2 || i16 == 4 || i16 == 6 || i16 == 7 || i16 == -1 || i16 == 5) {
            this.lastSyncMessageId = System.currentTimeMillis();
            Logger.d("PlayerThreadMain", "syncAudioOtherMsg SyncMessageId = " + this.lastSyncMessageId + "  action = " + i16 + "  obj = " + obj);
            this.mAudioThread.sendMessage(i16, obj, "syncAudioStatus", this.lastSyncMessageId);
        }
    }

    private void syncAudioProgress() {
        AudioCompositionDecoderTrack audioCompositionDecoderTrack = this.aDecoderTrack;
        if (audioCompositionDecoderTrack != null) {
            if (!this.mPosition.equalsTo(audioCompositionDecoderTrack.getCurrentSampleTime())) {
                this.mPosition = this.aDecoderTrack.getCurrentSampleTime();
                notifyProgressChange();
            }
            if (this.mAudioThread.isFinished()) {
                Logger.v("PlayerThreadMain", "processFrame() called with: finish");
                playerFinish();
            } else if (this.mLooper) {
                scheduleNextWork(30L);
                this.mPause = false;
            }
        }
    }

    private void udpateAudioVolumeProperties() {
    }

    private void updateAllProperties() {
    }

    private void updateAudioClipsProperties() {
        AudioCompositionDecoderTrack audioCompositionDecoderTrack = this.aDecoderTrack;
        if (audioCompositionDecoderTrack != null) {
            audioCompositionDecoderTrack.release();
        }
        AudioCompositionDecoderTrack audioCompositionDecoderTrackInitAudioCompositionDecoderTrack = this.mPlayerItem.initAudioCompositionDecoderTrack();
        this.aDecoderTrack = audioCompositionDecoderTrackInitAudioCompositionDecoderTrack;
        audioCompositionDecoderTrackInitAudioCompositionDecoderTrack.start();
        this.mAudioThread.update(this.aDecoderTrack);
        if (this.mLooper) {
            syncAudioOtherMsg(2, this.mPosition);
        }
    }

    private void updateComposition(Object obj) {
        if (obj instanceof PlayerItem) {
            PlayerItem playerItem = (PlayerItem) obj;
            this.vDecoderTrack = playerItem.getRealDecoderTrack();
            this.aDecoderTrack = playerItem.getAudioCompositionDecoderTrack();
            this.mPlayerItem = playerItem;
        }
        IDecoderTrack iDecoderTrack = this.vDecoderTrack;
        if (iDecoderTrack != null) {
            this.frameDuration = iDecoderTrack.getFrameDuration();
        }
        this.mAudioThread.update(this.aDecoderTrack);
    }

    private void updateProgressPreNextAction(CMTime cMTime) {
        this.mPosition = cMTime;
    }

    private void updateProperties() {
    }

    private void updateStatus(int i16) {
        this.mStatus = i16;
    }

    public void bindSurface(IDecoderTrack iDecoderTrack, PlayerLayer playerLayer) {
        this.mDisplayTarget = playerLayer.surface;
        this.vDecoderTrack = iDecoderTrack;
        this.surfaceSize = new CGSize(playerLayer.surfaceWidth, playerLayer.surfaceHeight);
        sendMessage(1, "bind surface");
    }

    public void cancelAllPendingSeeks() {
        removePendingMessage(5);
    }

    public void enableScheduleNext(boolean z16) {
        this.mEnableScheduleNext = z16;
    }

    public CGRect getGlViewportRect() {
        return this.glViewportRect;
    }

    public Handler getPlayHandler() {
        return this.mPlayHandler;
    }

    public CMTime getPosition() {
        return this.mPosition;
    }

    public RenderContextParams getRenderContextParams() {
        return this.renderContextParams;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Callback callback;
        Object obj2 = message.obj;
        PlayerMessage playerMessage = obj2 == null ? null : (PlayerMessage) obj2;
        if (playerMessage != null) {
            obj = playerMessage.bizMsg1;
            callback = playerMessage.callback;
        } else {
            obj = null;
            callback = null;
        }
        int i16 = message.what;
        if (i16 != 2) {
            syncAudioOtherMsg(i16, obj2);
        }
        StringBuilder sb6 = new StringBuilder("handleMessage() called with: msg = [");
        sb6.append(catLog(message.what));
        sb6.append("]--obj-->");
        sb6.append(obj);
        sb6.append("--from-->");
        sb6.append(playerMessage == null ? null : playerMessage.form);
        Logger.v("PlayerThreadMain", sb6.toString());
        if (this.mThread == null) {
            return false;
        }
        try {
            int i17 = message.what;
            if (i17 != ACTION_QUIT) {
                switch (i17) {
                    case 1:
                        prepare(obj);
                        break;
                    case 2:
                        play();
                        break;
                    case 3:
                        pause();
                        break;
                    case 4:
                        stop(obj == null ? false : ((Boolean) obj).booleanValue());
                        break;
                    case 5:
                        seek((CMTime) obj);
                        break;
                    case 6:
                        release(message);
                        break;
                    default:
                        switch (i17) {
                            case 9:
                                seekPreSample();
                                break;
                            case 10:
                                updateProperties();
                                break;
                            case 11:
                                UpdateCompositionMessage updateCompositionMessage = (UpdateCompositionMessage) obj;
                                stop(true);
                                releaseComposition();
                                if (updateCompositionMessage != null) {
                                    updateComposition(updateCompositionMessage.playerItem);
                                    prepare(updateCompositionMessage.updateListener);
                                    break;
                                }
                                break;
                            case 12:
                                if (this.mPlayRange != null && !this.mPosition.add(this.frameDuration).smallThan(this.mPlayRange.getEnd())) {
                                    seek(this.mPlayRange.getStart());
                                    break;
                                } else if (this.mEnableScheduleNext) {
                                    readSample(obj == null ? 0 : ((Integer) obj).intValue());
                                    break;
                                }
                                break;
                            default:
                                switch (i17) {
                                    case 20:
                                        updateAllProperties();
                                        break;
                                    case 21:
                                        if (obj instanceof CGSize) {
                                            this.surfaceSize = (CGSize) obj;
                                            initViewport();
                                            break;
                                        }
                                        break;
                                    case 22:
                                        updateAudioClipsProperties();
                                        break;
                                    case 23:
                                        udpateAudioVolumeProperties();
                                        break;
                                    case 24:
                                        if (obj instanceof OnReadSnapShootListener) {
                                            this.onReadSnapShootListener = (OnReadSnapShootListener) obj;
                                            break;
                                        }
                                        break;
                                    case 25:
                                        if (obj instanceof OnGetTavExtraListener) {
                                            this.onGetTavExtraListener = (OnGetTavExtraListener) obj;
                                            break;
                                        }
                                        break;
                                    case 26:
                                        refreshSurface((Callback) obj);
                                        break;
                                }
                        }
                }
            } else {
                Logger.i("PlayerThreadMain", "quit: PlayerThreadMain " + this);
                removePendingMessage(new int[0]);
                this.mThread.quit();
                this.mThread = null;
                this.vDecoderTrack.release();
                this.aDecoderTrack.release();
                this.renderContext.release();
                this.renderContext = null;
                this.vDecoderTrack = null;
                this.aDecoderTrack = null;
                this.mPlayHandler.removeCallbacksAndMessages(null);
            }
            if (callback != null) {
                callback.call();
            }
            return true;
        } catch (Exception e16) {
            Logger.v("PlayerThreadMain", "player error:" + Log.getStackTraceString(e16));
            return false;
        }
    }

    public boolean hasMessage(int i16) {
        Handler handler = this.mPlayHandler;
        if (handler == null || this.mThread == null) {
            return false;
        }
        return handler.hasMessages(i16);
    }

    public void removePendingUpdateCompositionMessage() {
        removePendingMessage(11);
    }

    public void removeReadSampleMessage() {
        if (this.mStatus == 1 || this.vDecoderTrack == null) {
            return;
        }
        removePendingMessage(12, 26);
    }

    public void sendMessage(int i16, Object obj, String str, Callback callback) {
        Logger.d("PlayerThreadMain", "sendMessage() called with: what = [" + catLog(i16) + "], obj = [" + obj + "], from = [" + str + "]");
        Handler handler = this.mPlayHandler;
        if (handler == null || this.mThread == null) {
            return;
        }
        handler.obtainMessage(i16, new PlayerMessage(obj, str, System.currentTimeMillis(), callback)).sendToTarget();
    }

    public void sendMessageDelay(int i16, long j16, String str) {
        Logger.v("PlayerThreadMain", "sendMessageDelay() called with: what = [" + catLog(i16) + "], delay = [" + j16 + "], from = [" + str + "]");
        if (this.mPlayHandler != null) {
            Message message = new Message();
            message.what = i16;
            message.obj = new PlayerMessage(null, str, System.currentTimeMillis());
            this.mPlayHandler.sendMessageDelayed(message, j16);
        }
    }

    public void setEnableLut(boolean z16, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            this.enableLut = false;
            return;
        }
        this.enableLut = z16;
        this.lutBitmap = bitmap;
        Filter filter = this.filter;
        if (filter == null || !(filter instanceof LookUpFilter)) {
            return;
        }
        ((LookUpFilter) filter).setUseLut(z16, bitmap);
    }

    public void setFrameDuration(CMTime cMTime) {
        this.frameDuration = cMTime;
    }

    public void setPlayRange(CMTimeRange cMTimeRange) {
        this.mPlayRange = cMTimeRange;
    }

    public void setRate(float f16) {
        this.rate = f16;
        this.mAudioThread.setRate(f16);
    }

    public void setRenderContextParams(RenderContextParams renderContextParams) {
        this.renderContextParams = renderContextParams;
        RenderContext renderContext = this.renderContext;
        if (renderContext != null) {
            renderContext.setParams(renderContextParams);
        }
    }

    public void updatePositionRightAway(CMTime cMTime) {
        this.mPosition = cMTime;
    }

    private void readSample(int i16, CMTime cMTime) {
        CMSampleBuffer sampleBuffer;
        long jNanoTime;
        if (this.vDecoderTrack == null) {
            syncAudioProgress();
            return;
        }
        if (this.reportSession == null) {
            this.reportSession = new PreviewReportSession();
        }
        try {
            long timeUs = this.frameDuration.divide(this.rate).getTimeUs() - (getCurrentUsTime() - this.startTimeUsMark);
            if (timeUs > 0) {
                Thread.sleep(timeUs / 1000);
            }
        } catch (Throwable th6) {
            Logger.e("PlayerThreadMain", "readSample", th6);
        }
        this.startTimeUsMark = getCurrentUsTime();
        isNeedEnsureLooper(i16);
        CMSampleState cMSampleState = new CMSampleState();
        CMTime currentSampleTime = this.vDecoderTrack.getCurrentSampleTime();
        Logger.v("PlayerThreadMain", "readSample[" + i16 + "] lastPosition = " + currentSampleTime + " syncPlayingTime = " + cMTime);
        if (i16 == 2) {
            syncAudioOtherMsg(2, currentSampleTime);
        }
        if (i16 != 5 && !this.mEnableScheduleNext) {
            Logger.i("PlayerThreadMain", "disable schedule next, ignore this readSample");
            return;
        }
        try {
            this.renderContext.makeCurrent();
            long jNanoTime2 = System.nanoTime();
            sampleBuffer = readSampleBuffer(i16, cMTime, currentSampleTime);
            jNanoTime = System.nanoTime() - jNanoTime2;
        } catch (Exception e16) {
            Logger.e("PlayerThreadMain", "readSample", e16);
            if (e16 instanceof IllegalStateException) {
                notifyStatus(IPlayer.PlayerStatus.ERROR, "\u89e3\u7801\u5f02\u5e38");
                return;
            }
        }
        if (i16 != 5 && !this.mEnableScheduleNext) {
            Logger.i("PlayerThreadMain", "disable schedule next, ignore this render");
            return;
        }
        long jNanoTime3 = System.nanoTime();
        renderSampleBuffer(sampleBuffer);
        this.reportSession.tickPreview(jNanoTime, System.nanoTime() - jNanoTime3);
        cMSampleState = sampleBuffer.getState();
        this.vDecoderTrack.asyncReadNextSample(cMSampleState.getTime().add(new CMTime(1L, cMSampleState.getTime().timeScale)));
        this.decoderConsumerTimeUs = getCurrentUsTime() - this.startTimeUsMark;
        Logger.v("PlayerThreadMain", "readSample() called with: messageId = [" + i16 + "]--currentSampleState-->" + cMSampleState + "--looper-->" + this.mLooper + " consumer = " + (System.currentTimeMillis() - this.startTimeUsMark));
        if (cMSampleState.stateMatchingTo(-1, -3)) {
            Logger.v("PlayerThreadMain", "readSample() called with: finish");
            playerFinish();
            return;
        }
        boolean z16 = 5 == i16;
        if (cMSampleState.getStateCode() >= 0) {
            this.mPosition = cMSampleState.getTime();
            if (!z16 && !this.mPlayHandler.hasMessages(5)) {
                notifyProgressChange();
            }
        } else {
            if (cMSampleState.stateMatchingTo(-100)) {
                this.vDecoderTrack.seekTo(CMTime.CMTimeZero, false, true);
            }
            cMSampleState = new CMSampleState(currentSampleTime);
        }
        if (this.mLooper) {
            boolean z17 = this.mPause;
            this.decoderConsumerTimeUs = (getCurrentUsTime() - this.startTimeUsMark) + 5000;
            scheduleNextWork(getWaitTime(cMSampleState.getTime(), z16, z17));
            this.mPause = false;
        }
        Logger.v("PlayerThreadMain", "readSample end [" + i16 + "]--looper-->" + this.mLooper + " consumer = " + (getCurrentUsTime() - this.startTimeUsMark));
    }

    public void sendMessage(int i16, Object obj, String str) {
        Logger.v("PlayerThreadMain", "sendMessage() called with: what = [" + catLog(i16) + "], obj = [" + obj + "], from = [" + str + "]");
        Handler handler = this.mPlayHandler;
        if (handler == null || this.mThread == null) {
            return;
        }
        handler.obtainMessage(i16, new PlayerMessage(obj, str, System.currentTimeMillis())).sendToTarget();
    }

    public void sendMessage(int i16, String str) {
        Logger.v("PlayerThreadMain", "sendMessage() called with: what = [" + catLog(i16) + "], from = [" + str + "]");
        Handler handler = this.mPlayHandler;
        if (handler == null || this.mThread == null) {
            return;
        }
        handler.obtainMessage(i16, new PlayerMessage(null, str, System.currentTimeMillis())).sendToTarget();
    }
}
