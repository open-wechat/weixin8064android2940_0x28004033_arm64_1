package cd3;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class l implements InvocationHandler {

    /* renamed from: a */
    public final /* synthetic */ m f23088a;

    public l(m mVar) {
        this.f23088a = mVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        boolean zEquals = u.f23117q.equals(method.getName());
        m mVar = this.f23088a;
        if (zEquals) {
            return mVar.f23094d.f23131e;
        }
        try {
            return method.invoke(mVar.f23098a.asBinder(), objArr);
        } catch (InvocationTargetException e16) {
            Throwable targetException = e16.getTargetException();
            Class<?>[] exceptionTypes = method.getExceptionTypes();
            if (exceptionTypes != null && exceptionTypes.length > 0) {
                for (Class<?> cls : method.getExceptionTypes()) {
                    if (cls.isAssignableFrom(targetException.getClass())) {
                        throw targetException;
                    }
                }
            }
            u.d(mVar.f23094d, targetException);
            return u.a(mVar.f23094d, method);
        } catch (Throwable th6) {
            u.d(mVar.f23094d, th6);
            return u.a(mVar.f23094d, method);
        }
    }
}
