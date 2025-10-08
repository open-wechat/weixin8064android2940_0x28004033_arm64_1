package u2;

import androidx.compose.ui.platform.k3;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class k implements o0, Iterable, ei5.a {

    /* renamed from: d */
    public final Map f369068d = new LinkedHashMap();

    /* renamed from: e */
    public boolean f369069e;

    /* renamed from: f */
    public boolean f369070f;

    public final boolean d(n0 key) {
        kotlin.jvm.internal.o.g(key, "key");
        return this.f369068d.containsKey(key);
    }

    public final Object e(n0 key) {
        kotlin.jvm.internal.o.g(key, "key");
        Object obj = ((LinkedHashMap) this.f369068d).get(key);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + key + " - consider getOrElse or getOrNull");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f369068d, kVar.f369068d) && this.f369069e == kVar.f369069e && this.f369070f == kVar.f369070f;
    }

    public void g(n0 key, Object obj) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f369068d.put(key, obj);
    }

    public int hashCode() {
        return (((this.f369068d.hashCode() * 31) + Boolean.hashCode(this.f369069e)) * 31) + Boolean.hashCode(this.f369070f);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return ((LinkedHashMap) this.f369068d).entrySet().iterator();
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder();
        if (this.f369069e) {
            sb6.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f369070f) {
            sb6.append(str);
            sb6.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : ((LinkedHashMap) this.f369068d).entrySet()) {
            n0 n0Var = (n0) entry.getKey();
            Object value = entry.getValue();
            sb6.append(str);
            sb6.append(n0Var.f369085a);
            sb6.append(" : ");
            sb6.append(value);
            str = ", ";
        }
        return k3.a(this, null) + "{ " + ((Object) sb6) + " }";
    }
}
