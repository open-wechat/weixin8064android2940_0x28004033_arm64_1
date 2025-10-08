package op0;

import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final MJMaterialInfo f321272e;

    /* renamed from: f, reason: collision with root package name */
    public static final MJMaterialInfo f321273f;

    /* renamed from: g, reason: collision with root package name */
    public static final MJMaterialInfo f321274g;

    /* renamed from: a, reason: collision with root package name */
    public final MJMaterialInfo f321275a;

    /* renamed from: b, reason: collision with root package name */
    public final Segment f321276b;

    /* renamed from: c, reason: collision with root package name */
    public final lo0.i f321277c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f321278d;

    static {
        new b(null);
        a aVar = a.f321267e;
        f321272e = new MJMaterialInfo(9, "OriginTimbre", -1L, "\u65e0", "", "", new HashMap());
        f321273f = new MJMaterialInfo(12, "OriginTimbre", -1L, "\u539f\u58f0", "", "", new HashMap());
        f321274g = new MJMaterialInfo(-1, "", -1L, "\u65e0", "", "", new HashMap());
    }

    public c(MJMaterialInfo info, Segment segment, lo0.i materialLoadState, boolean z16) {
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        this.f321275a = info;
        this.f321276b = segment;
        this.f321277c = materialLoadState;
        this.f321278d = z16;
    }

    public static c a(c cVar, MJMaterialInfo info, Segment segment, lo0.i materialLoadState, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            info = cVar.f321275a;
        }
        if ((i16 & 2) != 0) {
            segment = cVar.f321276b;
        }
        if ((i16 & 4) != 0) {
            materialLoadState = cVar.f321277c;
        }
        if ((i16 & 8) != 0) {
            z16 = cVar.f321278d;
        }
        cVar.getClass();
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        return new c(info, segment, materialLoadState, z16);
    }

    public final boolean b() {
        MJMaterialInfo mJMaterialInfo = this.f321275a;
        o.g(mJMaterialInfo, "<this>");
        String str = mJMaterialInfo.f29674b;
        o.f(str, "getMaterialID(...)");
        a aVar = a.f321267e;
        return i0.w(str, "OriginTimbre", false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f321275a, cVar.f321275a) && o.b(this.f321276b, cVar.f321276b) && this.f321277c == cVar.f321277c && this.f321278d == cVar.f321278d;
    }

    public int hashCode() {
        int iHashCode = this.f321275a.hashCode() * 31;
        Segment segment = this.f321276b;
        return ((((iHashCode + (segment == null ? 0 : segment.hashCode())) * 31) + this.f321277c.hashCode()) * 31) + Boolean.hashCode(this.f321278d);
    }

    public String toString() {
        return "TimbreMaterialInfo(info=" + this.f321275a + ", segment=" + this.f321276b + ", materialLoadState=" + this.f321277c + ", isSelected=" + this.f321278d + ')';
    }
}
