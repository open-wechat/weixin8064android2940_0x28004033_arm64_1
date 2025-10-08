package cu0;

/* loaded from: classes7.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f206099a;

    /* renamed from: b, reason: collision with root package name */
    public final String f206100b;

    public x(String str, String str2) {
        this.f206099a = str;
        this.f206100b = str2;
    }

    public boolean equals(Object obj) {
        if (obj.getClass() != x.class) {
            return false;
        }
        x xVar = (x) obj;
        String str = xVar.f206099a;
        String str2 = this.f206099a;
        if (!(str2 == null && str == null) && (str2 == null || !str2.equals(str))) {
            return false;
        }
        String str3 = xVar.f206100b;
        String str4 = this.f206100b;
        return (str4 == null && str3 == null) || (str4 != null && str4.equals(str3));
    }

    public int hashCode() {
        return this.f206099a.hashCode() + this.f206100b.hashCode();
    }
}
