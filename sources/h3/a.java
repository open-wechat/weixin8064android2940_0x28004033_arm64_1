package h3;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f258606a;

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return o.b(Float.valueOf(this.f258606a), Float.valueOf(((a) obj).f258606a));
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.f258606a);
    }

    public String toString() {
        return "BaselineShift(multiplier=" + this.f258606a + ')';
    }
}
