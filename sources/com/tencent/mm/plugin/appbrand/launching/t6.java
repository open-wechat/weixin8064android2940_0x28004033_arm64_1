package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class t6 extends u6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f80321a;

    /* renamed from: b, reason: collision with root package name */
    public final long f80322b;

    public t6(int i16, long j16) {
        super(null);
        this.f80321a = i16;
        this.f80322b = j16;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.u6
    public int a() {
        return this.f80321a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6)) {
            return false;
        }
        t6 t6Var = (t6) obj;
        return this.f80321a == t6Var.f80321a && this.f80322b == t6Var.f80322b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f80321a) * 31) + Long.hashCode(this.f80322b);
    }

    public String toString() {
        StringBuilder sb6;
        long j16 = this.f80322b;
        int i16 = this.f80321a;
        if (j16 >= 0) {
            sb6 = new StringBuilder("VERSION(");
            sb6.append(i16);
            sb6.append('|');
            sb6.append(j16);
        } else {
            sb6 = new StringBuilder("VERSION(");
            sb6.append(i16);
        }
        sb6.append(')');
        return sb6.toString();
    }

    public /* synthetic */ t6(int i16, long j16, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, (i17 & 2) != 0 ? -1L : j16);
    }
}
