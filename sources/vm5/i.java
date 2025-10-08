package vm5;

/* loaded from: classes8.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f384693a = a(i.class.getClassLoader().getClass());

    public static boolean a(Class cls) {
        while (true) {
            if (cls == null) {
                return false;
            }
            if (cls.getName().equals("org.osgi.framework.BundleReference")) {
                return true;
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (a(cls2)) {
                    return true;
                }
            }
            cls = cls.getSuperclass();
        }
    }
}
