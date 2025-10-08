package x42;

/* loaded from: classes5.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f419980a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f419981b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f419982c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f419983d = -1;

    public Object clone() {
        b bVar = new b();
        bVar.f419980a = this.f419980a;
        bVar.f419981b = this.f419981b;
        bVar.f419982c = this.f419982c;
        bVar.f419983d = this.f419983d;
        return bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f419980a == bVar.f419980a && this.f419981b == bVar.f419981b && this.f419982c == bVar.f419982c && this.f419983d == bVar.f419983d;
    }

    public int hashCode() {
        return (((((this.f419980a * 31) + this.f419981b) * 31) + this.f419982c) * 31) + this.f419983d;
    }

    public String toString() {
        return "Line{itemCount=" + this.f419980a + ", totalWidth=" + this.f419981b + ", maxHeight=" + this.f419982c + ", maxHeightIndex=" + this.f419983d + '}';
    }
}
