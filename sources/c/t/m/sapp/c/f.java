package c.t.m.sapp.c;

import android.content.Context;
import dalvik.system.DexClassLoader;

/* loaded from: classes11.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static DexClassLoader f18879a;

    /* renamed from: b, reason: collision with root package name */
    public static Context f18880b;

    /* renamed from: c, reason: collision with root package name */
    public static f f18881c;

    public f(Context context) {
        f18880b = context;
        m.a(context).a();
    }

    public static f a(Context context) {
        if (f18881c == null) {
            synchronized (f.class) {
                if (f18881c == null) {
                    f18881c = new f(context);
                }
            }
        }
        return f18881c;
    }

    public void b() {
        try {
            new Thread(new h(f18880b, q.d(q.c(f18880b, "__SP_Tencent_Loc_COMP_INFO__sapp_", "")), false)).start();
        } catch (Throwable unused) {
        }
    }

    public void c() {
        f18881c = null;
        f18879a = null;
    }

    public synchronized DexClassLoader a() {
        DexClassLoader dexClassLoader = f18879a;
        if (dexClassLoader != null) {
            return dexClassLoader;
        }
        Context context = f18880b;
        if (context == null) {
            return null;
        }
        d.a(context).b("load_sapp");
        q.f18911e = System.currentTimeMillis();
        DexClassLoader dexClassLoaderB = g.a(f18880b).b();
        f18879a = dexClassLoaderB;
        if (dexClassLoaderB != null) {
            e.a(f18880b).a();
        }
        b();
        d.a(f18880b).c("load_sapp");
        return f18879a;
    }
}
