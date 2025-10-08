package ri0;

/* loaded from: classes13.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public int f346105a;

    /* renamed from: b, reason: collision with root package name */
    public int f346106b;

    /* renamed from: c, reason: collision with root package name */
    public int f346107c;

    /* renamed from: d, reason: collision with root package name */
    public int f346108d;

    /* renamed from: e, reason: collision with root package name */
    public int f346109e;

    /* renamed from: f, reason: collision with root package name */
    public int f346110f;

    public a1(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f346105a = i16;
        this.f346106b = i17;
        this.f346107c = i18;
        this.f346108d = i19;
        this.f346109e = i26;
        this.f346110f = i27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f346105a == a1Var.f346105a && this.f346106b == a1Var.f346106b && this.f346107c == a1Var.f346107c && this.f346108d == a1Var.f346108d && this.f346109e == a1Var.f346109e && this.f346110f == a1Var.f346110f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f346105a) * 31) + Integer.hashCode(this.f346106b)) * 31) + Integer.hashCode(this.f346107c)) * 31) + Integer.hashCode(this.f346108d)) * 31) + Integer.hashCode(this.f346109e)) * 31) + Integer.hashCode(this.f346110f);
    }

    public String toString() {
        return "ViewPortMeta(posX=" + this.f346105a + ", posY=" + this.f346106b + ", drawWidth=" + this.f346107c + ", drawHeight=" + this.f346108d + ", textureWidth=" + this.f346109e + ", textureHeight=" + this.f346110f + ')';
    }
}
