package ni5;

import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes11.dex */
public final class n extends t {

    /* renamed from: a, reason: collision with root package name */
    public final List f311717a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Class jClass) throws SecurityException {
        super(null);
        kotlin.jvm.internal.o.g(jClass, "jClass");
        Method[] declaredMethods = jClass.getDeclaredMethods();
        kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
        this.f311717a = ph5.z.l0(declaredMethods, new m());
    }

    @Override // ni5.t
    public String a() {
        return ph5.n0.e0(this.f311717a, "", "<init>(", ")V", 0, null, l.f311708d, 24, null);
    }
}
