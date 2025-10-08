package ix4;

import java.util.Map;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public Map f274996a;

    public e(Map data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f274996a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.o.b(this.f274996a, ((e) obj).f274996a);
    }

    public int hashCode() {
        return this.f274996a.hashCode();
    }

    public String toString() {
        return "MethodCostInfo(data=" + this.f274996a + ')';
    }
}
