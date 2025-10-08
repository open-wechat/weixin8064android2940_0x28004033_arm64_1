package t54;

/* loaded from: classes7.dex */
public final class k implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f361645d;

    /* renamed from: e, reason: collision with root package name */
    public final String f361646e;

    public k(String iconId, String str) {
        kotlin.jvm.internal.o.g(iconId, "iconId");
        this.f361645d = iconId;
        this.f361646e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f361645d, kVar.f361645d) && kotlin.jvm.internal.o.b(this.f361646e, kVar.f361646e);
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
        int iHashCode = this.f361645d.hashCode() * 31;
        String str = this.f361646e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RecentStatusInfo(iconId=" + this.f361645d + ", statusDesc=" + this.f361646e + ')';
    }
}
