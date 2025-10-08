package com.tencent.liteav.audio2;

import android.media.AudioRecord;
import android.os.Process;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("liteav::audio")
/* loaded from: classes13.dex */
class LiteavAudioRecord2 {
    private static final String TAG = "LiteavAudioRecord";
    private AudioRecord mAudioRecord;
    private int mBufferSize = 0;

    private static String audioSourceToString(int i16) {
        switch (i16) {
            case 0:
                return NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN;
            case 1:
                return "MIC";
            case 2:
                return "VOICE_UPLINK";
            case 3:
                return "VOICE_DOWNLINK";
            case 4:
                return "VOICE_CALL";
            case 5:
                return "CAMCORDER";
            case 6:
                return "VOICE_RECOGNITION";
            case 7:
                return "VOICE_COMMUNICATION";
            case 8:
            default:
                return "INVALID";
            case 9:
                return "UNPROCESSED";
            case 10:
                return "VOICE_PERFORMANCE";
        }
    }

    private static AudioRecord createStartedAudioRecord(int i16, int i17, int i18, int i19) {
        AudioRecord audioRecord;
        try {
            audioRecord = new AudioRecord(i16, i17, i18, 2, i19);
            try {
                if (audioRecord.getState() != 1) {
                    throw new RuntimeException("AudioRecord is not initialized.");
                }
                ie0.a.j(audioRecord, "com/tencent/liteav/audio2/LiteavAudioRecord2", "createStartedAudioRecord", "(IIII)Landroid/media/AudioRecord;", "android/media/AudioRecord", "startRecording", "()V");
                Log.i(TAG, "create AudioRecord success. sampleRate: %d, channelConfig: %d, bufferSize: %d, audio source: %s", Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), audioSourceToString(i16));
                return audioRecord;
            } catch (Throwable unused) {
                Log.w(TAG, "create AudioRecord failed. source: %s, sampleRate: %d, channelConfig: %d, bufferSize: %d", audioSourceToString(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
                destroyAudioRecord(audioRecord);
                return null;
            }
        } catch (Throwable unused2) {
            audioRecord = null;
        }
    }

    private static void destroyAudioRecord(AudioRecord audioRecord) {
        if (audioRecord == null) {
            return;
        }
        try {
            if (audioRecord.getRecordingState() == 3) {
                audioRecord.stop();
            }
            audioRecord.release();
        } catch (Throwable th6) {
            Log.e(TAG, "stop AudioRecord failed.", th6);
        }
    }

    public int getSessionId() {
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord == null) {
            return -1;
        }
        return audioRecord.getAudioSessionId();
    }

    public int read(ByteBuffer byteBuffer, int i16) {
        if (this.mAudioRecord == null) {
            return -1;
        }
        byteBuffer.position(0);
        int i17 = this.mAudioRecord.read(byteBuffer, i16);
        if (i17 >= 0) {
            return i17;
        }
        Log.e(TAG, "read failed, %d", Integer.valueOf(i17));
        return -1;
    }

    public int startRecording(int i16, int i17, int i18, int i19) throws SecurityException, IllegalArgumentException {
        int[] iArr = {i16, 1, 5, 0};
        int i26 = i18 == 1 ? 16 : 12;
        int minBufferSize = AudioRecord.getMinBufferSize(i17, i26, 2);
        if (minBufferSize <= 0) {
            Log.e(TAG, "AudioRecord.getMinBufferSize return error: ".concat(String.valueOf(minBufferSize)), new Object[0]);
            return -2;
        }
        for (int i27 = 0; i27 < 4 && this.mAudioRecord == null; i27++) {
            int i28 = iArr[i27];
            for (int i29 = 1; i29 <= 2 && this.mAudioRecord == null; i29++) {
                int i36 = minBufferSize * i29;
                this.mBufferSize = i36;
                if (i36 >= i19 * 4 || i29 >= 2) {
                    this.mAudioRecord = createStartedAudioRecord(i28, i17, i26, i36);
                }
            }
        }
        if (this.mAudioRecord == null) {
            return -1;
        }
        Process.setThreadPriority(-19);
        return 0;
    }

    public void stopRecording() {
        destroyAudioRecord(this.mAudioRecord);
        this.mAudioRecord = null;
    }
}
