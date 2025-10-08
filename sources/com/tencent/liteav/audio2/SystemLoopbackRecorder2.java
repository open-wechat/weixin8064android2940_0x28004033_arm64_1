package com.tencent.liteav.audio2;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.os.Process;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("liteav::audio")
/* loaded from: classes11.dex */
public class SystemLoopbackRecorder2 {
    private static final String TAG = "SystemLoopbackRecorder2";

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f27779a = 0;
    private static final Object mLock = new Object();
    private static MediaProjection mMediaProjection;
    private static volatile long mNativeSystemLoopbackRecorder;

    public SystemLoopbackRecorder2(long j16) {
        mNativeSystemLoopbackRecorder = j16;
    }

    private static native void nativeSetMediaProjectionSession(long j16, MediaProjection mediaProjection);

    public static void notifyMediaProjectionState(MediaProjection mediaProjection) {
        StringBuilder sb6 = new StringBuilder("Received MediaProjection state ");
        sb6.append(mediaProjection != null);
        Log.i(TAG, sb6.toString(), new Object[0]);
        synchronized (mLock) {
            mMediaProjection = mediaProjection;
            setMediaProjectionSession();
        }
    }

    public static void setMediaProjectionSession() {
        if (mMediaProjection == null) {
            Log.i(TAG, "MediaProjection is null.", new Object[0]);
        } else if (mNativeSystemLoopbackRecorder != 0) {
            nativeSetMediaProjectionSession(mNativeSystemLoopbackRecorder, mMediaProjection);
        }
    }

    public MediaProjection getMediaProjection() {
        return mMediaProjection;
    }

    public void releaseNativeSystemLoopbackRecorder() {
        mNativeSystemLoopbackRecorder = 0L;
    }

    /* loaded from: classes13.dex */
    public static class Recorder {

        /* renamed from: a, reason: collision with root package name */
        private AudioRecord f27780a;

        /* renamed from: b, reason: collision with root package name */
        private AudioManager f27781b;

        public Recorder() {
            Context applicationContext = ContextUtils.getApplicationContext();
            ContextUtils.getApplicationContext();
            this.f27781b = (AudioManager) applicationContext.getSystemService("audio");
        }

        private static AudioRecord a(MediaProjection mediaProjection, int i16, int i17, int i18) {
            AudioPlaybackCaptureConfiguration.Builder builder = new AudioPlaybackCaptureConfiguration.Builder(mediaProjection);
            builder.addMatchingUsage(1);
            builder.addMatchingUsage(14);
            AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuild = builder.build();
            if (audioPlaybackCaptureConfigurationBuild == null) {
                return null;
            }
            int i19 = i17 == 1 ? 16 : 12;
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(2).setSampleRate(i16).setChannelMask(i19).build();
            int minBufferSize = AudioRecord.getMinBufferSize(i16, i19, 2);
            AudioRecord audioRecordBuild = null;
            for (int i26 = 1; i26 <= 2 && audioRecordBuild == null; i26++) {
                int i27 = minBufferSize * i26;
                if (i27 >= i18 * 4 || i26 >= 2) {
                    try {
                        audioRecordBuild = new AudioRecord.Builder().setAudioFormat(audioFormatBuild).setBufferSizeInBytes(i27).setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfigurationBuild).build();
                    } catch (Throwable th6) {
                        Log.w(SystemLoopbackRecorder2.TAG, "Create record error " + th6.getMessage(), new Object[0]);
                        a(audioRecordBuild);
                    }
                    if (audioRecordBuild.getState() != 1) {
                        Log.e(SystemLoopbackRecorder2.TAG, "Audio record state error", new Object[0]);
                        a(audioRecordBuild);
                        audioRecordBuild = null;
                    } else {
                        ie0.a.j(audioRecordBuild, "com/tencent/liteav/audio2/SystemLoopbackRecorder2$Recorder", "a", "(Landroid/media/projection/MediaProjection;III)Landroid/media/AudioRecord;", "android/media/AudioRecord", "startRecording", "()V");
                        Log.i(SystemLoopbackRecorder2.TAG, "Create audio record success", new Object[0]);
                    }
                }
            }
            return audioRecordBuild;
        }

        public int read(ByteBuffer byteBuffer, int i16) {
            if (this.f27780a == null) {
                return -1;
            }
            byteBuffer.position(0);
            int i17 = this.f27780a.read(byteBuffer, i16);
            if (i17 > 0) {
                return i17;
            }
            Log.e(SystemLoopbackRecorder2.TAG, "Read failed ".concat(String.valueOf(i17)), new Object[0]);
            return -1;
        }

        public int startRecording(MediaProjection mediaProjection, int i16, int i17, int i18) throws SecurityException, IllegalArgumentException {
            try {
                AudioManager audioManager = this.f27781b;
                if (audioManager != null) {
                    audioManager.setAllowedCapturePolicy(3);
                }
            } catch (Throwable th6) {
                Log.e(SystemLoopbackRecorder2.TAG, "ForbidCaptureAudioFromCurrentApp error " + th6.getMessage(), new Object[0]);
            }
            AudioManager audioManager2 = this.f27781b;
            int mode = audioManager2 != null ? audioManager2.getMode() : 0;
            a(0);
            this.f27780a = a(mediaProjection, i16, i17, i18);
            a(mode);
            if (this.f27780a == null) {
                return -1;
            }
            Process.setThreadPriority(-19);
            return 0;
        }

        public void stopRecording() {
            a(this.f27780a);
            this.f27780a = null;
        }

        private static void a(AudioRecord audioRecord) {
            if (audioRecord == null) {
                return;
            }
            try {
                if (audioRecord.getRecordingState() == 3) {
                    audioRecord.stop();
                }
                audioRecord.release();
            } catch (Throwable th6) {
                Log.e(SystemLoopbackRecorder2.TAG, "Destroy AudioRecord failed." + th6.getMessage(), new Object[0]);
            }
        }

        private void a(int i16) {
            try {
                AudioManager audioManager = this.f27781b;
                if (audioManager != null) {
                    audioManager.setMode(i16);
                }
            } catch (Throwable th6) {
                Log.e(SystemLoopbackRecorder2.TAG, "Set audio mode exception " + th6.getMessage(), new Object[0]);
            }
        }
    }
}
