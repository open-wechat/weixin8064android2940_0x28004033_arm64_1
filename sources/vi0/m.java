package vi0;

import java.util.List;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f382059a;

    /* renamed from: b, reason: collision with root package name */
    public final List f382060b;

    public m(String id6, List items) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(items, "items");
        this.f382059a = id6;
        this.f382060b = items;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f382059a, mVar.f382059a) && kotlin.jvm.internal.o.b(this.f382060b, mVar.f382060b);
    }

    public int hashCode() {
        return (this.f382059a.hashCode() * 31) + this.f382060b.hashCode();
    }

    public String toString() {
        return "ExclusiveGroup(id=" + this.f382059a + ", items=" + this.f382060b + ')';
    }
}
