package r7;

/* loaded from: classes14.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f342901a;

    /* renamed from: b, reason: collision with root package name */
    public final l f342902b;

    public h(String str, l lVar) {
        this.f342901a = str;
        this.f342902b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f342901a.equals(hVar.f342901a) && this.f342902b.equals(hVar.f342902b);
    }

    public int hashCode() {
        return ((this.f342901a.hashCode() + 31) * 31) + this.f342902b.hashCode();
    }
}
