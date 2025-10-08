package he5;

/* loaded from: classes15.dex */
public final class a extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final byte f260944e;

    /* renamed from: f, reason: collision with root package name */
    public final b0 f260945f;

    public a(int i16, byte b16, b0 b0Var) {
        super(i16);
        this.f260944e = b16;
        this.f260945f = b0Var;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        a aVar = (a) obj;
        int iD = je5.c.d(this.f260945f.f260949e, aVar.f260945f.f260949e);
        if (iD != 0) {
            return iD;
        }
        byte b16 = this.f260944e;
        byte b17 = aVar.f260944e;
        return b16 == b17 ? 0 : (b16 & 255) < (b17 & 255) ? -1 : 1;
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int iD = je5.c.d(this.f260945f.f260949e, aVar.f260945f.f260949e);
        if (iD == 0) {
            byte b16 = this.f260944e;
            byte b17 = aVar.f260944e;
            iD = b16 == b17 ? 0 : (b16 & 255) < (b17 & 255) ? -1 : 1;
        }
        return iD == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Byte.valueOf(this.f260944e), this.f260945f);
    }
}
