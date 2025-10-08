package dq0;

import com.tencent.maas.material.MJMaterialInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final MJMaterialInfo f215428a;

    /* renamed from: b, reason: collision with root package name */
    public final lo0.i f215429b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f215430c;

    /* renamed from: d, reason: collision with root package name */
    public final String f215431d;

    public d(MJMaterialInfo info, lo0.i materialLoadState, boolean z16, String str) {
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        this.f215428a = info;
        this.f215429b = materialLoadState;
        this.f215430c = z16;
        this.f215431d = str;
    }

    public static d a(d dVar, MJMaterialInfo info, lo0.i materialLoadState, boolean z16, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            info = dVar.f215428a;
        }
        if ((i16 & 2) != 0) {
            materialLoadState = dVar.f215429b;
        }
        if ((i16 & 4) != 0) {
            z16 = dVar.f215430c;
        }
        if ((i16 & 8) != 0) {
            str = dVar.f215431d;
        }
        dVar.getClass();
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        return new d(info, materialLoadState, z16, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f215428a, dVar.f215428a) && this.f215429b == dVar.f215429b && this.f215430c == dVar.f215430c && o.b(this.f215431d, dVar.f215431d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f215428a.hashCode() * 31) + this.f215429b.hashCode()) * 31) + Boolean.hashCode(this.f215430c)) * 31;
        String str = this.f215431d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TextMaterialInfo(info=" + this.f215428a + ", materialLoadState=" + this.f215429b + ", isSelected=" + this.f215430c + ", previewGifPath=" + this.f215431d + ')';
    }
}
