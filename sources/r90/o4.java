package r90;

/* loaded from: classes4.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f343506a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f343507b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f343508c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f343509d;

    /* renamed from: e, reason: collision with root package name */
    public int f343510e;

    /* renamed from: f, reason: collision with root package name */
    public String f343511f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f343512g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f343513h;

    /* renamed from: i, reason: collision with root package name */
    public String f343514i;

    public o4() {
        this(false, false, false, false, 0, null, false, false, null, 511, null);
    }

    public final void a(boolean z16) {
        this.f343506a = z16;
    }

    public final void b(boolean z16) {
        this.f343507b = z16;
    }

    public final void c(boolean z16) {
        this.f343513h = z16;
    }

    public final void d(boolean z16) {
        this.f343512g = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return this.f343506a == o4Var.f343506a && this.f343507b == o4Var.f343507b && this.f343508c == o4Var.f343508c && this.f343509d == o4Var.f343509d && this.f343510e == o4Var.f343510e && kotlin.jvm.internal.o.b(this.f343511f, o4Var.f343511f) && this.f343512g == o4Var.f343512g && this.f343513h == o4Var.f343513h && kotlin.jvm.internal.o.b(this.f343514i, o4Var.f343514i);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.f343506a) * 31) + Boolean.hashCode(this.f343507b)) * 31) + Boolean.hashCode(this.f343508c)) * 31) + Boolean.hashCode(this.f343509d)) * 31) + Integer.hashCode(this.f343510e)) * 31;
        String str = this.f343511f;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f343512g)) * 31) + Boolean.hashCode(this.f343513h)) * 31) + this.f343514i.hashCode();
    }

    public String toString() {
        return "SnsJumpData(clearTopActivity=" + this.f343506a + ", loadInit=" + this.f343507b + ", enterByRed=" + this.f343508c + ", notifyOpen=" + this.f343509d + ", unreadCount=" + this.f343510e + ", newFeedId=" + this.f343511f + ", isResume=" + this.f343512g + ", needResendAllFailSns=" + this.f343513h + ", redDotInfo=" + this.f343514i + ')';
    }

    public o4(boolean z16, boolean z17, boolean z18, boolean z19, int i16, String str, boolean z26, boolean z27, String redDotInfo, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? false : z16;
        z17 = (i17 & 2) != 0 ? true : z17;
        z18 = (i17 & 4) != 0 ? false : z18;
        z19 = (i17 & 8) != 0 ? false : z19;
        i16 = (i17 & 16) != 0 ? 0 : i16;
        str = (i17 & 32) != 0 ? null : str;
        z26 = (i17 & 64) != 0 ? true : z26;
        z27 = (i17 & 128) != 0 ? false : z27;
        redDotInfo = (i17 & 256) != 0 ? "" : redDotInfo;
        kotlin.jvm.internal.o.g(redDotInfo, "redDotInfo");
        this.f343506a = z16;
        this.f343507b = z17;
        this.f343508c = z18;
        this.f343509d = z19;
        this.f343510e = i16;
        this.f343511f = str;
        this.f343512g = z26;
        this.f343513h = z27;
        this.f343514i = redDotInfo;
    }
}
