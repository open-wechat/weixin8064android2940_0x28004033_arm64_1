package f51;

import java.util.Objects;

/* loaded from: classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f225937a;

    /* renamed from: b, reason: collision with root package name */
    public final String f225938b;

    public d(int i16) {
        this(i16, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d.class == obj.getClass() && this.f225937a == ((d) obj).f225937a;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f225937a));
    }

    public String toString() {
        return "ErrorInfo{errno=" + this.f225937a + ", errMsg='" + this.f225938b + "'}";
    }

    public d(int i16, String str) {
        this.f225937a = i16;
        this.f225938b = str;
    }
}
