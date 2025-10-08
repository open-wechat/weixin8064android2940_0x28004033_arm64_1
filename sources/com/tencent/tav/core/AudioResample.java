package com.tencent.tav.core;

import com.tencent.tav.coremedia.IAVResample;
import com.tencent.tav.decoder.AudioInfo;
import com.tencent.tav.decoder.factory.AVResampleFactory;
import com.tencent.tav.decoder.logger.Logger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public class AudioResample {
    public final String TAG;
    private IAVResample avResample;
    private final AudioInfo destAudioInfo;
    private ByteBuffer destBuffer;
    private AudioInfo srcAudioInfo;

    public AudioResample() {
        this(newDefaultDestAudioInfo());
    }

    private boolean compareAudioInfo(AudioInfo audioInfo) {
        AudioInfo audioInfo2 = this.srcAudioInfo;
        return audioInfo2 != null && audioInfo2.pcmEncoding == audioInfo.pcmEncoding && audioInfo2.channelCount == audioInfo.channelCount && audioInfo2.sampleRate == audioInfo.sampleRate;
    }

    private static AudioInfo newDefaultDestAudioInfo() {
        AudioInfo audioInfo = new AudioInfo();
        audioInfo.channelCount = 1;
        audioInfo.sampleRate = 44100;
        audioInfo.pcmEncoding = 2;
        return audioInfo;
    }

    public AudioInfo getDestAudioInfo() {
        return this.destAudioInfo;
    }

    public ByteBuffer resample(ByteBuffer byteBuffer, AudioInfo audioInfo) {
        Logger.v(this.TAG, "resample() called with: srcBuffer = [" + byteBuffer + "], srcAudioInfo = [" + audioInfo + "]\uff0c thread = " + Thread.currentThread().getName());
        if (!compareAudioInfo(audioInfo) && AVResampleFactory.getInstance().isResampleEnable()) {
            AVResampleFactory aVResampleFactory = AVResampleFactory.getInstance();
            int i16 = audioInfo.sampleRate;
            int i17 = audioInfo.channelCount;
            AudioInfo audioInfo2 = this.destAudioInfo;
            IAVResample iAVResampleNewAVResample = aVResampleFactory.newAVResample(i16, i17, audioInfo2.sampleRate, audioInfo2.channelCount);
            this.avResample = iAVResampleNewAVResample;
            this.srcAudioInfo = audioInfo;
            String name = iAVResampleNewAVResample != null ? iAVResampleNewAVResample.getClass().getName() : "null";
            Logger.i(this.TAG, "resample: \u521b\u5efa\u91cd\u91c7\u6837\u5e93\uff0cclass = " + name + ", srcAudioInfo = " + audioInfo + ", thread = " + Thread.currentThread().getName());
        }
        IAVResample iAVResample = this.avResample;
        if (iAVResample == null) {
            Logger.w(this.TAG, "resample: avResample \u521b\u5efa\u5931\u8d25\uff01");
            return null;
        }
        byte[] bArrResample = iAVResample.resample(byteBuffer, byteBuffer.limit());
        ByteBuffer byteBuffer2 = this.destBuffer;
        if (byteBuffer2 == null || bArrResample.length > byteBuffer2.limit()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrResample.length);
            this.destBuffer = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.destBuffer.clear();
        this.destBuffer.put(bArrResample);
        this.destBuffer.position(0);
        this.destBuffer.limit(bArrResample.length);
        return this.destBuffer;
    }

    public AudioResample(AudioInfo audioInfo) {
        String str = "AudioResample@" + Integer.toHexString(hashCode());
        this.TAG = str;
        this.destAudioInfo = audioInfo;
        Logger.i(str, "AudioResample() called with: destAudioInfo = [" + audioInfo + "], thread = " + Thread.currentThread().getName());
    }
}
