package n43;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f308685a;

    /* renamed from: b, reason: collision with root package name */
    public final int f308686b;

    public j(int i16, int i17, int i18, int i19) {
        this.f308685a = i17;
        this.f308686b = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        jVar.getClass();
        return this.f308685a == jVar.f308685a && this.f308686b == jVar.f308686b;
    }

    public int hashCode() {
        return (((((Integer.hashCode(0) * 31) + Integer.hashCode(this.f308685a)) * 31) + Integer.hashCode(0)) * 31) + Integer.hashCode(this.f308686b);
    }

    public String toString() {
        return "HitExpand(left=0, top=" + this.f308685a + ", right=0, bottom=" + this.f308686b + ')';
    }
}
