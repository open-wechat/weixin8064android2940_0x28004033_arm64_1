package tk5;

/* loaded from: classes11.dex */
public abstract class i {
    public static final boolean a(Throwable th6) {
        kotlin.jvm.internal.o.g(th6, "<this>");
        Class<?> superclass = th6.getClass();
        while (!kotlin.jvm.internal.o.b(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }
}
