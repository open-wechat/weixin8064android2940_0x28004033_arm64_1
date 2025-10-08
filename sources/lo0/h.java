package lo0;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f298884a;

    public h(Object obj) {
        this.f298884a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && o.b(this.f298884a, ((h) obj).f298884a);
    }

    public int hashCode() {
        Object obj = this.f298884a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "MaterialInfoPack(material=" + this.f298884a + ')';
    }
}
