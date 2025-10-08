package dh;

import android.text.TextUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class o implements InvocationHandler {

    /* renamed from: a */
    public final /* synthetic */ Object f211416a;

    public o(Object obj) {
        this.f211416a = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        if ("startDiscovery".equals(method.getName())) {
            Iterator it = ((ArrayList) r.f211431a).iterator();
            while (it.hasNext()) {
                yg.b0 b0Var = ((yg.x) ((q) it.next())).f436535a;
                String strB = b0Var.j() ? b0Var.f436284a.f423264d.A.b() : "";
                vi.j.c("Matrix.battery.BlueToothMonitorFeature", "#onStartDiscovery, stack = " + strB, new Object[0]);
                yg.a0 a0Var = b0Var.f436297b;
                a0Var.getClass();
                if (!TextUtils.isEmpty(strB)) {
                    a0Var.f436288d = strB;
                }
                a0Var.f436286b++;
            }
        }
        try {
            return r.a(this.f211416a, method, objArr);
        } catch (Throwable th6) {
            vi.j.d("Matrix.battery.BluetoothHooker", th6, "invokeBluetooth fail", new Object[0]);
            return null;
        }
    }
}
