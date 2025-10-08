package dh;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class r {

    /* renamed from: b */
    public static boolean f211432b;

    /* renamed from: a */
    public static final List f211431a = new ArrayList();

    /* renamed from: c */
    public static final b2 f211433c = new b2("bluetooth_manager", "android.bluetooth.IBluetoothManager", new n());

    public static Object a(Object obj, Method method, Object[] objArr) {
        Object objInvoke;
        try {
            objInvoke = method.invoke(obj, objArr);
        } catch (Throwable th6) {
            vi.j.d("Matrix.battery.BluetoothHooker", th6, "reflect invocation fail", new Object[0]);
            objInvoke = null;
        }
        if (objInvoke != null) {
            return objInvoke;
        }
        Class<?> returnType = method.getReturnType();
        if (returnType == null || !returnType.isPrimitive()) {
            return null;
        }
        if (returnType == Byte.TYPE || returnType == Short.TYPE || returnType == Integer.TYPE) {
            return 0;
        }
        if (returnType == Long.TYPE) {
            return 0L;
        }
        if (returnType == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (returnType == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (returnType == Character.TYPE) {
            return (char) 0;
        }
        if (returnType == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        return null;
    }
}
