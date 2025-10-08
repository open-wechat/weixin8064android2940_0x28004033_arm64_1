package xl5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final Class f424767a;

    /* renamed from: b, reason: collision with root package name */
    public final String f424768b;

    /* renamed from: c, reason: collision with root package name */
    public final Class[] f424769c;

    public j(Class cls, String str, Class... clsArr) {
        this.f424767a = cls;
        this.f424768b = str;
        this.f424769c = clsArr;
    }

    public final Method a(Class cls) throws NoSuchMethodException, SecurityException {
        Method method;
        Class cls2;
        String str = this.f424768b;
        if (str == null) {
            return null;
        }
        try {
            method = cls.getMethod(str, this.f424769c);
        } catch (NoSuchMethodException unused) {
        }
        if ((method.getModifiers() & 1) == 0) {
            method = null;
        }
        if (method == null || (cls2 = this.f424767a) == null || cls2.isAssignableFrom(method.getReturnType())) {
            return method;
        }
        return null;
    }

    public Object b(Object obj, Object... objArr) throws NoSuchMethodException, SecurityException {
        Method methodA = a(obj.getClass());
        if (methodA == null) {
            throw new AssertionError("Method " + this.f424768b + " not supported for object " + obj);
        }
        try {
            return methodA.invoke(obj, objArr);
        } catch (IllegalAccessException e16) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodA);
            assertionError.initCause(e16);
            throw assertionError;
        }
    }

    public Object c(Object obj, Object... objArr) throws NoSuchMethodException, SecurityException {
        try {
            Method methodA = a(obj.getClass());
            if (methodA == null) {
                return null;
            }
            try {
                return methodA.invoke(obj, objArr);
            } catch (IllegalAccessException unused) {
                return null;
            }
        } catch (InvocationTargetException e16) {
            Throwable targetException = e16.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }
}
