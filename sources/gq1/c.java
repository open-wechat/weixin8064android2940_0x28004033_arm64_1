package gq1;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class c extends d {
    public c(Object obj) {
        super(obj);
        d.f255356b = "mHandler";
    }

    @Override // gq1.d, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj2 = this.f255357a;
        if (obj2 == null) {
            return null;
        }
        if (method.getName().equals("enqueueToast") && objArr[1].getClass().getName().equals("android.widget.Toast$TN")) {
            try {
                Field declaredField = objArr[1].getClass().getDeclaredField(d.f255356b);
                declaredField.setAccessible(true);
                bq1.a.a(declaredField);
                declaredField.set(objArr[1], new b(this, (Handler) declaredField.get(objArr[1])));
                m2.j("MicroMsg.INotificationManagerInvocationHandler", "replace Toast.TN.mShow succ", null);
            } catch (Exception e16) {
                m2.e("MicroMsg.INotificationManagerInvocationHandler", e16.getMessage(), null);
            }
        }
        return method.invoke(obj2, objArr);
    }
}
