package pp2;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f329396a;

    /* renamed from: b, reason: collision with root package name */
    public String f329397b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f329398c;

    /* renamed from: d, reason: collision with root package name */
    public final String f329399d;

    /* renamed from: e, reason: collision with root package name */
    public final String f329400e;

    public a(String sdkUserId, String userName, boolean z16, String nickName, String avatarUrl) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(avatarUrl, "avatarUrl");
        this.f329396a = sdkUserId;
        this.f329397b = userName;
        this.f329398c = z16;
        this.f329399d = nickName;
        this.f329400e = avatarUrl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f329396a, aVar.f329396a) && kotlin.jvm.internal.o.b(this.f329397b, aVar.f329397b) && this.f329398c == aVar.f329398c && kotlin.jvm.internal.o.b(this.f329399d, aVar.f329399d) && kotlin.jvm.internal.o.b(this.f329400e, aVar.f329400e);
    }

    public int hashCode() {
        return (((((((this.f329396a.hashCode() * 31) + this.f329397b.hashCode()) * 31) + Boolean.hashCode(this.f329398c)) * 31) + this.f329399d.hashCode()) * 31) + this.f329400e.hashCode();
    }

    public String toString() {
        return "AnchorData(sdkUserId=" + this.f329396a + ", userName=" + this.f329397b + ", audioMode=" + this.f329398c + ", nickName=" + this.f329399d + ", avatarUrl=" + this.f329400e + ')';
    }

    public /* synthetic */ a(String str, String str2, boolean z16, String str3, String str4, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? "" : str, (i16 & 2) != 0 ? "" : str2, (i16 & 4) != 0 ? false : z16, (i16 & 8) != 0 ? "" : str3, (i16 & 16) != 0 ? "" : str4);
    }
}
