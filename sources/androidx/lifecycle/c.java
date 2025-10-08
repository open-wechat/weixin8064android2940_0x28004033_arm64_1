package androidx.lifecycle;

import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f7287a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f7288b;

    public c(int i16, Method method) throws SecurityException {
        this.f7287a = i16;
        this.f7288b = method;
        method.setAccessible(true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7287a == cVar.f7287a && this.f7288b.getName().equals(cVar.f7288b.getName());
    }

    public int hashCode() {
        return (this.f7287a * 31) + this.f7288b.getName().hashCode();
    }
}
