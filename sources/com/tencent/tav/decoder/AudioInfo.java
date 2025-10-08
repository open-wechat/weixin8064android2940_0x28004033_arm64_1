package com.tencent.tav.decoder;

/* loaded from: classes13.dex */
public class AudioInfo implements Cloneable {
    public int channelCount;
    public int pcmEncoding;
    public int sampleRate;

    public AudioInfo() {
        this.sampleRate = 44100;
        this.channelCount = 1;
        this.pcmEncoding = 2;
    }

    public String toString() {
        return "AudioInfo{sampleRate=" + this.sampleRate + ", channelCount=" + this.channelCount + ", pcmEncoding=" + this.pcmEncoding + '}';
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AudioInfo m294clone() {
        return new AudioInfo(this.sampleRate, this.channelCount, this.pcmEncoding);
    }

    public AudioInfo(int i16, int i17, int i18) {
        this.sampleRate = i16;
        this.channelCount = i17;
        this.pcmEncoding = i18;
    }
}
