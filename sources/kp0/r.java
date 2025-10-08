package kp0;

import com.tencent.maas.material.MJMaterialInfo;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final r f293441d = new r(new MJMaterialInfo(11, "Blank", -1, "\u65e0", "", "", new HashMap()), lo0.i.f298887f, true);

    /* renamed from: a, reason: collision with root package name */
    public final MJMaterialInfo f293442a;

    /* renamed from: b, reason: collision with root package name */
    public final lo0.i f293443b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f293444c;

    public r(MJMaterialInfo info, lo0.i materialLoadState, boolean z16) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(materialLoadState, "materialLoadState");
        this.f293442a = info;
        this.f293443b = materialLoadState;
        this.f293444c = z16;
    }

    public static r a(r rVar, MJMaterialInfo info, lo0.i materialLoadState, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            info = rVar.f293442a;
        }
        if ((i16 & 2) != 0) {
            materialLoadState = rVar.f293443b;
        }
        if ((i16 & 4) != 0) {
            z16 = rVar.f293444c;
        }
        rVar.getClass();
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(materialLoadState, "materialLoadState");
        return new r(info, materialLoadState, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f293442a, rVar.f293442a) && this.f293443b == rVar.f293443b && this.f293444c == rVar.f293444c;
    }

    public int hashCode() {
        return (((this.f293442a.hashCode() * 31) + this.f293443b.hashCode()) * 31) + Boolean.hashCode(this.f293444c);
    }

    public String toString() {
        return "TransitionMaterialInfo(info=" + this.f293442a + ", materialLoadState=" + this.f293443b + ", isSelected=" + this.f293444c + ')';
    }
}
