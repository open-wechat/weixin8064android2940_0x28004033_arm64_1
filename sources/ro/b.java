package ro;

import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public class b implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final Object f347606a;

    public b(WindowManager windowManager) {
        this.f347606a = windowManager;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        boolean z16 = false;
        if (method.getName().equals("removeViewImmediate")) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 0) {
                int length = stackTrace.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        break;
                    }
                    if (stackTrace[i16].getMethodName().equals("handleDestroyActivity")) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
            }
        }
        Object obj2 = this.f347606a;
        if (!z16) {
            return method.invoke(obj2, objArr);
        }
        try {
            m2.j("MicroMsg.WindowManagerInvocationHandler", "removeViewImmediate", null);
            return method.invoke(obj2, objArr);
        } catch (Exception unused) {
            m2.e("MicroMsg.WindowManagerInvocationHandler", "catch it", null);
            return null;
        }
    }
}
