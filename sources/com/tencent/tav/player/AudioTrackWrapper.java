package com.tencent.tav.player;

import android.media.AudioTrack;
import android.media.MediaFormat;
import com.tencent.tav.decoder.logger.Logger;

/* loaded from: classes13.dex */
public class AudioTrackWrapper {
    private static final String TAG = "AudioTrackWrapper";
    private AudioTrack mAudioTrack;

    public static class AudioTrackConfig {
        int sampleRateInHz;
        int streamType = 3;
        int channelConfig = 12;
        int audioFormat = 2;
        int mode = 1;
        int bufferSizeInBytes = 8192;

        public AudioTrackConfig(int i16, int i17) {
            this.sampleRateInHz = getSampleRateInHz(i16, i17);
        }

        private int getSampleRateInHz(int i16, int i17) {
            return i17 == 1 ? i16 / 2 : i16;
        }

        public String toString() {
            return "AudioTrackConfig{streamType=" + this.streamType + ", sampleRateInHz=" + this.sampleRateInHz + ", channelConfig=" + this.channelConfig + ", audioFormat=" + this.audioFormat + ", bufferSizeInBytes=" + this.bufferSizeInBytes + ", mode=" + this.mode + '}';
        }
    }

    public AudioTrackWrapper(MediaFormat mediaFormat) {
        try {
            init(mediaFormat.getInteger("sample-rate"), mediaFormat.getInteger("channel-count"));
        } catch (Exception unused) {
        }
    }

    private void init(int i16, int i17) throws IllegalStateException {
        if (i16 <= 0) {
            return;
        }
        AudioTrackConfig audioTrackConfig = new AudioTrackConfig(i16, i17);
        Logger.d(TAG, "init:--> " + this);
        try {
            this.mAudioTrack = new AudioTrack(audioTrackConfig.streamType, audioTrackConfig.sampleRateInHz, audioTrackConfig.channelConfig, audioTrackConfig.audioFormat, audioTrackConfig.bufferSizeInBytes, audioTrackConfig.mode);
        } catch (IllegalArgumentException unused) {
            this.mAudioTrack = null;
        }
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            audioTrack.play();
        }
    }

    public boolean allow() {
        return this.mAudioTrack != null;
    }

    public void flush() {
        if (allow()) {
            try {
                AudioTrack audioTrack = this.mAudioTrack;
                if (audioTrack != null) {
                    audioTrack.flush();
                }
            } catch (Exception e16) {
                Logger.e(TAG, "flush: ", e16);
            }
        }
    }

    public void parse() throws IllegalStateException {
        AudioTrack audioTrack;
        if (allow() && (audioTrack = this.mAudioTrack) != null && audioTrack.getPlayState() == 3) {
            this.mAudioTrack.pause();
        }
    }

    public void release() throws IllegalStateException {
        if (allow()) {
            stop();
            this.mAudioTrack.release();
            Logger.d(TAG, "release:--> " + this);
        }
    }

    public void setVolume(float f16) {
        if (allow()) {
            this.mAudioTrack.setVolume(f16);
        }
    }

    public void stop() throws IllegalStateException {
        if (allow()) {
            if (this.mAudioTrack.getState() == 3 || this.mAudioTrack.getState() == 2) {
                this.mAudioTrack.stop();
            }
        }
    }

    public void writeData(byte[] bArr, int i16, int i17) throws IllegalStateException {
        AudioTrack audioTrack;
        if (allow() && (audioTrack = this.mAudioTrack) != null) {
            try {
                audioTrack.write(bArr, i16, i17);
                if (this.mAudioTrack.getPlayState() != 3) {
                    this.mAudioTrack.play();
                }
            } catch (Exception unused) {
            }
        }
    }

    public AudioTrackWrapper(int i16, int i17) {
        try {
            init(i16, i17);
        } catch (Exception unused) {
        }
    }
}
