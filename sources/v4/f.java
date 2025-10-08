package v4;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media.AudioAttributesCompat;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f378129g = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f378130a;

    /* renamed from: b, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f378131b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f378132c;

    /* renamed from: d, reason: collision with root package name */
    public final AudioAttributesCompat f378133d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f378134e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f378135f;

    static {
        int i16 = AudioAttributesCompat.f7368b;
        a cVar = Build.VERSION.SDK_INT >= 26 ? new c() : new b();
        cVar.a(1);
        new AudioAttributesCompat(cVar.build());
    }

    public f(int i16, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, AudioAttributesCompat audioAttributesCompat, boolean z16) {
        this.f378130a = i16;
        this.f378132c = handler;
        this.f378133d = audioAttributesCompat;
        this.f378134e = z16;
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 26 || handler.getLooper() == Looper.getMainLooper()) {
            this.f378131b = onAudioFocusChangeListener;
        } else {
            this.f378131b = new e(onAudioFocusChangeListener, handler);
        }
        if (i17 >= 26) {
            this.f378135f = d.a(i16, audioAttributesCompat != null ? (AudioAttributes) audioAttributesCompat.f7369a.b() : null, z16, this.f378131b, handler);
        } else {
            this.f378135f = null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f378130a == fVar.f378130a && this.f378134e == fVar.f378134e && f4.c.a(this.f378131b, fVar.f378131b) && f4.c.a(this.f378132c, fVar.f378132c) && f4.c.a(this.f378133d, fVar.f378133d);
    }

    public int hashCode() {
        return f4.c.b(Integer.valueOf(this.f378130a), this.f378131b, this.f378132c, this.f378133d, Boolean.valueOf(this.f378134e));
    }
}
