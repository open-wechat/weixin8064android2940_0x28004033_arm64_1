package g5;

import java.util.List;

/* loaded from: classes6.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f236092a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f236093b;

    /* renamed from: c, reason: collision with root package name */
    public final List f236094c;

    public f(String str, boolean z16, List list) {
        this.f236092a = str;
        this.f236093b = z16;
        this.f236094c = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f236093b != fVar.f236093b || !this.f236094c.equals(fVar.f236094c)) {
            return false;
        }
        String str = this.f236092a;
        boolean zStartsWith = str.startsWith("index_");
        String str2 = fVar.f236092a;
        return zStartsWith ? str2.startsWith("index_") : str.equals(str2);
    }

    public int hashCode() {
        String str = this.f236092a;
        return ((((str.startsWith("index_") ? -1184239155 : str.hashCode()) * 31) + (this.f236093b ? 1 : 0)) * 31) + this.f236094c.hashCode();
    }

    public String toString() {
        return "Index{name='" + this.f236092a + "', unique=" + this.f236093b + ", columns=" + this.f236094c + '}';
    }
}
