package androidx.recyclerview.widget;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f7643a;

    /* renamed from: b, reason: collision with root package name */
    public int f7644b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7645c;

    /* renamed from: d, reason: collision with root package name */
    public int f7646d;

    public b(int i16, int i17, int i18, Object obj) {
        this.f7643a = i16;
        this.f7644b = i17;
        this.f7646d = i18;
        this.f7645c = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        int i16 = this.f7643a;
        if (i16 != bVar.f7643a) {
            return false;
        }
        if (i16 == 8 && Math.abs(this.f7646d - this.f7644b) == 1 && this.f7646d == bVar.f7644b && this.f7644b == bVar.f7646d) {
            return true;
        }
        if (this.f7646d != bVar.f7646d || this.f7644b != bVar.f7644b) {
            return false;
        }
        Object obj2 = this.f7645c;
        if (obj2 != null) {
            if (!obj2.equals(bVar.f7645c)) {
                return false;
            }
        } else if (bVar.f7645c != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.f7643a * 31) + this.f7644b) * 31) + this.f7646d;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Integer.toHexString(System.identityHashCode(this)));
        sb6.append("[");
        int i16 = this.f7643a;
        sb6.append(i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb6.append(",s:");
        sb6.append(this.f7644b);
        sb6.append("c:");
        sb6.append(this.f7646d);
        sb6.append(",p:");
        sb6.append(this.f7645c);
        sb6.append("]");
        return sb6.toString();
    }
}
