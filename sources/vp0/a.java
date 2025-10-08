package vp0;

import com.tencent.maas.material.MJMaterialInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final MJMaterialInfo f385285a;

    /* renamed from: b, reason: collision with root package name */
    public final lo0.i f385286b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f385287c;

    public a(MJMaterialInfo info, lo0.i materialLoadState, boolean z16) {
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        this.f385285a = info;
        this.f385286b = materialLoadState;
        this.f385287c = z16;
    }

    public static a a(a aVar, MJMaterialInfo info, lo0.i materialLoadState, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            info = aVar.f385285a;
        }
        if ((i16 & 2) != 0) {
            materialLoadState = aVar.f385286b;
        }
        if ((i16 & 4) != 0) {
            z16 = aVar.f385287c;
        }
        aVar.getClass();
        o.g(info, "info");
        o.g(materialLoadState, "materialLoadState");
        return new a(info, materialLoadState, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f385285a, aVar.f385285a) && this.f385286b == aVar.f385286b && this.f385287c == aVar.f385287c;
    }

    public int hashCode() {
        return (((this.f385285a.hashCode() * 31) + this.f385286b.hashCode()) * 31) + Boolean.hashCode(this.f385287c);
    }

    public String toString() {
        return "StickerData(info=" + this.f385285a + ", materialLoadState=" + this.f385286b + ", isSelected=" + this.f385287c + ')';
    }
}
