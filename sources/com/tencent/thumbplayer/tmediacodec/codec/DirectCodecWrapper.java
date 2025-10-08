package com.tencent.thumbplayer.tmediacodec.codec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaDescrambler;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.thumbplayer.tmediacodec.callback.CodecCallback;
import com.tencent.thumbplayer.tmediacodec.reuse.ReuseHelper;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public final class DirectCodecWrapper implements CodecWrapper {
    public static final String TAG = "DirectCodecWrapper";
    private static AtomicInteger sCodecNum = new AtomicInteger(0);
    private final MediaCodec mCodec;

    public DirectCodecWrapper(MediaCodec mediaCodec) {
        this.mCodec = mediaCodec;
        LogUtils.i(TAG, "DirectCodecWrapper sCodecNum:" + sCodecNum.incrementAndGet());
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void attachThread() {
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public ReuseHelper.ReuseType canReuseType(FormatWrapper formatWrapper) {
        LogUtils.w(TAG, "setCanReuseType setCodecCallback ignore...");
        return ReuseHelper.ReuseType.KEEP_CODEC_RESULT_NO;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16) {
        this.mCodec.configure(mediaFormat, surface, mediaCrypto, i16);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public int dequeueInputBuffer(long j16) {
        return this.mCodec.dequeueInputBuffer(j16);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public int dequeueOutputBuffer(MediaCodec.BufferInfo bufferInfo, long j16) {
        return this.mCodec.dequeueOutputBuffer(bufferInfo, j16);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void flush() {
        LogUtils.i(TAG, "DirectCodecWrapper flush start ...");
        this.mCodec.flush();
        LogUtils.i(TAG, "DirectCodecWrapper flush end ...");
    }

    public final MediaCodec getCodec() {
        return this.mCodec;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public MediaCodec getMediaCodec() {
        return this.mCodec;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void prepareToReUse() {
        LogUtils.w(TAG, "DirectCodecWrapper prepareToReUse ignore...");
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void queueInputBuffer(int i16, int i17, int i18, long j16, int i19) throws MediaCodec.CryptoException {
        this.mCodec.queueInputBuffer(i16, i17, i18, j16, i19);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void release() {
        LogUtils.i(TAG, "DirectCodecWrapper release start ...");
        this.mCodec.release();
        LogUtils.i(TAG, "DirectCodecWrapper release end ... sCodecNum:" + sCodecNum.decrementAndGet());
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void releaseOutputBuffer(int i16, boolean z16) {
        this.mCodec.releaseOutputBuffer(i16, z16);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void reset() {
        LogUtils.i(TAG, "DirectCodecWrapper reset start ...");
        this.mCodec.reset();
        LogUtils.i(TAG, "DirectCodecWrapper reset end ...");
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void setCodecCallback(CodecCallback codecCallback) {
        LogUtils.w(TAG, "DirectCodecWrapper setCodecCallback ignore...");
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void setOutputSurface(Surface surface) {
        LogUtils.i(TAG, "DirectCodecWrapper setOutputSurface start, surface:" + surface);
        this.mCodec.setOutputSurface(surface);
        LogUtils.i(TAG, "DirectCodecWrapper setOutputSurface end ...");
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void start() {
        LogUtils.i(TAG, "DirectCodecWrapper start ...");
        this.mCodec.start();
        LogUtils.i(TAG, "DirectCodecWrapper start end...");
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void stop() {
        LogUtils.i(TAG, "DirectCodecWrapper stop before ...");
        this.mCodec.stop();
        LogUtils.i(TAG, "DirectCodecWrapper stop end ...");
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void configure(MediaFormat mediaFormat, Surface surface, int i16, MediaDescrambler mediaDescrambler) {
        this.mCodec.configure(mediaFormat, surface, i16, mediaDescrambler);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void releaseOutputBuffer(int i16, long j16) {
        this.mCodec.releaseOutputBuffer(i16, j16);
    }
}
