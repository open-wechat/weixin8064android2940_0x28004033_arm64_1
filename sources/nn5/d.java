package nn5;

/* loaded from: classes11.dex */
public class d implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f312915d;

    /* renamed from: e, reason: collision with root package name */
    public final String f312916e;

    public d(String str, String str2) {
        this.f312915d = str;
        this.f312916e = str2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d dVar = (d) obj;
        int iCompareTo = this.f312915d.compareTo(dVar.f312915d);
        return iCompareTo != 0 ? iCompareTo : this.f312916e.compareTo(dVar.f312916e);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f312915d.equals(this.f312915d) && dVar.f312916e.equals(this.f312916e);
    }

    public int hashCode() {
        return this.f312915d.hashCode() + this.f312916e.hashCode();
    }
}
