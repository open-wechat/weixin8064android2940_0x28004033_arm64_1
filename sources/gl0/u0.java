package gl0;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public List f254230a;

    /* renamed from: b, reason: collision with root package name */
    public Throwable f254231b;

    /* renamed from: c, reason: collision with root package name */
    public Map f254232c;

    public u0(List keys, Throwable th6, Map extra, int i16, kotlin.jvm.internal.i iVar) {
        keys = (i16 & 1) != 0 ? ph5.p0.f327427d : keys;
        th6 = (i16 & 2) != 0 ? null : th6;
        extra = (i16 & 4) != 0 ? new LinkedHashMap() : extra;
        kotlin.jvm.internal.o.g(keys, "keys");
        kotlin.jvm.internal.o.g(extra, "extra");
        this.f254230a = keys;
        this.f254231b = th6;
        this.f254232c = extra;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return kotlin.jvm.internal.o.b(this.f254230a, u0Var.f254230a) && kotlin.jvm.internal.o.b(this.f254231b, u0Var.f254231b) && kotlin.jvm.internal.o.b(this.f254232c, u0Var.f254232c);
    }

    public int hashCode() {
        int iHashCode = this.f254230a.hashCode() * 31;
        Throwable th6 = this.f254231b;
        return ((iHashCode + (th6 == null ? 0 : th6.hashCode())) * 31) + this.f254232c.hashCode();
    }

    public String toString() {
        return "Args(keys=" + this.f254230a + ", stack=" + this.f254231b + ", extra=" + this.f254232c + ')';
    }
}
