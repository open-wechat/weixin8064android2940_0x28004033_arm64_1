package com.tencent.mm.feature.performance;

/* loaded from: classes11.dex */
public final class n3 {

    /* renamed from: a, reason: collision with root package name */
    public long f63668a;

    /* renamed from: b, reason: collision with root package name */
    public long f63669b;

    /* renamed from: c, reason: collision with root package name */
    public long f63670c;

    /* renamed from: d, reason: collision with root package name */
    public long f63671d;

    /* renamed from: e, reason: collision with root package name */
    public long f63672e;

    public n3(long j16, long j17, long j18, long j19, long j26, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? 0L : j16;
        j17 = (i16 & 2) != 0 ? 0L : j17;
        j18 = (i16 & 4) != 0 ? 0L : j18;
        j19 = (i16 & 8) != 0 ? 0L : j19;
        j26 = (i16 & 16) != 0 ? 0L : j26;
        this.f63668a = j16;
        this.f63669b = j17;
        this.f63670c = j18;
        this.f63671d = j19;
        this.f63672e = j26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return this.f63668a == n3Var.f63668a && this.f63669b == n3Var.f63669b && this.f63670c == n3Var.f63670c && this.f63671d == n3Var.f63671d && this.f63672e == n3Var.f63672e;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.f63668a) * 31) + Long.hashCode(this.f63669b)) * 31) + Long.hashCode(this.f63670c)) * 31) + Long.hashCode(this.f63671d)) * 31) + Long.hashCode(this.f63672e);
    }

    public String toString() {
        return "ProcStats(sysMs=" + this.f63668a + ", usrMs=" + this.f63669b + ", startCount=" + this.f63670c + ", exitCount=" + this.f63671d + ", cpuTimeMs=" + this.f63672e + ')';
    }
}
