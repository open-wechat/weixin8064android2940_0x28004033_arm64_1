package jc1;

import android.util.Log;
import com.luggage.trace.TracerJni;
import com.tencent.luggage.sdk.jsapi.component.service.g2;
import com.tencent.luggage.sdk.jsapi.component.service.y1;
import com.tencent.mm.plugin.appbrand.gc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static int f279089a = -1;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f279090b;

    /* renamed from: d, reason: collision with root package name */
    public static a f279092d;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f279091c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final c f279093e = new k();

    public static final double a() {
        if (f279090b) {
            return TracerJni.INSTANCE.nativeCurrentMicroseconds();
        }
        return 0.0d;
    }

    public static final void b(String str) {
        b bVar;
        if (!f279090b || (bVar = (b) f279091c.get(str)) == null) {
            return;
        }
        bVar.flush();
    }

    public static final b c(String str) {
        m2.j("Luggage.LuggageTracer", "get instanceId:" + str, null);
        return (b) f279091c.get(str);
    }

    public static final void d(String str, boolean z16) {
        int i16 = z16 ? 0 : f279089a;
        if (i16 != -1) {
            f279090b = true;
        }
        m2.j("Luggage.LuggageTracer", "init instanceId:" + str, null);
        if (str == null) {
            m2.s("Luggage.LuggageTracer", "init fail, instanceId is null, stack:" + Log.getStackTraceString(new Throwable()), null);
        } else if (f279092d == null || w6.k(g2.f28937a.c(y1.f29065a))) {
            HashMap map = f279091c;
            ((k) f279093e).getClass();
            map.put(str, i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? g.f279084a : new gc() : j.f279088a : i.f279086b : new h());
        } else {
            m2.s("Luggage.LuggageTracer", "init fail, dynamicSo and so not ready, stack:" + Log.getStackTraceString(new Throwable()), null);
            f279090b = false;
        }
    }

    public static final void e(String str, String category, String name) {
        b bVar;
        o.g(category, "category");
        o.g(name, "name");
        if (!f279090b || (bVar = (b) f279091c.get(str)) == null) {
            return;
        }
        bVar.c(category, name);
    }

    public static final int f(String str, String category, String name) {
        b bVar;
        o.g(category, "category");
        o.g(name, "name");
        if (!f279090b || (bVar = (b) f279091c.get(str)) == null) {
            return -1;
        }
        return bVar.k(category, name);
    }

    public static final void g(String str) {
        b bVar;
        if (!f279090b || (bVar = (b) f279091c.get(str)) == null) {
            return;
        }
        bVar.g();
    }

    public static final void h(String str, int i16) {
        b bVar;
        if (!f279090b || (bVar = (b) f279091c.get(str)) == null) {
            return;
        }
        bVar.j(i16);
    }

    public static final void i(String str, String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        if (f279090b) {
            HashMap map = f279091c;
            b bVar = (b) map.get(str);
            if (bVar != null) {
                bVar.c(category, name);
            }
            b bVar2 = (b) map.get(str);
            if (bVar2 != null) {
                bVar2.g();
            }
        }
    }

    public static final b j(String str) {
        m2.j("Luggage.LuggageTracer", "unInit instanceId:" + str, null);
        if (str != null) {
            return (b) f279091c.remove(str);
        }
        m2.s("Luggage.LuggageTracer", "unInit fail, instanceId is null, stack:" + Log.getStackTraceString(new Throwable()), null);
        return null;
    }
}
