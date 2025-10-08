package gq1;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class d implements InvocationHandler {

    /* renamed from: b, reason: collision with root package name */
    public static String f255356b = "mShow";

    /* renamed from: a, reason: collision with root package name */
    public final Object f255357a;

    public d(Object obj) {
        this.f255357a = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj2 = this.f255357a;
        if (obj2 == null) {
            return null;
        }
        if (method.getName().equals("enqueueToast") && objArr[1].getClass().getName().equals("android.widget.Toast$TN")) {
            try {
                Field declaredField = objArr[1].getClass().getDeclaredField(f255356b);
                declaredField.setAccessible(true);
                bq1.a.a(declaredField);
                declaredField.set(objArr[1], new a(this, (Runnable) declaredField.get(objArr[1])));
                m2.j("MicroMsg.INotificationManagerInvocationHandler", "replace Toast.TN.mShow succ", null);
            } catch (Exception e16) {
                m2.e("MicroMsg.INotificationManagerInvocationHandler", e16.getMessage(), null);
            }
        }
        return method.invoke(obj2, objArr);
    }
}
