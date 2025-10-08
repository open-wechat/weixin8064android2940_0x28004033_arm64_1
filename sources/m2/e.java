package m2;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f302009e;

    /* renamed from: a, reason: collision with root package name */
    public final long f302010a;

    /* renamed from: b, reason: collision with root package name */
    public final float f302011b;

    /* renamed from: c, reason: collision with root package name */
    public final long f302012c;

    /* renamed from: d, reason: collision with root package name */
    public final long f302013d;

    static {
        long j16 = z1.e.f441007b;
        f302009e = new e(j16, 1.0f, 0L, j16, null);
    }

    public e(long j16, float f16, long j17, long j18, i iVar) {
        this.f302010a = j16;
        this.f302011b = f16;
        this.f302012c = j17;
        this.f302013d = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return z1.e.a(this.f302010a, eVar.f302010a) && o.b(Float.valueOf(this.f302011b), Float.valueOf(eVar.f302011b)) && this.f302012c == eVar.f302012c && z1.e.a(this.f302013d, eVar.f302013d);
    }

    public int hashCode() {
        int i16 = z1.e.f441010e;
        return (((((Long.hashCode(this.f302010a) * 31) + Float.hashCode(this.f302011b)) * 31) + Long.hashCode(this.f302012c)) * 31) + Long.hashCode(this.f302013d);
    }

    public String toString() {
        return "VelocityEstimate(pixelsPerSecond=" + ((Object) z1.e.h(this.f302010a)) + ", confidence=" + this.f302011b + ", durationMillis=" + this.f302012c + ", offset=" + ((Object) z1.e.h(this.f302013d)) + ')';
    }
}
