package c6;

/* loaded from: classes11.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f19725a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19726b;

    public i(String str, int i16) {
        this.f19725a = str;
        this.f19726b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f19726b != iVar.f19726b) {
            return false;
        }
        return this.f19725a.equals(iVar.f19725a);
    }

    public int hashCode() {
        return (this.f19725a.hashCode() * 31) + this.f19726b;
    }
}
