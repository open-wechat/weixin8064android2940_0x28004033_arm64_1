package ni5;

import java.lang.reflect.Constructor;

/* loaded from: classes11.dex */
public final class p extends t {

    /* renamed from: a, reason: collision with root package name */
    public final Constructor f311736a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Constructor constructor) {
        super(null);
        kotlin.jvm.internal.o.g(constructor, "constructor");
        this.f311736a = constructor;
    }

    @Override // ni5.t
    public String a() {
        Class<?>[] parameterTypes = this.f311736a.getParameterTypes();
        kotlin.jvm.internal.o.f(parameterTypes, "getParameterTypes(...)");
        return ph5.z.Y(parameterTypes, "", "<init>(", ")V", 0, null, o.f311729d, 24, null);
    }
}
