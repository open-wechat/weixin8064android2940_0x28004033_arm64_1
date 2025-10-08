package dh;

import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class x0 implements a2 {
    @Override // dh.a2
    public Object a(Object obj, Method method, Object[] objArr) {
        return null;
    }

    @Override // dh.a2
    public void b(Method method, Object[] objArr) {
        if ("requestLocationUpdates".equals(method.getName())) {
            long jLongValue = -1;
            float fFloatValue = -1.0f;
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj != null && "android.location.LocationRequest".equals(obj.getClass().getName())) {
                        try {
                            Method declaredMethod = obj.getClass().getDeclaredMethod("getFastestInterval", new Class[0]);
                            declaredMethod.setAccessible(true);
                            jLongValue = ((Long) declaredMethod.invoke(obj, new Object[0])).longValue();
                            Method declaredMethod2 = obj.getClass().getDeclaredMethod("getSmallestDisplacement", new Class[0]);
                            declaredMethod2.setAccessible(true);
                            fFloatValue = ((Float) declaredMethod2.invoke(obj, new Object[0])).floatValue();
                        } catch (Throwable th6) {
                            vi.j.d("Matrix.battery.LocationHooker", th6, "", new Object[0]);
                        }
                    }
                }
            }
            Iterator it = ((ArrayList) z0.f211479a).iterator();
            while (it.hasNext()) {
                yg.m2 m2Var = ((yg.i2) ((y0) it.next())).f436412a;
                String strB = m2Var.j() ? m2Var.f436284a.f423264d.A.b() : "";
                vi.j.c("Matrix.battery.LocationMonitorFeature", "#onRequestLocationUpdates, time = " + jLongValue + ", distance = " + fFloatValue + ", stack = " + strB, new Object[0]);
                yg.l2 l2Var = m2Var.f436450b;
                l2Var.getClass();
                if (!TextUtils.isEmpty(strB)) {
                    l2Var.f436435b = strB;
                }
                l2Var.f436434a++;
            }
        }
    }
}
