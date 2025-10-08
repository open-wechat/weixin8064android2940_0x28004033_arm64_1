package m23;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f302064c = new a(new HashMap(), new HashMap());

    /* renamed from: a, reason: collision with root package name */
    public final Map f302065a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f302066b;

    public a(Map plugins, Map publicServices) {
        o.g(plugins, "plugins");
        o.g(publicServices, "publicServices");
        this.f302065a = plugins;
        this.f302066b = publicServices;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f302065a, aVar.f302065a) && o.b(this.f302066b, aVar.f302066b);
    }

    public int hashCode() {
        return (this.f302065a.hashCode() * 31) + this.f302066b.hashCode();
    }

    public String toString() {
        return "MBBizConfigInfo(plugins=" + this.f302065a + ", publicServices=" + this.f302066b + ')';
    }
}
