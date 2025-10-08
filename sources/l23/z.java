package l23;

import java.util.Objects;

/* loaded from: classes8.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f295377a;

    /* renamed from: b, reason: collision with root package name */
    public final String f295378b;

    public z(int i16, String str) {
        this.f295377a = i16;
        this.f295378b = str;
    }

    public final String a() {
        return this.f295378b;
    }

    public final int b() {
        return this.f295377a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kotlin.jvm.internal.o.b(z.class, obj.getClass()) && this.f295377a == ((z) obj).f295377a;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f295377a));
    }

    public String toString() {
        return "MBErrorInfo{errno=" + this.f295377a + ", errMsg='" + this.f295378b + "'}";
    }
}
