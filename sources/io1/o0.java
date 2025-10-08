package io1;

/* loaded from: classes10.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f271621a;

    /* renamed from: b, reason: collision with root package name */
    public final long f271622b;

    /* renamed from: c, reason: collision with root package name */
    public final long f271623c;

    /* renamed from: d, reason: collision with root package name */
    public final long f271624d;

    /* renamed from: e, reason: collision with root package name */
    public final long f271625e;

    public o0(long j16, long j17, long j18, long j19, long j26) {
        this.f271621a = j16;
        this.f271622b = j17;
        this.f271623c = j18;
        this.f271624d = j19;
        this.f271625e = j26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f271621a == o0Var.f271621a && this.f271622b == o0Var.f271622b && this.f271623c == o0Var.f271623c && this.f271624d == o0Var.f271624d && this.f271625e == o0Var.f271625e;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.f271621a) * 31) + Long.hashCode(this.f271622b)) * 31) + Long.hashCode(this.f271623c)) * 31) + Long.hashCode(this.f271624d)) * 31) + Long.hashCode(this.f271625e);
    }

    public String toString() {
        return "LastTaskCompressedResult(compressedSize=" + this.f271621a + ", sendCompressedSize=" + this.f271622b + ", recvCompressedSize=" + this.f271623c + ", sendExpectedSize=" + this.f271624d + ", recvExpectedSize=" + this.f271625e + ')';
    }
}
