package g5;

import java.util.Locale;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f236076a;

    /* renamed from: b, reason: collision with root package name */
    public final String f236077b;

    /* renamed from: c, reason: collision with root package name */
    public final int f236078c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f236079d;

    /* renamed from: e, reason: collision with root package name */
    public final int f236080e;

    /* renamed from: f, reason: collision with root package name */
    public final String f236081f;

    /* renamed from: g, reason: collision with root package name */
    public final int f236082g;

    public c(String str, String str2, boolean z16, int i16, String str3, int i17) {
        this.f236076a = str;
        this.f236077b = str2;
        this.f236079d = z16;
        this.f236080e = i16;
        int i18 = 5;
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                i18 = 3;
            } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                i18 = 2;
            } else if (!upperCase.contains("BLOB")) {
                i18 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
            }
        }
        this.f236078c = i18;
        this.f236081f = str3;
        this.f236082g = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f236080e != cVar.f236080e || !this.f236076a.equals(cVar.f236076a) || this.f236079d != cVar.f236079d) {
            return false;
        }
        String str = this.f236081f;
        int i16 = this.f236082g;
        int i17 = cVar.f236082g;
        String str2 = cVar.f236081f;
        if (i16 == 1 && i17 == 2 && str != null && !str.equals(str2)) {
            return false;
        }
        if (i16 != 2 || i17 != 1 || str2 == null || str2.equals(str)) {
            return (i16 == 0 || i16 != i17 || (str == null ? str2 == null : str.equals(str2))) && this.f236078c == cVar.f236078c;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f236076a.hashCode() * 31) + this.f236078c) * 31) + (this.f236079d ? 1231 : 1237)) * 31) + this.f236080e;
    }

    public String toString() {
        return "Column{name='" + this.f236076a + "', type='" + this.f236077b + "', affinity='" + this.f236078c + "', notNull=" + this.f236079d + ", primaryKeyPosition=" + this.f236080e + ", defaultValue='" + this.f236081f + "'}";
    }
}
