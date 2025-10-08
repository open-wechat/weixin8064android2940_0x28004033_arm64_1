package vi;

import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f381895a;

    /* renamed from: b, reason: collision with root package name */
    public final String f381896b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f381897c;

    /* renamed from: d, reason: collision with root package name */
    public Method f381898d;

    /* renamed from: e, reason: collision with root package name */
    public final Class[] f381899e;

    public b0(Class cls, String str, Class... clsArr) {
        if (cls == null || str == null || str.length() == 0) {
            throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
        }
        this.f381895a = cls;
        this.f381896b = str;
        this.f381899e = clsArr;
    }

    public synchronized Object a(Object obj, boolean z16, Object... objArr) {
        synchronized (this) {
            if (!this.f381897c) {
                for (Class superclass = this.f381895a; superclass != null; superclass = superclass.getSuperclass()) {
                    try {
                        Method declaredMethod = superclass.getDeclaredMethod(this.f381896b, this.f381899e);
                        declaredMethod.setAccessible(true);
                        this.f381898d = declaredMethod;
                        break;
                    } catch (Exception unused) {
                    }
                }
                this.f381897c = true;
            }
        }
        Method method = this.f381898d;
        if (method != null) {
            return method.invoke(obj, objArr);
        }
        if (z16) {
            j.f("ReflectFiled", "Field %s is no exists", this.f381896b);
            return null;
        }
        throw new NoSuchFieldException("Method " + this.f381896b + " is not exists.");
    }
}
