package gg5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes6.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f246957a;

    /* renamed from: b, reason: collision with root package name */
    public Class f246958b;

    /* renamed from: c, reason: collision with root package name */
    public String f246959c;

    /* renamed from: d, reason: collision with root package name */
    public Class[] f246960d;

    /* renamed from: e, reason: collision with root package name */
    public Method f246961e;

    public j0(Object obj, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        a(obj, null, str, clsArr);
    }

    public boolean a(Object obj, Class cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        this.f246957a = obj;
        if (cls == null) {
            cls = obj != null ? obj.getClass() : null;
        }
        this.f246958b = cls;
        this.f246959c = str;
        this.f246960d = clsArr;
        this.f246961e = null;
        if (cls == null) {
            return false;
        }
        try {
            this.f246961e = cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            for (Class superclass = this.f246958b; superclass != null; superclass = superclass.getSuperclass()) {
                try {
                    Method declaredMethod = superclass.getDeclaredMethod(this.f246959c, this.f246960d);
                    this.f246961e = declaredMethod;
                    declaredMethod.setAccessible(true);
                    w3.f("ReflectMethod", "init, find method " + this.f246959c + " in class " + this.f246958b);
                    break;
                } catch (NoSuchMethodException e16) {
                    w3.f("ReflectMethod", "init error:" + e16);
                }
            }
        }
        return this.f246961e != null;
    }

    public Object b(Object... objArr) {
        Method method = this.f246961e;
        if (method == null) {
            throw new UnsupportedOperationException(toString());
        }
        try {
            return method.invoke(this.f246957a, objArr);
        } catch (IllegalAccessException e16) {
            e = e16;
            throw new RejectedExecutionException(e);
        } catch (IllegalArgumentException e17) {
            throw e17;
        } catch (NullPointerException e18) {
            e = e18;
            throw new RejectedExecutionException(e);
        } catch (InvocationTargetException e19) {
            throw new RuntimeException(e19.getCause());
        }
    }

    public String toString() {
        Method method = this.f246961e;
        if (method != null) {
            return method.toString();
        }
        String str = "";
        if (this.f246958b != null) {
            str = "" + this.f246958b + ".";
        }
        if (this.f246959c == null) {
            return str;
        }
        return str + this.f246959c;
    }

    public j0(Class cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        a(null, cls, str, clsArr);
    }
}
