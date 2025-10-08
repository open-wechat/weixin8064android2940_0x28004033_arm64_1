package v4;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;

/* loaded from: classes13.dex */
public abstract class h {
    public static int a(AudioManager audioManager, f fVar) {
        if (audioManager == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if (fVar != null) {
            return Build.VERSION.SDK_INT >= 26 ? g.a(audioManager, (AudioFocusRequest) fVar.f378135f) : audioManager.abandonAudioFocus(fVar.f378131b);
        }
        throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
    }

    public static int b(AudioManager audioManager, f fVar) {
        if (audioManager == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if (fVar == null) {
            throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return g.b(audioManager, (AudioFocusRequest) fVar.f378135f);
        }
        return audioManager.requestAudioFocus(fVar.f378131b, fVar.f378133d.f7369a.a(), fVar.f378130a);
    }
}
