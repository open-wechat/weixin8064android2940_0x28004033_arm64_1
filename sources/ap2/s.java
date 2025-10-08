package ap2;

/* loaded from: classes5.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8559a;

    /* renamed from: b, reason: collision with root package name */
    public int f8560b;

    /* renamed from: c, reason: collision with root package name */
    public String f8561c;

    public s(boolean z16, int i16, String str, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? true : z16;
        i16 = (i17 & 2) != 0 ? 3 : i16;
        str = (i17 & 4) != 0 ? null : str;
        this.f8559a = z16;
        this.f8560b = i16;
        this.f8561c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f8559a == sVar.f8559a && this.f8560b == sVar.f8560b && kotlin.jvm.internal.o.b(this.f8561c, sVar.f8561c);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f8559a) * 31) + Integer.hashCode(this.f8560b)) * 31;
        String str = this.f8561c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "VoteSettingItem(isSingleChoice=" + this.f8559a + ", time=" + this.f8560b + ", question=" + this.f8561c + ')';
    }
}
