package v4;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes13.dex */
public abstract class d {
    public static AudioFocusRequest a(int i16, AudioAttributes audioAttributes, boolean z16, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        return new AudioFocusRequest.Builder(i16).setAudioAttributes(audioAttributes).setWillPauseWhenDucked(z16).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }
}
