package l72;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f296333a;

    /* renamed from: b, reason: collision with root package name */
    public final String f296334b;

    /* renamed from: c, reason: collision with root package name */
    public final String f296335c;

    /* renamed from: d, reason: collision with root package name */
    public final String f296336d;

    /* renamed from: e, reason: collision with root package name */
    public final String f296337e;

    /* renamed from: f, reason: collision with root package name */
    public final int f296338f;

    /* renamed from: g, reason: collision with root package name */
    public final String f296339g;

    /* renamed from: h, reason: collision with root package name */
    public final int f296340h;

    /* renamed from: i, reason: collision with root package name */
    public final long f296341i;

    /* renamed from: j, reason: collision with root package name */
    public final int f296342j;

    public a(String animationId, String url, String urlResMd5, String fromUsername, String toUsername, int i16, String giftId, int i17, long j16, int i18) {
        kotlin.jvm.internal.o.g(animationId, "animationId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(urlResMd5, "urlResMd5");
        kotlin.jvm.internal.o.g(fromUsername, "fromUsername");
        kotlin.jvm.internal.o.g(toUsername, "toUsername");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        this.f296333a = animationId;
        this.f296334b = url;
        this.f296335c = urlResMd5;
        this.f296336d = fromUsername;
        this.f296337e = toUsername;
        this.f296338f = i16;
        this.f296339g = giftId;
        this.f296340h = i17;
        this.f296341i = j16;
        this.f296342j = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f296333a, aVar.f296333a) && kotlin.jvm.internal.o.b(this.f296334b, aVar.f296334b) && kotlin.jvm.internal.o.b(this.f296335c, aVar.f296335c) && kotlin.jvm.internal.o.b(this.f296336d, aVar.f296336d) && kotlin.jvm.internal.o.b(this.f296337e, aVar.f296337e) && this.f296338f == aVar.f296338f && kotlin.jvm.internal.o.b(this.f296339g, aVar.f296339g) && this.f296340h == aVar.f296340h && this.f296341i == aVar.f296341i && this.f296342j == aVar.f296342j;
    }

    public int hashCode() {
        return (((((((((((((((((this.f296333a.hashCode() * 31) + this.f296334b.hashCode()) * 31) + this.f296335c.hashCode()) * 31) + this.f296336d.hashCode()) * 31) + this.f296337e.hashCode()) * 31) + Integer.hashCode(this.f296338f)) * 31) + this.f296339g.hashCode()) * 31) + Integer.hashCode(this.f296340h)) * 31) + Long.hashCode(this.f296341i)) * 31) + Integer.hashCode(this.f296342j);
    }

    public String toString() {
        return "ScheduleQueueData(animationId=" + this.f296333a + ", url=" + this.f296334b + ", urlResMd5=" + this.f296335c + ", fromUsername=" + this.f296336d + ", toUsername=" + this.f296337e + ", upgradeNum=" + this.f296338f + ", giftId=" + this.f296339g + ", foregroundHeightPercentage=" + this.f296340h + ", attackGiftNumber=" + this.f296341i + ", timestamp=" + this.f296342j + ')';
    }
}
