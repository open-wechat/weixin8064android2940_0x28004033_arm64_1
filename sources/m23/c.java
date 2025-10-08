package m23;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f302069a;

    public c(String instanceName) {
        o.g(instanceName, "instanceName");
        this.f302069a = instanceName;
    }

    public final String a() {
        return this.f302069a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && o.b(this.f302069a, ((c) obj).f302069a);
    }

    public int hashCode() {
        return this.f302069a.hashCode();
    }

    public String toString() {
        return "MBJsApiMetaInfo(instanceName=" + this.f302069a + ')';
    }
}
