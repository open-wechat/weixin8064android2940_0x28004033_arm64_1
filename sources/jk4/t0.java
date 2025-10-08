package jk4;

import java.util.Map;

/* loaded from: classes9.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f280769a;

    /* renamed from: b, reason: collision with root package name */
    public final String f280770b;

    /* renamed from: c, reason: collision with root package name */
    public final String f280771c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f280772d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f280773e;

    public t0(int i16, String itemInfo, String docInfo, boolean z16, Map extInfo) {
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        kotlin.jvm.internal.o.g(docInfo, "docInfo");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f280769a = i16;
        this.f280770b = itemInfo;
        this.f280771c = docInfo;
        this.f280772d = z16;
        this.f280773e = extInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f280769a == t0Var.f280769a && kotlin.jvm.internal.o.b(this.f280770b, t0Var.f280770b) && kotlin.jvm.internal.o.b(this.f280771c, t0Var.f280771c) && this.f280772d == t0Var.f280772d && kotlin.jvm.internal.o.b(this.f280773e, t0Var.f280773e);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f280769a) * 31) + this.f280770b.hashCode()) * 31) + this.f280771c.hashCode()) * 31) + Boolean.hashCode(this.f280772d)) * 31) + this.f280773e.hashCode();
    }

    public String toString() {
        return "Report26897Item(actionId=" + this.f280769a + ", itemInfo=" + this.f280770b + ", docInfo=" + this.f280771c + ", isCache=" + this.f280772d + ", extInfo=" + this.f280773e + ')';
    }

    public /* synthetic */ t0(int i16, String str, String str2, boolean z16, Map map, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, str, str2, z16, (i17 & 16) != 0 ? ph5.q0.f327432d : map);
    }
}
