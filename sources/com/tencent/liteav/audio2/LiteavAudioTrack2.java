package com.tencent.liteav.audio2;

import android.media.AudioTrack;
import android.os.Process;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.nio.ByteBuffer;

@JNINamespace("liteav::audio")
/* loaded from: classes13.dex */
public class LiteavAudioTrack2 {
    private static final String TAG = "LiteavAudioTrack2";
    private AudioTrack mAudioTrack;
    private byte[] mPlayBuffer;
    private int mBufferSize = 0;
    private int mSystemOSVersion = 0;

    private static AudioTrack createStartedAudioTrack(int i16, int i17, int i18, int i19) {
        AudioTrack audioTrack;
        try {
            audioTrack = new AudioTrack(i19, i16, i17, 2, i18, 1);
            try {
                if (audioTrack.getState() != 1) {
                    throw new RuntimeException("AudioTrack is not initialized.");
                }
                audioTrack.play();
                Log.i(TAG, "create AudioTrack success. sampleRate: %d, channelConfig: %d, bufferSize: %d, streamType: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), streamTypeToString(i19));
                return audioTrack;
            } catch (Throwable unused) {
                Log.w(TAG, "create AudioTrack failed. sampleRate: %d, channelConfig: %d, bufferSize: %d, streamType: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), streamTypeToString(i19));
                destroyAudioTrack(audioTrack);
                return null;
            }
        } catch (Throwable unused2) {
            audioTrack = null;
        }
    }

    private static void destroyAudioTrack(AudioTrack audioTrack) {
        if (audioTrack == null) {
            return;
        }
        try {
            if (audioTrack.getPlayState() == 3) {
                audioTrack.stop();
                audioTrack.flush();
            }
            audioTrack.release();
        } catch (Throwable th6) {
            Log.e(TAG, "stop AudioTrack failed.", th6);
        }
    }

    private static String streamTypeToString(int i16) {
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? "STREAM_INVALID" : "STREAM_NOTIFICATION" : "STREAM_ALARM" : "STREAM_MUSIC" : "STREAM_RING" : "STREAM_SYSTEM" : "STREAM_VOICE_CALL";
    }

    public int getBufferSize() {
        return this.mBufferSize;
    }

    public int startPlayout(int i16, int i17, int i18, int i19) throws SecurityException, IllegalArgumentException {
        int[] iArr = {i16, 0, 3, 1};
        int i26 = i18 == 1 ? 4 : 12;
        int minBufferSize = AudioTrack.getMinBufferSize(i17, i26, 2);
        if (minBufferSize <= 0) {
            Log.e(TAG, "AudioTrack.getMinBufferSize return error: ".concat(String.valueOf(minBufferSize)), new Object[0]);
            return -2;
        }
        for (int i27 = 0; i27 < 4 && this.mAudioTrack == null; i27++) {
            int i28 = iArr[i27];
            for (int i29 = 1; i29 <= 2 && this.mAudioTrack == null; i29++) {
                int i36 = minBufferSize * i29;
                this.mBufferSize = i36;
                if (i36 >= i19 * 4 || i29 >= 2) {
                    this.mAudioTrack = createStartedAudioTrack(i17, i26, i36, i28);
                }
            }
        }
        if (this.mAudioTrack == null) {
            return -1;
        }
        this.mSystemOSVersion = LiteavSystemInfo.getSystemOSVersionInt();
        Process.setThreadPriority(-19);
        return 0;
    }

    public void stopPlayout() {
        destroyAudioTrack(this.mAudioTrack);
        this.mAudioTrack = null;
    }

    public int write(ByteBuffer byteBuffer, int i16, int i17, boolean z16) {
        int iWrite;
        if (this.mAudioTrack == null) {
            return -1;
        }
        byteBuffer.position(i16);
        if (this.mSystemOSVersion >= 21) {
            iWrite = this.mAudioTrack.write(byteBuffer, i17, z16 ? 1 : 0);
        } else {
            byte[] bArr = this.mPlayBuffer;
            if (bArr == null || bArr.length < i17) {
                this.mPlayBuffer = new byte[i17];
            }
            byteBuffer.get(this.mPlayBuffer, 0, i17);
            iWrite = this.mAudioTrack.write(this.mPlayBuffer, 0, i17);
        }
        if (iWrite >= 0) {
            return iWrite;
        }
        Log.e(TAG, "write audio data to AudioTrack failed. ".concat(String.valueOf(iWrite)), new Object[0]);
        return -1;
    }
}
