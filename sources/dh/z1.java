package dh;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes11.dex */
public final class z1 implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f211482a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f211483b;

    public z1(String str, String str2, a2 a2Var) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        IBinder iBinderA = a(str);
        this.f211482a = iBinderA;
        Class<?> cls = Class.forName(str2);
        Class<?> cls2 = Class.forName(str2 + "$Stub");
        ClassLoader classLoader = cls2.getClassLoader();
        if (classLoader == null) {
            throw new IllegalStateException("get service manager ClassLoader fail!");
        }
        this.f211483b = Proxy.newProxyInstance(classLoader, new Class[]{IBinder.class, IInterface.class, cls}, new y1(a2Var, cls2.getDeclaredMethod("asInterface", IBinder.class).invoke(null, iBinderA)));
    }

    public static IBinder a(String str) {
        return (IBinder) Class.forName("android.os.ServiceManager").getDeclaredMethod("getService", String.class).invoke(null, str);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return "queryLocalInterface".equals(method.getName()) ? this.f211483b : method.invoke(this.f211482a, objArr);
    }
}
