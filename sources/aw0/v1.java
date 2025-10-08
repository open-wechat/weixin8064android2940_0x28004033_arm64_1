package aw0;

/* loaded from: classes5.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f10021a;

    /* renamed from: b, reason: collision with root package name */
    public int f10022b;

    public v1(boolean z16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? false : z16;
        i16 = (i17 & 2) != 0 ? 2 : i16;
        this.f10021a = z16;
        this.f10022b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f10021a == v1Var.f10021a && this.f10022b == v1Var.f10022b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f10021a) * 31) + Integer.hashCode(this.f10022b);
    }

    public String toString() {
        return "ParallelParam(enableParallel=" + this.f10021a + ", maxParallelSize=" + this.f10022b + ')';
    }
}
