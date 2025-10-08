package i82;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f268291d;

    /* renamed from: e, reason: collision with root package name */
    public final String f268292e;

    /* renamed from: f, reason: collision with root package name */
    public final String f268293f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f268294g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f268295h;

    public i(String str, String str2, String str3, boolean z16, boolean z17) {
        this.f268291d = str;
        this.f268292e = str2;
        this.f268293f = str3;
        this.f268294g = z16;
        this.f268295h = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return o.b(this.f268291d, iVar.f268291d) && o.b(this.f268292e, iVar.f268292e) && o.b(this.f268293f, iVar.f268293f) && this.f268294g == iVar.f268294g && this.f268295h == iVar.f268295h;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        String str = this.f268291d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f268292e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f268293f;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.f268294g)) * 31) + Boolean.hashCode(this.f268295h);
    }

    public String toString() {
        return "SendGiftTargetConvertData(userName=" + this.f268291d + ", nickName=" + this.f268292e + ", avatarUrl=" + this.f268293f + ", isAnchor=" + this.f268294g + ", isChecked=" + this.f268295h + ')';
    }
}
