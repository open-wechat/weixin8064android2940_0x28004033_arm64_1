package a3;

import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int[] f861a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f862b;

    /* renamed from: c, reason: collision with root package name */
    public int f863c;

    public c(int i16, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        if (i16 == 0) {
            this.f861a = a.f853a;
            this.f862b = a.f854b;
        } else {
            this.f861a = new int[i16];
            this.f862b = new Object[i16 << 1];
        }
        this.f863c = 0;
    }

    public final int a(Object key, int i16) {
        o.g(key, "key");
        int i17 = this.f863c;
        if (i17 == 0) {
            return -1;
        }
        int iA = a.a(this.f861a, i17, i16);
        if (iA < 0 || o.b(key, this.f862b[iA << 1])) {
            return iA;
        }
        int i18 = iA + 1;
        while (i18 < i17 && this.f861a[i18] == i16) {
            if (o.b(key, this.f862b[i18 << 1])) {
                return i18;
            }
            i18++;
        }
        for (int i19 = iA - 1; i19 >= 0 && this.f861a[i19] == i16; i19--) {
            if (o.b(key, this.f862b[i19 << 1])) {
                return i19;
            }
        }
        return ~i18;
    }

    public final int b() {
        int i16 = this.f863c;
        if (i16 == 0) {
            return -1;
        }
        int iA = a.a(this.f861a, i16, 0);
        if (iA < 0 || this.f862b[iA << 1] == null) {
            return iA;
        }
        int i17 = iA + 1;
        while (i17 < i16 && this.f861a[i17] == 0) {
            if (this.f862b[i17 << 1] == null) {
                return i17;
            }
            i17++;
        }
        for (int i18 = iA - 1; i18 >= 0 && this.f861a[i18] == 0; i18--) {
            if (this.f862b[i18 << 1] == null) {
                return i18;
            }
        }
        return ~i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (!(obj instanceof c)) {
                if (!(obj instanceof Map) || this.f863c != ((Map) obj).size()) {
                    return false;
                }
                int i16 = this.f863c;
                for (int i17 = 0; i17 < i16; i17++) {
                    Object[] objArr = this.f862b;
                    int i18 = i17 << 1;
                    Object obj2 = objArr[i18];
                    Object obj3 = objArr[i18 + 1];
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj3 == null) {
                        if (obj4 != null || !((Map) obj).containsKey(obj2)) {
                            return false;
                        }
                    } else if (!o.b(obj3, obj4)) {
                        return false;
                    }
                }
                return true;
            }
            c cVar = (c) obj;
            int i19 = this.f863c;
            if (i19 != cVar.f863c) {
                return false;
            }
            for (int i26 = 0; i26 < i19; i26++) {
                Object[] objArr2 = this.f862b;
                int i27 = i26 << 1;
                Object obj5 = objArr2[i27];
                Object obj6 = objArr2[i27 + 1];
                int iB = obj5 == null ? cVar.b() : cVar.a(obj5, obj5.hashCode());
                Object obj7 = iB >= 0 ? cVar.f862b[(iB << 1) + 1] : null;
                if (obj6 == null) {
                    if (obj7 == null) {
                        if (!((obj5 == null ? cVar.b() : cVar.a(obj5, obj5.hashCode())) >= 0)) {
                        }
                    }
                    return false;
                }
                if (!o.b(obj6, obj7)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public int hashCode() {
        int[] iArr = this.f861a;
        Object[] objArr = this.f862b;
        int i16 = this.f863c;
        int i17 = 1;
        int i18 = 0;
        int iHashCode = 0;
        while (i18 < i16) {
            Object obj = objArr[i17];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i18];
            i18++;
            i17 += 2;
        }
        return iHashCode;
    }

    public String toString() {
        int i16 = this.f863c;
        if (i16 <= 0) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder(i16 * 28);
        sb6.append('{');
        int i17 = this.f863c;
        for (int i18 = 0; i18 < i17; i18++) {
            if (i18 > 0) {
                sb6.append(", ");
            }
            int i19 = i18 << 1;
            Object obj = this.f862b[i19];
            if (obj != this) {
                sb6.append(obj);
            } else {
                sb6.append("(this Map)");
            }
            sb6.append('=');
            Object obj2 = this.f862b[i19 + 1];
            if (obj2 != this) {
                sb6.append(obj2);
            } else {
                sb6.append("(this Map)");
            }
        }
        sb6.append('}');
        String string = sb6.toString();
        o.f(string, "buffer.toString()");
        return string;
    }
}
