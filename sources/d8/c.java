package d8;

import android.media.AudioAttributes;
import com.tencent.mm.plugin.appbrand.jsapi.u5;

/* loaded from: classes15.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f208702d = new c(0, 0, 1, null);

    /* renamed from: a, reason: collision with root package name */
    public final int f208703a;

    /* renamed from: b, reason: collision with root package name */
    public final int f208704b;

    /* renamed from: c, reason: collision with root package name */
    public AudioAttributes f208705c;

    public c(int i16, int i17, int i18, b bVar) {
        this.f208703a = i16;
        this.f208704b = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f208703a == cVar.f208703a && this.f208704b == cVar.f208704b;
    }

    public int hashCode() {
        return ((((this.f208703a + u5.CTRL_INDEX) * 31) + 0) * 31) + this.f208704b;
    }
}
