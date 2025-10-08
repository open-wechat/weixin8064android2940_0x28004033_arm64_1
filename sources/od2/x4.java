package od2;

/* loaded from: classes9.dex */
public final class x4 {

    /* renamed from: a, reason: collision with root package name */
    public String f318682a;

    /* renamed from: b, reason: collision with root package name */
    public String f318683b;

    /* renamed from: c, reason: collision with root package name */
    public String f318684c;

    /* renamed from: d, reason: collision with root package name */
    public String f318685d;

    /* renamed from: e, reason: collision with root package name */
    public int f318686e;

    /* renamed from: f, reason: collision with root package name */
    public String f318687f;

    /* renamed from: g, reason: collision with root package name */
    public int f318688g;

    /* renamed from: h, reason: collision with root package name */
    public int f318689h;

    /* renamed from: i, reason: collision with root package name */
    public int f318690i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f318691j;

    /* renamed from: k, reason: collision with root package name */
    public int f318692k;

    public x4(String str, String str2, String str3, String str4, int i16, String str5, int i17, int i18, int i19, boolean z16, int i26, int i27, kotlin.jvm.internal.i iVar) {
        str = (i27 & 1) != 0 ? null : str;
        str2 = (i27 & 2) != 0 ? null : str2;
        str3 = (i27 & 4) != 0 ? null : str3;
        str4 = (i27 & 8) != 0 ? null : str4;
        i16 = (i27 & 16) != 0 ? 0 : i16;
        str5 = (i27 & 32) != 0 ? null : str5;
        i17 = (i27 & 64) != 0 ? 0 : i17;
        i18 = (i27 & 128) != 0 ? 0 : i18;
        i19 = (i27 & 256) != 0 ? 0 : i19;
        z16 = (i27 & 512) != 0 ? false : z16;
        i26 = (i27 & 1024) != 0 ? 0 : i26;
        this.f318682a = str;
        this.f318683b = str2;
        this.f318684c = str3;
        this.f318685d = str4;
        this.f318686e = i16;
        this.f318687f = str5;
        this.f318688g = i17;
        this.f318689h = i18;
        this.f318690i = i19;
        this.f318691j = z16;
        this.f318692k = i26;
    }

    public final boolean a() {
        return this.f318690i == 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        return kotlin.jvm.internal.o.b(this.f318682a, x4Var.f318682a) && kotlin.jvm.internal.o.b(this.f318683b, x4Var.f318683b) && kotlin.jvm.internal.o.b(this.f318684c, x4Var.f318684c) && kotlin.jvm.internal.o.b(this.f318685d, x4Var.f318685d) && this.f318686e == x4Var.f318686e && kotlin.jvm.internal.o.b(this.f318687f, x4Var.f318687f) && this.f318688g == x4Var.f318688g && this.f318689h == x4Var.f318689h && this.f318690i == x4Var.f318690i && this.f318691j == x4Var.f318691j && this.f318692k == x4Var.f318692k;
    }

    public int hashCode() {
        String str = this.f318682a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f318683b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f318684c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f318685d;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.f318686e)) * 31;
        String str5 = this.f318687f;
        return ((((((((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + Integer.hashCode(this.f318688g)) * 31) + Integer.hashCode(this.f318689h)) * 31) + Integer.hashCode(this.f318690i)) * 31) + Boolean.hashCode(this.f318691j)) * 31) + Integer.hashCode(this.f318692k);
    }

    public String toString() {
        return "FinderLiveKtvSongBasicInfo(song_mid=" + this.f318682a + ", song_name=" + this.f318683b + ", singer_mid=" + this.f318684c + ", singer_name=" + this.f318685d + ", duration=" + this.f318686e + ", cover=" + this.f318687f + ", has_note=" + this.f318688g + ", has_song_fileid=" + this.f318689h + ", has_added=" + this.f318690i + ", isDownloading=" + this.f318691j + ", downloadProgress=" + this.f318692k + ')';
    }
}
