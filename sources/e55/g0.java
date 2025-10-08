package e55;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f218795a;

    /* renamed from: b, reason: collision with root package name */
    public final int f218796b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f218797c;

    public g0(int i16, int i17, int[] loc) {
        kotlin.jvm.internal.o.g(loc, "loc");
        this.f218795a = i16;
        this.f218796b = i17;
        this.f218797c = loc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f218795a == g0Var.f218795a && this.f218796b == g0Var.f218796b && kotlin.jvm.internal.o.b(this.f218797c, g0Var.f218797c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f218795a) * 31) + Integer.hashCode(this.f218796b)) * 31) + Arrays.hashCode(this.f218797c);
    }

    public String toString() {
        return "AnimViewParam(width=" + this.f218795a + ", height=" + this.f218796b + ", loc=" + Arrays.toString(this.f218797c) + ')';
    }
}
