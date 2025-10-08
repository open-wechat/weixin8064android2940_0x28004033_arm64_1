package nv2;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f314804a;

    /* renamed from: b, reason: collision with root package name */
    public final int f314805b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f314806c;

    /* renamed from: d, reason: collision with root package name */
    public final String f314807d;

    /* renamed from: e, reason: collision with root package name */
    public final String f314808e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f314809f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f314810g;

    /* renamed from: h, reason: collision with root package name */
    public long f314811h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f314812i;

    /* renamed from: j, reason: collision with root package name */
    public long f314813j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f314814k;

    public c(String key, int i16, boolean z16, String reportStr, String str, boolean z17, boolean z18, long j16, boolean z19, long j17, boolean z26) {
        o.g(key, "key");
        o.g(reportStr, "reportStr");
        this.f314804a = key;
        this.f314805b = i16;
        this.f314806c = z16;
        this.f314807d = reportStr;
        this.f314808e = str;
        this.f314809f = z17;
        this.f314810g = z18;
        this.f314811h = j16;
        this.f314812i = z19;
        this.f314813j = j17;
        this.f314814k = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f314804a, cVar.f314804a) && this.f314805b == cVar.f314805b && this.f314806c == cVar.f314806c && o.b(this.f314807d, cVar.f314807d) && o.b(this.f314808e, cVar.f314808e) && this.f314809f == cVar.f314809f && this.f314810g == cVar.f314810g && this.f314811h == cVar.f314811h && this.f314812i == cVar.f314812i && this.f314813j == cVar.f314813j && this.f314814k == cVar.f314814k;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f314804a.hashCode() * 31) + Integer.hashCode(this.f314805b)) * 31) + Boolean.hashCode(this.f314806c)) * 31) + this.f314807d.hashCode()) * 31;
        String str = this.f314808e;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f314809f)) * 31) + Boolean.hashCode(this.f314810g)) * 31) + Long.hashCode(this.f314811h)) * 31) + Boolean.hashCode(this.f314812i)) * 31) + Long.hashCode(this.f314813j)) * 31) + Boolean.hashCode(this.f314814k);
    }

    public String toString() {
        return "FeedTimeReportStruct(key=" + this.f314804a + ", logId=" + this.f314805b + ", reportOnExit=" + this.f314806c + ", reportStr=" + this.f314807d + ", timePlaceHolderKey=" + this.f314808e + ", markTimeStart=" + this.f314809f + ", isReportNow=" + this.f314810g + ", reportDuration=" + this.f314811h + ", isTimeMillSecond=" + this.f314812i + ", startTime=" + this.f314813j + ", recordOpenOtherPage=" + this.f314814k + ')';
    }
}
