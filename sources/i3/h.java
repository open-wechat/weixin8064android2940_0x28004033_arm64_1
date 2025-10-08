package i3;

/* loaded from: classes12.dex */
public final class h implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final float f266497d;

    public static final boolean a(float f16, float f17) {
        return kotlin.jvm.internal.o.b(Float.valueOf(f16), Float.valueOf(f17));
    }

    public static String b(float f16) {
        if (Float.isNaN(f16)) {
            return "Dp.Unspecified";
        }
        return f16 + ".dp";
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return Float.compare(this.f266497d, ((h) obj).f266497d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return kotlin.jvm.internal.o.b(Float.valueOf(this.f266497d), Float.valueOf(((h) obj).f266497d));
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.f266497d);
    }

    public String toString() {
        return b(this.f266497d);
    }
}
