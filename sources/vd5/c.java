package vd5;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f381167a;

    /* renamed from: b, reason: collision with root package name */
    public final long f381168b;

    /* renamed from: c, reason: collision with root package name */
    public final long f381169c;

    /* renamed from: d, reason: collision with root package name */
    public final String f381170d;

    /* renamed from: e, reason: collision with root package name */
    public long f381171e;

    /* renamed from: f, reason: collision with root package name */
    public final float f381172f;

    public c(String str, long j16, long j17, String str2) {
        this.f381167a = str;
        this.f381168b = j16;
        this.f381169c = j17;
        this.f381170d = str2;
        this.f381172f = j17 > 1 ? (j16 * 1.0f) / j17 : 1.0f;
        this.f381171e = System.currentTimeMillis();
    }

    public boolean equals(Object obj) {
        return this.f381167a.equals(obj);
    }

    public int hashCode() {
        return this.f381167a.hashCode();
    }

    public String toString() {
        return this.f381167a + " " + this.f381168b + " " + this.f381169c;
    }
}
