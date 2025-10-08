package com.tencent.thumbplayer.tmediacodec;

import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaDescrambler;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.tencent.thumbplayer.tmediacodec.callback.CodecCallback;
import com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper;
import com.tencent.thumbplayer.tmediacodec.statistics.MediaCodecStatistics;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import com.tencent.thumbplayer.tmediacodec.util.TUtils;
import com.tencent.thumbplayer.tmediacodec.util.ThreadManager;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class TMediaCodec implements IMediaCodec {
    public static final String TAG = "TMediaCodec";
    private CodecCallback codecCallback;
    public boolean codecFinalReuseEnable;
    private CodecWrapper codecWrapper;
    private CreateBy createBy;
    public boolean isReUsed;
    private boolean mConfigureCalled;
    private final String nameOrType;
    private boolean reUseEnable = true;
    private final MediaCodecStatistics mCodecStatistics = new MediaCodecStatistics(isVideo());

    /* renamed from: com.tencent.thumbplayer.tmediacodec.TMediaCodec$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TMediaCodec.this.codecWrapper != null) {
                TMediaCodec.this.codecWrapper.setCodecCallback(TMediaCodec.this.codecCallback);
            }
            if (TMediaCodec.this.codecCallback != null) {
                TMediaCodec.this.codecCallback.onCreate(Boolean.valueOf(TMediaCodec.this.isReUsed));
            }
        }
    }

    /* renamed from: com.tencent.thumbplayer.tmediacodec.TMediaCodec$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TMediaCodec.this.codecCallback != null) {
                TMediaCodec.this.codecCallback.onStarted(Boolean.valueOf(TMediaCodec.this.isReUsed), TMediaCodec.this.mCodecStatistics.getData());
            }
        }
    }

    public static abstract class Callback {
        public abstract void onError(TMediaCodec tMediaCodec, MediaCodec.CodecException codecException);

        public abstract void onInputBufferAvailable(TMediaCodec tMediaCodec, int i16);

        public abstract void onOutputBufferAvailable(TMediaCodec tMediaCodec, int i16, MediaCodec.BufferInfo bufferInfo);

        public abstract void onOutputFormatChanged(TMediaCodec tMediaCodec, MediaFormat mediaFormat);
    }

    public enum CreateBy {
        CreateByName,
        CreateByType
    }

    public static final class HookCallback extends MediaCodec.Callback {
        private final Callback callback;
        private final TMediaCodec tMediaCodec;

        public HookCallback(TMediaCodec tMediaCodec, Callback callback) {
            this.tMediaCodec = tMediaCodec;
            this.callback = callback;
        }

        public final Callback getCallback() {
            return this.callback;
        }

        public final TMediaCodec getTMediaCodec() {
            return this.tMediaCodec;
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Callback callback = this.callback;
            if (callback != null) {
                callback.onError(this.tMediaCodec, codecException);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, int i16) {
            Callback callback = this.callback;
            if (callback != null) {
                callback.onInputBufferAvailable(this.tMediaCodec, i16);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i16, MediaCodec.BufferInfo bufferInfo) {
            Callback callback = this.callback;
            if (callback != null) {
                callback.onOutputBufferAvailable(this.tMediaCodec, i16, bufferInfo);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Callback callback = this.callback;
            if (callback != null) {
                callback.onOutputFormatChanged(this.tMediaCodec, mediaFormat);
            }
        }
    }

    private TMediaCodec(String str, CreateBy createBy) {
        this.nameOrType = str;
        this.createBy = createBy;
    }

    public static TMediaCodec createByCodecName(String str) {
        return new TMediaCodec(str, CreateBy.CreateByName);
    }

    public static TMediaCodec createDecoderByType(String str) {
        return new TMediaCodec(str, CreateBy.CreateByType);
    }

    private void onAfterConfigure() {
        this.mCodecStatistics.configCodecEnd(this.isReUsed);
        ThreadManager.postOnSubThread(new Runnable() { // from class: com.tencent.thumbplayer.tmediacodec.TMediaCodec.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TMediaCodec.this.codecWrapper != null) {
                    TMediaCodec.this.codecWrapper.setCodecCallback(TMediaCodec.this.codecCallback);
                }
                if (TMediaCodec.this.codecCallback != null) {
                    TMediaCodec.this.codecCallback.onCreate(Boolean.valueOf(TMediaCodec.this.isReUsed));
                }
            }
        });
    }

    private void onAfterStart() {
        this.mCodecStatistics.startCodecEnd();
        ThreadManager.postOnSubThread(new Runnable() { // from class: com.tencent.thumbplayer.tmediacodec.TMediaCodec.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TMediaCodec.this.codecCallback != null) {
                    TMediaCodec.this.codecCallback.onStarted(Boolean.valueOf(TMediaCodec.this.isReUsed), TMediaCodec.this.mCodecStatistics.getData());
                }
            }
        });
    }

    private void onBeforeConfigure(Surface surface) {
        this.codecFinalReuseEnable = TCodecManager.getInstance().reuseEnable(this, surface);
        this.mCodecStatistics.createByCodecStart();
        this.mCodecStatistics.createByCodecEnd();
        this.mCodecStatistics.configCodecStart(this.codecFinalReuseEnable);
    }

    private void onBeforeStart() {
        this.mCodecStatistics.startCodecStart();
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16) {
        if (!this.mConfigureCalled) {
            this.mConfigureCalled = true;
            onBeforeConfigure(surface);
            try {
                this.codecWrapper = TCodecManager.getInstance().configure(mediaFormat, surface, mediaCrypto, i16, this);
            } catch (IOException e16) {
                LogUtils.e(TAG, "createCodec mediaFormat:" + mediaFormat, e16);
            }
            onAfterConfigure();
            return;
        }
        LogUtils.w(TAG, "configure ignored, mediaFormat:" + mediaFormat + " surface:" + surface + " crypto:" + mediaCrypto + " flags:" + i16 + " stack:" + Log.getStackTraceString(new Throwable()));
    }

    public final int dequeueInputBuffer(long j16) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            return codecWrapper.dequeueInputBuffer(j16);
        }
        return -1000;
    }

    public final int dequeueOutputBuffer(MediaCodec.BufferInfo bufferInfo, long j16) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            return codecWrapper.dequeueOutputBuffer(bufferInfo, j16);
        }
        return -1000;
    }

    public final void flush() {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.flush();
        }
    }

    public final CodecCallback getCodecCallback() {
        return this.codecCallback;
    }

    public final CodecWrapper getCodecWrapper() {
        return this.codecWrapper;
    }

    public CreateBy getCreateBy() {
        return this.createBy;
    }

    public final ByteBuffer getInputBuffer(int i16) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            return codecWrapper.getMediaCodec().getInputBuffer(i16);
        }
        return null;
    }

    public final ByteBuffer[] getInputBuffers() {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return null;
        }
        return mediaCodec.getInputBuffers();
    }

    public final String getNameOrType() {
        return this.nameOrType;
    }

    public final ByteBuffer getOutputBuffer(int i16) {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return null;
        }
        return mediaCodec.getOutputBuffer(i16);
    }

    public final ByteBuffer[] getOutputBuffers() {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return null;
        }
        return mediaCodec.getOutputBuffers();
    }

    public final MediaFormat getOutputFormat() {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return null;
        }
        return mediaCodec.getOutputFormat();
    }

    public final Image getOutputImage(int i16) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            return codecWrapper.getMediaCodec().getOutputImage(i16);
        }
        return null;
    }

    public final boolean isReuseEnable() {
        return this.reUseEnable;
    }

    public final boolean isVideo() {
        return TUtils.isVideo(this.nameOrType);
    }

    public final void queueInputBuffer(int i16, int i17, int i18, long j16, int i19) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.queueInputBuffer(i16, i17, i18, j16, i19);
        }
    }

    public final void queueSecureInputBuffer(int i16, int i17, MediaCodec.CryptoInfo cryptoInfo, long j16, int i18) {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return;
        }
        mediaCodec.queueSecureInputBuffer(i16, i17, cryptoInfo, j16, i18);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void release() {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.release();
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void releaseOutputBuffer(int i16, boolean z16) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.releaseOutputBuffer(i16, z16);
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void reset() {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.reset();
        }
    }

    public final void setCallback(Callback callback) {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return;
        }
        mediaCodec.setCallback(new HookCallback(this, callback));
    }

    public final void setCodecCallback(CodecCallback codecCallback) {
        this.codecCallback = codecCallback;
    }

    public final void setOutputSurface(Surface surface) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.setOutputSurface(surface);
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void setParameters(Bundle bundle) {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return;
        }
        mediaCodec.setParameters(bundle);
    }

    public final void setReuseEnable(boolean z16) {
        this.reUseEnable = z16;
    }

    public final void setVideoScalingMode(int i16) {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return;
        }
        mediaCodec.setVideoScalingMode(i16);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void start() {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "start codecWrapper:" + this.codecWrapper);
        }
        onBeforeStart();
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.start();
        }
        onAfterStart();
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void stop() {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.stop();
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void releaseOutputBuffer(int i16, long j16) {
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper != null) {
            codecWrapper.releaseOutputBuffer(i16, j16);
        }
    }

    public final void setCallback(Callback callback, Handler handler) {
        MediaCodec mediaCodec;
        CodecWrapper codecWrapper = this.codecWrapper;
        if (codecWrapper == null || (mediaCodec = codecWrapper.getMediaCodec()) == null) {
            return;
        }
        mediaCodec.setCallback(new HookCallback(this, callback), handler);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.IMediaCodec
    public void configure(MediaFormat mediaFormat, Surface surface, int i16, MediaDescrambler mediaDescrambler) {
        if (this.mConfigureCalled) {
            LogUtils.w(TAG, "configure ignored, mediaFormat:" + mediaFormat + " surface:" + surface + " flags:" + i16 + " descrambler:" + mediaDescrambler + " stack:" + Log.getStackTraceString(new Throwable()));
            return;
        }
        this.mConfigureCalled = true;
        onBeforeConfigure(surface);
        try {
            this.codecWrapper = TCodecManager.getInstance().configure(mediaFormat, surface, i16, mediaDescrambler, this);
        } catch (IOException e16) {
            LogUtils.e(TAG, "createCodec mediaFormat:" + mediaFormat, e16);
        }
        onAfterConfigure();
    }
}
