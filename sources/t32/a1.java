package t32;

/* loaded from: classes5.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f360382a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f360383b = true;

    public a1(int i16) {
        this.f360382a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && this.f360382a == ((a1) obj).f360382a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f360382a);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f360382a);
        sb6.append('@');
        sb6.append(this.f360383b);
        return sb6.toString();
    }
}
