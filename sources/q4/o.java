package q4;

/* loaded from: classes12.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f332920a;

    /* renamed from: b, reason: collision with root package name */
    public final int f332921b;

    public o(int i16, int i17) {
        this.f332920a = i16;
        this.f332921b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f332921b == oVar.f332921b && this.f332920a == oVar.f332920a;
    }

    public int hashCode() {
        return (this.f332920a * 31) + this.f332921b;
    }

    public String toString() {
        return "[" + this.f332920a + ", " + this.f332921b + "]";
    }
}
