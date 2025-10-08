package wi;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f392164a = new d();

    public final Method a(Class javaClass, String name, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Object next;
        Method methodB;
        o.g(javaClass, "javaClass");
        o.g(name, "name");
        Iterator it = li5.f.a(i0.a(javaClass)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((ki5.g) next).getName(), name)) {
                break;
            }
        }
        ki5.g gVar = (ki5.g) next;
        if (gVar != null && (methodB = mi5.c.b(gVar)) != null) {
            return methodB;
        }
        if (clsArr == null) {
            Method method = javaClass.getMethod(name, new Class[0]);
            o.f(method, "getMethod(...)");
            return method;
        }
        Method method2 = javaClass.getMethod(name, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        o.f(method2, "getMethod(...)");
        return method2;
    }
}
