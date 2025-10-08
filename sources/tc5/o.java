package tc5;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.b6;
import java.lang.reflect.Method;
import org.chromium.net.NetError;

/* loaded from: classes8.dex */
public class o implements sc5.a {

    /* renamed from: c, reason: collision with root package name */
    public static Object f363618c;

    /* renamed from: d, reason: collision with root package name */
    public static Class f363619d;

    /* renamed from: a, reason: collision with root package name */
    public int f363620a = -1;

    /* renamed from: b, reason: collision with root package name */
    public String f363621b = "";

    @Override // sc5.a
    public synchronized sc5.f a(Context context) {
        this.f363620a = 0;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f363619d = cls;
            try {
                f363618c = cls.newInstance();
                try {
                    Method method = f363619d.getMethod(b6.NAME, Context.class);
                    Object obj = f363618c;
                    if (obj != null && method != null) {
                        try {
                            Object objInvoke = method.invoke(obj, context);
                            if (objInvoke != null) {
                                this.f363621b = (String) objInvoke;
                            } else {
                                this.f363620a = -305;
                            }
                        } catch (Throwable unused) {
                            this.f363620a = -306;
                        }
                    }
                } catch (Throwable unused2) {
                    return sc5.f.a(-304);
                }
            } catch (IllegalAccessException unused3) {
                return sc5.f.a(NetError.ERR_INVALID_REDIRECT);
            } catch (InstantiationException unused4) {
                return sc5.f.a(NetError.ERR_UNKNOWN_URL_SCHEME);
            }
        } catch (Throwable unused5) {
            return sc5.f.a(NetError.ERR_DISALLOWED_URL_SCHEME);
        }
        return new sc5.f(this.f363621b, this.f363620a);
    }
}
