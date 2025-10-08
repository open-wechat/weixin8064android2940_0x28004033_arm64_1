package jm2;

/* loaded from: classes.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f281112a;

    /* renamed from: b, reason: collision with root package name */
    public final int f281113b;

    /* renamed from: c, reason: collision with root package name */
    public final int f281114c;

    public i1(long j16, int i16, int i17) {
        this.f281112a = j16;
        this.f281113b = i16;
        this.f281114c = i17;
    }

    public boolean equals(Object obj) {
        i1 i1Var = obj instanceof i1 ? (i1) obj : null;
        return i1Var != null && i1Var.f281112a == this.f281112a && i1Var.f281113b == this.f281113b && i1Var.f281114c == this.f281114c;
    }

    public int hashCode() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f281112a);
        sb6.append('_');
        sb6.append(this.f281113b);
        sb6.append('_');
        sb6.append(this.f281114c);
        return sb6.toString().hashCode();
    }
}
