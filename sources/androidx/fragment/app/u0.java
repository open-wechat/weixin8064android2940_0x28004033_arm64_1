package androidx.fragment.app;

/* loaded from: classes12.dex */
public abstract class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final t0.n f7159a = new t0.n();

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        t0.n nVar = f7159a;
        t0.n nVar2 = (t0.n) nVar.getOrDefault(classLoader, null);
        if (nVar2 == null) {
            nVar2 = new t0.n();
            nVar.put(classLoader, nVar2);
        }
        Class cls = (Class) nVar2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        nVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e16) {
            throw new e0("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e16);
        } catch (ClassNotFoundException e17) {
            throw new e0("Unable to instantiate fragment " + str + ": make sure class name exists", e17);
        }
    }

    public abstract Fragment a(ClassLoader classLoader, String str);
}
