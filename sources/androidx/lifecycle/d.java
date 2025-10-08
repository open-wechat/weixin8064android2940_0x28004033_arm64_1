package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public static final d f7291c = new d();

    /* renamed from: a, reason: collision with root package name */
    public final Map f7292a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f7293b = new HashMap();

    public final b a(Class cls, Method[] methodArr) throws SecurityException {
        int i16;
        b bVarB;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (bVarB = b(superclass)) != null) {
            map.putAll(bVarB.f7278b);
        }
        for (Class cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : b(cls2).f7278b.entrySet()) {
                c(map, (c) entry.getKey(), (m) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e16) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e16);
            }
        }
        boolean z16 = false;
        for (Method method : methodArr) {
            l0 l0Var = (l0) method.getAnnotation(l0.class);
            if (l0Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i16 = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(y.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i16 = 1;
                }
                m mVarValue = l0Var.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(m.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (mVarValue != m.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i16 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                c(map, new c(i16, method), mVarValue, cls);
                z16 = true;
            }
        }
        b bVar = new b(map);
        ((HashMap) this.f7292a).put(cls, bVar);
        ((HashMap) this.f7293b).put(cls, Boolean.valueOf(z16));
        return bVar;
    }

    public b b(Class cls) {
        b bVar = (b) ((HashMap) this.f7292a).get(cls);
        return bVar != null ? bVar : a(cls, null);
    }

    public final void c(Map map, c cVar, m mVar, Class cls) {
        m mVar2 = (m) map.get(cVar);
        if (mVar2 == null || mVar == mVar2) {
            if (mVar2 == null) {
                map.put(cVar, mVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + cVar.f7288b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + mVar2 + ", new value " + mVar);
    }
}
