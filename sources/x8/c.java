package x8;

/* loaded from: classes15.dex */
public final class c implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f421367d;

    /* renamed from: e, reason: collision with root package name */
    public final long f421368e;

    /* renamed from: f, reason: collision with root package name */
    public final int f421369f;

    /* renamed from: g, reason: collision with root package name */
    public final long f421370g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f421371h;

    /* renamed from: i, reason: collision with root package name */
    public final String f421372i;

    /* renamed from: m, reason: collision with root package name */
    public final String f421373m;

    /* renamed from: n, reason: collision with root package name */
    public final long f421374n;

    /* renamed from: o, reason: collision with root package name */
    public final long f421375o;

    public c(String str, long j16, int i16, long j17, boolean z16, String str2, String str3, long j18, long j19) {
        this.f421367d = str;
        this.f421368e = j16;
        this.f421369f = i16;
        this.f421370g = j17;
        this.f421371h = z16;
        this.f421372i = str2;
        this.f421373m = str3;
        this.f421374n = j18;
        this.f421375o = j19;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Long l16 = (Long) obj;
        long jLongValue = l16.longValue();
        long j16 = this.f421370g;
        if (j16 > jLongValue) {
            return 1;
        }
        return j16 < l16.longValue() ? -1 : 0;
    }
}
