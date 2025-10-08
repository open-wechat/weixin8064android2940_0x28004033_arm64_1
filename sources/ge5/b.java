package ge5;

import android.os.Message;
import java.lang.reflect.Method;
import rd5.o;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f237882a;

    /* renamed from: b, reason: collision with root package name */
    public Method f237883b;

    /* renamed from: c, reason: collision with root package name */
    public final Class[] f237884c;

    public b(Class cls, String str, Class... clsArr) {
        if (cls == null || str == null || str.length() == 0) {
            throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
        }
        this.f237884c = clsArr;
    }

    public synchronized Object a(Object obj, boolean z16, Object... objArr) {
        synchronized (this) {
            if (!this.f237882a) {
                for (Class<Message> superclass = Message.class; superclass != null; superclass = superclass.getSuperclass()) {
                    try {
                        Method declaredMethod = superclass.getDeclaredMethod("recycleUnchecked", this.f237884c);
                        declaredMethod.setAccessible(true);
                        this.f237883b = declaredMethod;
                        break;
                    } catch (Exception unused) {
                    }
                }
                this.f237882a = true;
            }
        }
        Method method = this.f237883b;
        if (method != null) {
            return method.invoke(obj, objArr);
        }
        if (z16) {
            o.f344523c.w("ReflectFiled", "Field %s is no exists", "recycleUnchecked");
            return null;
        }
        throw new NoSuchFieldException("Method recycleUnchecked is not exists.");
    }
}
