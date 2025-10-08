package ni5;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f311743a;

    /* renamed from: b, reason: collision with root package name */
    public final int f311744b;

    public p4(ClassLoader classLoader) {
        kotlin.jvm.internal.o.g(classLoader, "classLoader");
        this.f311743a = new WeakReference(classLoader);
        this.f311744b = System.identityHashCode(classLoader);
    }

    public boolean equals(Object obj) {
        return (obj instanceof p4) && this.f311743a.get() == ((p4) obj).f311743a.get();
    }

    public int hashCode() {
        return this.f311744b;
    }

    public String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f311743a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
