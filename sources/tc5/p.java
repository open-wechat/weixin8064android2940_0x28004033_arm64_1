package tc5;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.b6;
import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public class p implements sc5.a {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f363622a = new AtomicReference();

    @Override // sc5.a
    public sc5.f a(Context context) {
        String str;
        synchronized (this.f363622a) {
            if (this.f363622a.get() == null) {
                try {
                    Constructor<?> declaredConstructor = Class.forName("android.app.ZteDeviceIdentifyManager").getDeclaredConstructor(Context.class);
                    declaredConstructor.setAccessible(true);
                    this.f363622a.set(declaredConstructor.newInstance(context));
                } catch (Throwable unused) {
                    return new sc5.f(null, -10);
                }
            }
        }
        Object obj = this.f363622a.get();
        if (obj == null) {
            return new sc5.f(null, -10);
        }
        try {
            str = (String) obj.getClass().getMethod(b6.NAME, new Class[0]).invoke(obj, new Object[0]);
        } catch (Throwable unused2) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return new sc5.f(str, 0);
        }
        try {
            str = (String) obj.getClass().getMethod(b6.NAME, Context.class).invoke(obj, context);
        } catch (Throwable unused3) {
        }
        return !TextUtils.isEmpty(str) ? new sc5.f(str, 0) : new sc5.f(null, -10);
    }
}
