package b2;

import kotlin.jvm.internal.i0;

/* loaded from: classes12.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f11151a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11152b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11153c;

    public d(String str, long j16, int i16, kotlin.jvm.internal.i iVar) {
        this.f11151a = str;
        this.f11152b = j16;
        this.f11153c = i16;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i16 < -1 || i16 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float[] a(float[] fArr);

    public abstract float b(int i16);

    public abstract float c(int i16);

    public boolean d() {
        return false;
    }

    public abstract float[] e(float[] fArr);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.o.b(i0.a(getClass()), i0.a(obj.getClass()))) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f11153c == dVar.f11153c && kotlin.jvm.internal.o.b(this.f11151a, dVar.f11151a)) {
            return c.a(this.f11152b, dVar.f11152b);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f11151a.hashCode() * 31;
        int i16 = c.f11150e;
        return ((iHashCode + Long.hashCode(this.f11152b)) * 31) + this.f11153c;
    }

    public String toString() {
        return this.f11151a + " (id=" + this.f11153c + ", model=" + ((Object) c.b(this.f11152b)) + ')';
    }
}
