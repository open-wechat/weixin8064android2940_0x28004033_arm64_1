package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public long f182876a;

    /* renamed from: b, reason: collision with root package name */
    public long f182877b;

    /* renamed from: c, reason: collision with root package name */
    public int f182878c;

    /* renamed from: d, reason: collision with root package name */
    public long f182879d;

    /* renamed from: e, reason: collision with root package name */
    public long f182880e;

    /* renamed from: f, reason: collision with root package name */
    public long f182881f;

    /* renamed from: g, reason: collision with root package name */
    public long f182882g;

    public s(long j16, long j17, int i16, long j18, long j19, long j26, long j27, int i17, kotlin.jvm.internal.i iVar) {
        long j28 = (i17 & 1) != 0 ? 0L : j16;
        long j29 = (i17 & 2) != 0 ? 0L : j17;
        int i18 = (i17 & 4) != 0 ? 0 : i16;
        long j36 = (i17 & 8) != 0 ? 0L : j18;
        long j37 = (i17 & 16) != 0 ? 0L : j19;
        long j38 = (i17 & 32) != 0 ? 0L : j26;
        long j39 = (i17 & 64) == 0 ? j27 : 0L;
        this.f182876a = j28;
        this.f182877b = j29;
        this.f182878c = i18;
        this.f182879d = j36;
        this.f182880e = j37;
        this.f182881f = j38;
        this.f182882g = j39;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f182876a == sVar.f182876a && this.f182877b == sVar.f182877b && this.f182878c == sVar.f182878c && this.f182879d == sVar.f182879d && this.f182880e == sVar.f182880e && this.f182881f == sVar.f182881f && this.f182882g == sVar.f182882g;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.f182876a) * 31) + Long.hashCode(this.f182877b)) * 31) + Integer.hashCode(this.f182878c)) * 31) + Long.hashCode(this.f182879d)) * 31) + Long.hashCode(this.f182880e)) * 31) + Long.hashCode(this.f182881f)) * 31) + Long.hashCode(this.f182882g);
    }

    public String toString() {
        return "CostStatistics(totalMs=" + this.f182876a + ", frameCount=" + this.f182877b + ", fileCount=" + this.f182878c + ", maxReadMs=" + this.f182879d + ", maxDecodeMs=" + this.f182880e + ", maxConvertMs=" + this.f182881f + ", maxOcrMs=" + this.f182882g + ')';
    }
}
