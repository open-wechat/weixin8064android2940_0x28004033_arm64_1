package hi4;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements gi4.h {

    /* renamed from: a, reason: collision with root package name */
    public final int f261975a;

    /* renamed from: b, reason: collision with root package name */
    public final int f261976b;

    /* renamed from: c, reason: collision with root package name */
    public final int f261977c;

    /* renamed from: d, reason: collision with root package name */
    public final String f261978d;

    /* renamed from: e, reason: collision with root package name */
    public final int f261979e;

    /* renamed from: f, reason: collision with root package name */
    public final String f261980f;

    /* renamed from: g, reason: collision with root package name */
    public final int f261981g;

    public a(int i16, int i17, int i18, String searchId, int i19, String sessionId, int i26, int i27, i iVar) {
        i17 = (i27 & 2) != 0 ? 0 : i17;
        searchId = (i27 & 8) != 0 ? "" : searchId;
        i19 = (i27 & 16) != 0 ? 0 : i19;
        i26 = (i27 & 64) != 0 ? 2 : i26;
        o.g(searchId, "searchId");
        o.g(sessionId, "sessionId");
        this.f261975a = i16;
        this.f261976b = i17;
        this.f261977c = i18;
        this.f261978d = searchId;
        this.f261979e = i19;
        this.f261980f = sessionId;
        this.f261981g = i26;
    }

    @Override // gi4.h
    public void a() {
        ql3.f.INSTANCE.kvStat(12845, this.f261975a + ',' + this.f261976b + ',' + this.f261977c + ',' + this.f261978d + ',' + this.f261979e + ',' + this.f261980f + ",," + this.f261981g);
    }

    @Override // gi4.h
    public gi4.h b(gi4.h item) {
        o.g(item, "item");
        return null;
    }

    @Override // gi4.h
    public String c() {
        return "12845-" + this.f261980f + ',' + this.f261975a + ',' + this.f261977c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f261975a == aVar.f261975a && this.f261976b == aVar.f261976b && this.f261977c == aVar.f261977c && o.b(this.f261978d, aVar.f261978d) && this.f261979e == aVar.f261979e && o.b(this.f261980f, aVar.f261980f) && this.f261981g == aVar.f261981g;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f261975a) * 31) + Integer.hashCode(this.f261976b)) * 31) + Integer.hashCode(this.f261977c)) * 31) + this.f261978d.hashCode()) * 31) + Integer.hashCode(this.f261979e)) * 31) + this.f261980f.hashCode()) * 31) + Integer.hashCode(this.f261981g);
    }

    public String toString() {
        return "FTSReportItem12845(businessType=" + this.f261975a + ", guideStyle=" + this.f261976b + ", scene=" + this.f261977c + ", searchId=" + this.f261978d + ", isTabGuide=" + this.f261979e + ", sessionId=" + this.f261980f + ", h5version=" + this.f261981g + ')';
    }
}
