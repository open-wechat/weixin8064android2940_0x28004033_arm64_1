package am0;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public int f4312a;

    /* renamed from: b, reason: collision with root package name */
    public int f4313b;

    public j(int i16, int i17) {
        this.f4312a = i16;
        this.f4313b = i17;
    }

    public final float a() {
        return (this.f4313b * 1.0f) / this.f4312a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f4312a == jVar.f4312a && this.f4313b == jVar.f4313b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f4312a) * 31) + Integer.hashCode(this.f4313b);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f4312a);
        sb6.append('x');
        sb6.append(this.f4313b);
        return sb6.toString();
    }
}
