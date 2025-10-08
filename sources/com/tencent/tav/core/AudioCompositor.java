package com.tencent.tav.core;

import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.decoder.AudioDecoderTrack;
import com.tencent.tav.decoder.AudioInfo;
import com.tencent.tav.decoder.AudioMixer;
import com.tencent.tav.decoder.factory.AVResampleFactory;
import com.tencent.tav.decoder.logger.Logger;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes13.dex */
public class AudioCompositor {
    private AudioMixer audioMixer;
    private ShortBuffer currentSamples;
    private ShortBuffer lastSamples;
    private final String TAG = "AudioCompositor@" + Integer.toHexString(hashCode());
    private final AudioResample audioResample = new AudioResample();

    public AudioCompositor(AudioInfo audioInfo) {
        this.audioMixer = new AudioMixer(audioInfo.sampleRate, audioInfo.channelCount);
    }

    private AudioInfo resample(CMSampleBuffer cMSampleBuffer, AudioInfo audioInfo) {
        ByteBuffer byteBufferResample;
        ByteBuffer sampleByteBuffer = cMSampleBuffer.getSampleByteBuffer();
        if (sampleByteBuffer == null || sampleByteBuffer.limit() <= 0) {
            Logger.d(this.audioResample.TAG, "resample: \u4e0d\u8fdb\u884c\u91cd\u91c7\u6837 byteBuffer = " + sampleByteBuffer);
            return audioInfo;
        }
        if (AVResampleFactory.getInstance().isResampleEnable() && (byteBufferResample = this.audioResample.resample(sampleByteBuffer, audioInfo)) != null) {
            audioInfo = this.audioResample.getDestAudioInfo();
            sampleByteBuffer = byteBufferResample;
        }
        cMSampleBuffer.setSampleByteBuffer(sampleByteBuffer);
        return audioInfo;
    }

    public synchronized void clear() {
        this.currentSamples = null;
        this.lastSamples = null;
    }

    public ByteBuffer processFrame(ByteBuffer byteBuffer, float f16, float f17, AudioInfo audioInfo) {
        this.audioMixer.setAudioInfo(audioInfo.sampleRate, audioInfo.channelCount, audioInfo.pcmEncoding);
        return this.audioMixer.processBytes(byteBuffer, f17, f16, 1.0f);
    }

    public synchronized CMSampleBuffer readMergeSample(AudioDecoderTrack audioDecoderTrack, AudioMixInputParameters audioMixInputParameters, CMSampleBuffer cMSampleBuffer) {
        if (cMSampleBuffer != null) {
            if (cMSampleBuffer.getSampleByteBuffer() != null && audioDecoderTrack != null) {
                int iLimit = cMSampleBuffer.getSampleByteBuffer().asShortBuffer().limit();
                ShortBuffer shortBuffer = this.currentSamples;
                if (shortBuffer == null || shortBuffer.capacity() < iLimit) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit * 2);
                    byteBufferAllocate.order(cMSampleBuffer.getSampleByteBuffer().order());
                    this.currentSamples = byteBufferAllocate.asShortBuffer();
                } else {
                    this.currentSamples.clear();
                }
                ShortBuffer shortBuffer2 = this.lastSamples;
                if (shortBuffer2 != null && shortBuffer2.remaining() > 0) {
                    if (iLimit < this.lastSamples.remaining()) {
                        int iPosition = this.lastSamples.position();
                        int iLimit2 = this.lastSamples.limit();
                        int i16 = iPosition + iLimit;
                        this.lastSamples.limit(i16);
                        this.currentSamples.put(this.lastSamples);
                        this.lastSamples.limit(iLimit2);
                        this.lastSamples.position(i16);
                    } else {
                        this.currentSamples.put(this.lastSamples);
                        ShortBuffer shortBuffer3 = this.lastSamples;
                        shortBuffer3.position(shortBuffer3.limit());
                    }
                }
                int iPosition2 = this.currentSamples.position();
                int i17 = 0;
                while (true) {
                    if (iPosition2 >= iLimit) {
                        break;
                    }
                    try {
                        CMSampleBuffer sample = audioDecoderTrack.readSample(cMSampleBuffer.getTime());
                        String str = this.TAG;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("readMergeSample: loopCount = ");
                        int i18 = i17 + 1;
                        sb6.append(i17);
                        sb6.append(", audioBuffer = ");
                        sb6.append(sample);
                        Logger.v(str, sb6.toString());
                        if (sample.getState().getExportCode() < 0) {
                            return sample;
                        }
                        if (sample.getState().getStateCode() <= -1) {
                            return cMSampleBuffer;
                        }
                        audioDecoderTrack.asyncReadNextSample(sample.getTime());
                        float volumeAtTime = audioMixInputParameters != null ? audioMixInputParameters.getVolumeAtTime(sample.getTime()) : 1.0f;
                        if (sample.getSampleByteBuffer() != null && sample.getSampleByteBuffer().limit() > 0) {
                            AudioInfo audioInfoResample = resample(sample, audioDecoderTrack.getAudioInfo());
                            if (audioMixInputParameters != null && audioMixInputParameters.getAudioTapProcessor() != null) {
                                AudioTapProcessor audioTapProcessor = audioMixInputParameters.getAudioTapProcessor();
                                sample.setSampleByteBuffer(audioTapProcessor.processAudioPCM(sample.getTime(), sample.getSampleByteBuffer(), audioInfoResample));
                                audioInfoResample = audioTapProcessor.getDestAudioInfo();
                            }
                            ShortBuffer shortBufferAsShortBuffer = processFrame(sample.getSampleByteBuffer(), volumeAtTime, 1.0f, audioInfoResample).asShortBuffer();
                            int i19 = iLimit - iPosition2;
                            if (shortBufferAsShortBuffer.limit() > i19) {
                                int iLimit3 = shortBufferAsShortBuffer.limit() - i19;
                                ShortBuffer shortBuffer4 = this.lastSamples;
                                if (shortBuffer4 == null || shortBuffer4.capacity() < iLimit3) {
                                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iLimit3 * 2);
                                    byteBufferAllocate2.order(cMSampleBuffer.getSampleByteBuffer().order());
                                    this.lastSamples = byteBufferAllocate2.asShortBuffer();
                                } else {
                                    this.lastSamples.clear();
                                }
                                shortBufferAsShortBuffer.position(i19);
                                this.lastSamples.put(shortBufferAsShortBuffer);
                                this.lastSamples.flip();
                                shortBufferAsShortBuffer.position(0);
                                shortBufferAsShortBuffer.limit(i19);
                                this.currentSamples.put(shortBufferAsShortBuffer);
                            } else {
                                this.currentSamples.put(shortBufferAsShortBuffer);
                                iPosition2 += shortBufferAsShortBuffer.limit();
                            }
                        }
                        i17 = i18;
                    } catch (Throwable th6) {
                        Logger.e(this.TAG, "readMergeSample: ", th6);
                        return new CMSampleBuffer(CMSampleState.fromError(-1L, "catch error", th6));
                    }
                }
                this.currentSamples.flip();
                return new CMSampleBuffer(cMSampleBuffer.getTime(), this.audioMixer.mergeSamples(cMSampleBuffer.getSampleByteBuffer().asShortBuffer(), this.currentSamples));
            }
        }
        this.currentSamples = null;
        this.lastSamples = null;
        return cMSampleBuffer;
    }

    public void setAudioInfo(AudioInfo audioInfo) {
        this.audioMixer = new AudioMixer(audioInfo.sampleRate, audioInfo.channelCount);
    }
}
