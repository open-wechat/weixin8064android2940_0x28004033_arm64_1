package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class s6 extends u6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f80293a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f80294b;

    /* renamed from: c, reason: collision with root package name */
    public final String f80295c;

    public s6(int i16, boolean z16, String str) {
        super(null);
        this.f80293a = i16;
        this.f80294b = z16;
        this.f80295c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6)) {
            return false;
        }
        s6 s6Var = (s6) obj;
        return this.f80293a == s6Var.f80293a && this.f80294b == s6Var.f80294b && kotlin.jvm.internal.o.b(this.f80295c, s6Var.f80295c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f80293a) * 31) + Boolean.hashCode(this.f80294b)) * 31;
        String str = this.f80295c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LATEST(");
        sb6.append(this.f80293a);
        sb6.append("|forceUpdate:");
        sb6.append(this.f80294b);
        sb6.append("|semver:");
        String str = this.f80295c;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(')');
        return sb6.toString();
    }

    public /* synthetic */ s6(int i16, boolean z16, String str, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? 0 : i16, (i17 & 2) != 0 ? false : z16, (i17 & 4) != 0 ? null : str);
    }
}
