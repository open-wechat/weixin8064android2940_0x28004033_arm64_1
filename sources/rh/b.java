package rh;

import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f345918a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f345919b;

    public b(boolean z16, ArrayList delayMillis) {
        o.g(delayMillis, "delayMillis");
        this.f345918a = z16;
        this.f345919b = delayMillis;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f345918a == bVar.f345918a && o.b(this.f345919b, bVar.f345919b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z16 = this.f345918a;
        ?? r06 = z16;
        if (z16) {
            r06 = 1;
        }
        int i16 = r06 * 31;
        ArrayList arrayList = this.f345919b;
        return i16 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "TrimMemoryConfig(enable=" + this.f345918a + ", delayMillis=" + this.f345919b + ")";
    }
}
