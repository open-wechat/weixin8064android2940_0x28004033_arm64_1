package dh;

import android.os.IBinder;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.Map;

/* loaded from: classes11.dex */
public class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f211314a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211315b;

    /* renamed from: c, reason: collision with root package name */
    public final a2 f211316c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f211317d;

    /* renamed from: e, reason: collision with root package name */
    public IBinder f211318e;

    public b2(String str, String str2, a2 a2Var) {
        this.f211314a = str;
        this.f211315b = str2;
        this.f211316c = a2Var;
    }

    public boolean a() {
        String str = this.f211314a;
        String str2 = this.f211315b;
        vi.j.c("Matrix.battery.SystemServiceBinderHooker", "doHook: serviceName:%s, serviceClsName:%s", str, str2);
        try {
            z1 z1Var = new z1(str, str2, this.f211316c);
            Class<?> cls = Class.forName("android.os.ServiceManager");
            ClassLoader classLoader = cls.getClassLoader();
            if (classLoader == null) {
                throw new IllegalStateException("Can not get ClassLoader of ".concat(cls.getName()));
            }
            IBinder iBinder = (IBinder) Proxy.newProxyInstance(classLoader, new Class[]{IBinder.class}, z1Var);
            Field declaredField = Class.forName("android.os.ServiceManager").getDeclaredField("sCache");
            declaredField.setAccessible(true);
            ((Map) declaredField.get(null)).put(str, iBinder);
            this.f211318e = iBinder;
            this.f211317d = z1Var.f211482a;
            return true;
        } catch (Throwable th6) {
            vi.j.b("Matrix.battery.SystemServiceBinderHooker", "#doHook exp: " + th6.getLocalizedMessage(), new Object[0]);
            return false;
        }
    }

    public boolean b() {
        String str = this.f211314a;
        if (this.f211317d == null) {
            vi.j.f("Matrix.battery.SystemServiceBinderHooker", "#doUnHook mOriginServiceBinder null", new Object[0]);
            return false;
        }
        if (this.f211318e == null) {
            vi.j.f("Matrix.battery.SystemServiceBinderHooker", "#doUnHook mDelegateServiceBinder null", new Object[0]);
            return false;
        }
        try {
            if (this.f211318e != z1.a(str)) {
                vi.j.f("Matrix.battery.SystemServiceBinderHooker", "#doUnHook mDelegateServiceBinder != currentBinder", new Object[0]);
                return false;
            }
            Field declaredField = Class.forName("android.os.ServiceManager").getDeclaredField("sCache");
            declaredField.setAccessible(true);
            ((Map) declaredField.get(null)).put(str, this.f211317d);
            return true;
        } catch (Throwable th6) {
            vi.j.b("Matrix.battery.SystemServiceBinderHooker", "#doUnHook exp: " + th6.getLocalizedMessage(), new Object[0]);
            return false;
        }
    }
}
