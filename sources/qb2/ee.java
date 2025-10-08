package qb2;

/* loaded from: classes3.dex */
public final class ee {

    /* renamed from: a, reason: collision with root package name */
    public String f334311a;

    /* renamed from: b, reason: collision with root package name */
    public long f334312b;

    /* renamed from: c, reason: collision with root package name */
    public int f334313c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f334314d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f334315e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f334316f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f334317g;

    /* renamed from: h, reason: collision with root package name */
    public String f334318h;

    /* renamed from: i, reason: collision with root package name */
    public final int f334319i;

    public ee(String songName, long j16, int i16, boolean z16, boolean z17, boolean z18, boolean z19, String str, int i17) {
        kotlin.jvm.internal.o.g(songName, "songName");
        this.f334311a = songName;
        this.f334312b = j16;
        this.f334313c = i16;
        this.f334314d = z16;
        this.f334315e = z17;
        this.f334316f = z18;
        this.f334317g = z19;
        this.f334318h = str;
        this.f334319i = i17;
    }

    public final boolean a() {
        return this.f334319i == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee)) {
            return false;
        }
        ee eeVar = (ee) obj;
        return kotlin.jvm.internal.o.b(this.f334311a, eeVar.f334311a) && this.f334312b == eeVar.f334312b && this.f334313c == eeVar.f334313c && this.f334314d == eeVar.f334314d && this.f334315e == eeVar.f334315e && this.f334316f == eeVar.f334316f && this.f334317g == eeVar.f334317g && kotlin.jvm.internal.o.b(this.f334318h, eeVar.f334318h) && this.f334319i == eeVar.f334319i;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.f334311a.hashCode() * 31) + Long.hashCode(this.f334312b)) * 31) + Integer.hashCode(this.f334313c)) * 31) + Boolean.hashCode(this.f334314d)) * 31) + Boolean.hashCode(this.f334315e)) * 31) + Boolean.hashCode(this.f334316f)) * 31) + Boolean.hashCode(this.f334317g)) * 31;
        String str = this.f334318h;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f334319i);
    }

    public String toString() {
        return "songName :" + this.f334311a + ", heat: " + this.f334312b + ", select:" + this.f334314d;
    }

    public /* synthetic */ ee(String str, long j16, int i16, boolean z16, boolean z17, boolean z18, boolean z19, String str2, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, j16, (i18 & 4) != 0 ? 3 : i16, (i18 & 8) != 0 ? false : z16, (i18 & 16) != 0 ? true : z17, (i18 & 32) != 0 ? false : z18, (i18 & 64) != 0 ? false : z19, (i18 & 128) != 0 ? null : str2, (i18 & 256) != 0 ? 0 : i17);
    }
}
