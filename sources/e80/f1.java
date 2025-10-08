package e80;

/* loaded from: classes4.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final h1 f219647a;

    /* renamed from: b, reason: collision with root package name */
    public final String f219648b;

    /* renamed from: c, reason: collision with root package name */
    public final String f219649c;

    /* renamed from: d, reason: collision with root package name */
    public long f219650d;

    /* renamed from: e, reason: collision with root package name */
    public String f219651e;

    /* renamed from: f, reason: collision with root package name */
    public final String f219652f;

    /* renamed from: g, reason: collision with root package name */
    public final long f219653g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f219654h;

    /* renamed from: i, reason: collision with root package name */
    public int f219655i;

    /* renamed from: j, reason: collision with root package name */
    public long f219656j;

    /* renamed from: k, reason: collision with root package name */
    public final String f219657k;

    public f1(h1 type, String str, String str2, long j16, String str3, String str4, long j17, boolean z16, int i16, long j18, String str5, int i17, kotlin.jvm.internal.i iVar) {
        String string;
        String str6 = (i17 & 2) != 0 ? null : str;
        String str7 = (i17 & 4) == 0 ? str2 : null;
        long j19 = (i17 & 8) != 0 ? -1L : j16;
        String str8 = (i17 & 16) != 0 ? "" : str3;
        String str9 = (i17 & 32) == 0 ? str4 : "";
        long j26 = (i17 & 64) == 0 ? j17 : -1L;
        boolean z17 = (i17 & 128) != 0 ? true : z16;
        int i18 = (i17 & 256) != 0 ? 0 : i16;
        long j27 = (i17 & 512) != 0 ? 0L : j18;
        if ((i17 & 1024) != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j26);
            sb6.append('_');
            sb6.append(str6 != null ? str6.hashCode() : 0);
            string = sb6.toString();
        } else {
            string = str5;
        }
        kotlin.jvm.internal.o.g(type, "type");
        this.f219647a = type;
        this.f219648b = str6;
        this.f219649c = str7;
        this.f219650d = j19;
        this.f219651e = str8;
        this.f219652f = str9;
        this.f219653g = j26;
        this.f219654h = z17;
        this.f219655i = i18;
        this.f219656j = j27;
        this.f219657k = string;
    }

    public final boolean a() {
        return this.f219647a == h1.f219669e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return this.f219647a == f1Var.f219647a && kotlin.jvm.internal.o.b(this.f219648b, f1Var.f219648b) && kotlin.jvm.internal.o.b(this.f219649c, f1Var.f219649c) && this.f219650d == f1Var.f219650d && kotlin.jvm.internal.o.b(this.f219651e, f1Var.f219651e) && kotlin.jvm.internal.o.b(this.f219652f, f1Var.f219652f) && this.f219653g == f1Var.f219653g && this.f219654h == f1Var.f219654h && this.f219655i == f1Var.f219655i && this.f219656j == f1Var.f219656j && kotlin.jvm.internal.o.b(this.f219657k, f1Var.f219657k);
    }

    public int hashCode() {
        int iHashCode = this.f219647a.hashCode() * 31;
        String str = this.f219648b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f219649c;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.f219650d)) * 31;
        String str3 = this.f219651e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f219652f;
        int iHashCode5 = (((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Long.hashCode(this.f219653g)) * 31) + Boolean.hashCode(this.f219654h)) * 31) + Integer.hashCode(this.f219655i)) * 31) + Long.hashCode(this.f219656j)) * 31;
        String str5 = this.f219657k;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "MediaOptModel(type=" + this.f219647a + ", path=" + this.f219648b + ", thumb=" + this.f219649c + ", durationMs=" + this.f219650d + ", livePhotoVideoPath=" + this.f219651e + ", livePhotoTempVideoPath=" + this.f219652f + ", mediaId=" + this.f219653g + ", compress=" + this.f219654h + ", parseState=" + this.f219655i + ", coverTimeStampMs=" + this.f219656j + ", mediaUniqueKey=" + this.f219657k + ')';
    }
}
