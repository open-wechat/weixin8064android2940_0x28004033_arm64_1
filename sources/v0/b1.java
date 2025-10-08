package v0;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public int f377384a = 300;

    /* renamed from: b, reason: collision with root package name */
    public final Map f377385b = new LinkedHashMap();

    public final a1 a(Object obj, int i16) {
        a1 a1Var = new a1(obj, null, 2, null);
        this.f377385b.put(Integer.valueOf(i16), a1Var);
        return a1Var;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b1) {
            b1 b1Var = (b1) obj;
            b1Var.getClass();
            if (this.f377384a == b1Var.f377384a && kotlin.jvm.internal.o.b(this.f377385b, b1Var.f377385b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f377384a * 31) + 0) * 31) + this.f377385b.hashCode();
    }
}
