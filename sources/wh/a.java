package wh;

import java.util.Objects;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f391942a;

    /* renamed from: b, reason: collision with root package name */
    public final String f391943b;

    public a(int i16, String str) {
        this.f391942a = i16;
        this.f391943b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f391942a == aVar.f391942a && Objects.equals(this.f391943b, aVar.f391943b);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f391942a), this.f391943b);
    }

    public String toString() {
        return this.f391942a + " : " + this.f391943b;
    }
}
