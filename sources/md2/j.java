package md2;

/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f304068a;

    /* renamed from: b, reason: collision with root package name */
    public final int f304069b;

    /* renamed from: c, reason: collision with root package name */
    public final int f304070c;

    public j(int i16, int i17, int i18) {
        this.f304068a = i16;
        this.f304069b = i17;
        this.f304070c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f304068a == jVar.f304068a && this.f304069b == jVar.f304069b && this.f304070c == jVar.f304070c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f304068a) * 31) + Integer.hashCode(this.f304069b)) * 31) + Integer.hashCode(this.f304070c);
    }

    public String toString() {
        return "LpHeight(source=" + this.f304068a + ", sourceH=" + this.f304069b + ", destH=" + this.f304070c + ')';
    }
}
