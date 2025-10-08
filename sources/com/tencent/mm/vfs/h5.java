package com.tencent.mm.vfs;

/* loaded from: classes3.dex */
public class h5 {

    /* renamed from: a, reason: collision with root package name */
    public final long f199664a;

    /* renamed from: b, reason: collision with root package name */
    public final long f199665b;

    public h5(long j16, long j17) {
        this.f199664a = j16;
        this.f199665b = j17;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) obj;
        return h5Var.f199664a == this.f199664a && h5Var.f199665b == this.f199665b;
    }

    public int hashCode() {
        return Long.hashCode(this.f199664a) ^ Long.hashCode(this.f199665b);
    }
}
