package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f75187a;

    /* renamed from: b, reason: collision with root package name */
    public final long f75188b;

    /* renamed from: c, reason: collision with root package name */
    public final long f75189c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f75190d;

    /* renamed from: e, reason: collision with root package name */
    public long f75191e;

    /* renamed from: f, reason: collision with root package name */
    public long f75192f;

    /* renamed from: g, reason: collision with root package name */
    public long f75193g;

    /* renamed from: h, reason: collision with root package name */
    public long f75194h;

    /* renamed from: i, reason: collision with root package name */
    public long f75195i;

    public o0(int i16, long j16, long j17, boolean z16, long j18, long j19, long j26, long j27, long j28, int i17, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i17 & 8) != 0 ? false : z16;
        long j29 = (i17 & 16) != 0 ? 0L : j18;
        long j36 = (i17 & 32) != 0 ? 0L : j19;
        long j37 = (i17 & 64) != 0 ? 0L : j26;
        long j38 = (i17 & 128) != 0 ? 0L : j27;
        long j39 = (i17 & 256) == 0 ? j28 : 0L;
        this.f75187a = i16;
        this.f75188b = j16;
        this.f75189c = j17;
        this.f75190d = z17;
        this.f75191e = j29;
        this.f75192f = j36;
        this.f75193g = j37;
        this.f75194h = j38;
        this.f75195i = j39;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f75187a == o0Var.f75187a && this.f75188b == o0Var.f75188b && this.f75189c == o0Var.f75189c && this.f75190d == o0Var.f75190d && this.f75191e == o0Var.f75191e && this.f75192f == o0Var.f75192f && this.f75193g == o0Var.f75193g && this.f75194h == o0Var.f75194h && this.f75195i == o0Var.f75195i;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.f75187a) * 31) + Long.hashCode(this.f75188b)) * 31) + Long.hashCode(this.f75189c)) * 31) + Boolean.hashCode(this.f75190d)) * 31) + Long.hashCode(this.f75191e)) * 31) + Long.hashCode(this.f75192f)) * 31) + Long.hashCode(this.f75193g)) * 31) + Long.hashCode(this.f75194h)) * 31) + Long.hashCode(this.f75195i);
    }

    public String toString() {
        return "JSOperateWxDataProfileContext(queueLength=" + this.f75187a + ", wxdataQueueTimestamp=" + this.f75188b + ", wxdataDequeueTimestamp=" + this.f75189c + ", isConfirm=" + this.f75190d + ", beginCGITimestamp=" + this.f75191e + ", CGICallbackTimestamp=" + this.f75192f + ", beginCGITimestampAfterConfirm=" + this.f75193g + ", CGICallbackTimestampAfterConfirm=" + this.f75194h + ", wxlibCallbackTimestamp=" + this.f75195i + ')';
    }
}
