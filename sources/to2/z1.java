package to2;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f366427a;

    public z1(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f366427a = key;
        new LinkedList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z1) && kotlin.jvm.internal.o.b(this.f366427a, ((z1) obj).f366427a);
    }

    public int hashCode() {
        return this.f366427a.hashCode();
    }

    public String toString() {
        return "Cache(key=" + this.f366427a + ')';
    }
}
