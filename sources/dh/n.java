package dh;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes11.dex */
public class n implements a2 {
    @Override // dh.a2
    public Object a(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objNewProxyInstance = null;
        if ("registerAdapter".equals(method.getName())) {
            Object objInvoke = method.invoke(obj, objArr);
            try {
                objNewProxyInstance = Proxy.newProxyInstance(objInvoke.getClass().getClassLoader(), new Class[]{IBinder.class, IInterface.class, Class.forName("android.bluetooth.IBluetooth")}, new o(objInvoke));
            } catch (Throwable th6) {
                vi.j.d("Matrix.battery.BluetoothHooker", th6, "proxyBluetooth fail", new Object[0]);
            }
            return objNewProxyInstance == null ? objInvoke : objNewProxyInstance;
        }
        if (!"getBluetoothGatt".equals(method.getName())) {
            return null;
        }
        Object objInvoke2 = method.invoke(obj, objArr);
        try {
            objNewProxyInstance = Proxy.newProxyInstance(objInvoke2.getClass().getClassLoader(), new Class[]{IBinder.class, IInterface.class, Class.forName("android.bluetooth.IBluetoothGatt")}, new p(objInvoke2));
        } catch (Throwable th7) {
            vi.j.d("Matrix.battery.BluetoothHooker", th7, "proxyBluetoothGatt fail", new Object[0]);
        }
        return objNewProxyInstance == null ? objInvoke2 : objNewProxyInstance;
    }

    @Override // dh.a2
    public void b(Method method, Object[] objArr) {
    }
}
