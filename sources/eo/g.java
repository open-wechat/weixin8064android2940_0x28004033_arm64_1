package eo;

import android.app.Activity;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class g implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f222307a;

    /* renamed from: b, reason: collision with root package name */
    public AudioManager f222308b;

    /* renamed from: c, reason: collision with root package name */
    public c f222309c;

    /* renamed from: d, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f222310d = new f(this);

    public g(Context context) {
        this.f222307a = context instanceof Activity ? a3.f181960a : context;
    }

    public boolean a() {
        Context context;
        if (this.f222308b == null && (context = this.f222307a) != null) {
            this.f222308b = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this.f222308b;
        return audioManager != null && 1 == audioManager.abandonAudioFocus(this.f222310d);
    }

    public int b() {
        Context context;
        if (this.f222308b == null && (context = this.f222307a) != null) {
            this.f222308b = (AudioManager) context.getSystemService("audio");
        }
        int i16 = Build.VERSION.SDK_INT;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f222310d;
        return i16 >= 26 ? this.f222308b.requestAudioFocus(new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(onAudioFocusChangeListener).build()) : this.f222308b.requestAudioFocus(onAudioFocusChangeListener, 3, 1);
    }

    public boolean c() {
        Context context;
        if (this.f222308b == null && (context = this.f222307a) != null) {
            this.f222308b = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this.f222308b;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f222310d;
        boolean z16 = false;
        if (audioManager != null && 1 == audioManager.requestAudioFocus(onAudioFocusChangeListener, 3, 2)) {
            z16 = true;
        }
        m2.o("MicroMsg.AudioFocusHelper", "jacks requestFocus: %B, %x", Boolean.valueOf(z16), Integer.valueOf(onAudioFocusChangeListener.hashCode()));
        return z16;
    }
}
