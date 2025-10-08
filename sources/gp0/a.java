package gp0;

import com.tencent.maas.material.MJMaterialInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final MJMaterialInfo f255097a;

    /* renamed from: b, reason: collision with root package name */
    public final lo0.i f255098b;

    public a(MJMaterialInfo info, lo0.i materialLoadState) {
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        this.f255097a = info;
        this.f255098b = materialLoadState;
    }

    public static a a(a aVar, MJMaterialInfo info, lo0.i materialLoadState, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            info = aVar.f255097a;
        }
        if ((i16 & 2) != 0) {
            materialLoadState = aVar.f255098b;
        }
        aVar.getClass();
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        return new a(info, materialLoadState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f255097a, aVar.f255097a) && this.f255098b == aVar.f255098b;
    }

    public int hashCode() {
        return (this.f255097a.hashCode() * 31) + this.f255098b.hashCode();
    }

    public String toString() {
        return "ClipData(info=" + this.f255097a + ", materialLoadState=" + this.f255098b + ')';
    }
}
