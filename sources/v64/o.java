package v64;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f379494a;

    /* renamed from: b, reason: collision with root package name */
    public final int f379495b;

    /* renamed from: c, reason: collision with root package name */
    public final int f379496c;

    public o(int i16, int i17, int i18) {
        this.f379494a = i16;
        this.f379495b = i17;
        this.f379496c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f379494a == oVar.f379494a && this.f379495b == oVar.f379495b && this.f379496c == oVar.f379496c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f379494a) * 31) + Integer.hashCode(this.f379495b)) * 31) + Integer.hashCode(this.f379496c);
    }

    public String toString() {
        return "MultiMediaInfo(width=" + this.f379494a + ", height=" + this.f379495b + ", rotate=" + this.f379496c + ')';
    }
}
