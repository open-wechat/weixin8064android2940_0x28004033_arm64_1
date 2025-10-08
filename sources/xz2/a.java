package xz2;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.plugin.appbrand.jsapi.k;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.lite.logic.p2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.r6;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import wd1.g2;

/* loaded from: classes6.dex */
public final class a implements c0 {

    /* renamed from: g */
    public f f428498g;

    /* renamed from: h */
    public WeakReference f428499h;

    /* renamed from: i */
    public t1 f428500i;

    /* renamed from: d */
    public final q3 f428495d = new q3(Looper.getMainLooper());

    /* renamed from: e */
    public final d f428496e = new d();

    /* renamed from: f */
    public final b f428497f = new b();

    /* renamed from: m */
    public String f428501m = "";

    /* renamed from: n */
    public String f428502n = "liteapp";

    /* renamed from: o */
    public long f428503o = 1;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "customize", null);
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "callback callbackId:%s dst:%s", Integer.valueOf(i16), str);
        i.b().a(i16, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public f0 b(Class cls) {
        Object[] objArr = new Object[1];
        objArr[0] = cls != null ? cls.getName() : null;
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getConfig clazz name:%s", objArr);
        f0 f0Var = this.f428497f;
        if (f0Var != null) {
            return f0Var;
        }
        try {
            f0 f0Var2 = (f0) new hn5.b(cls, cls).c().f263458b;
            if (f0Var2 != null) {
                try {
                    m2.j("WxaLiteApp.LiteAppAppBrandComponent", "attachConfig", null);
                } catch (Exception unused) {
                    f0Var = f0Var2;
                    o.d(cls);
                    m2.e("WxaLiteApp.LiteAppAppBrandComponent", "Make sure %s has default constructor", cls.getName());
                    return f0Var;
                }
            }
            return f0Var2;
        } catch (Exception unused2) {
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "checkIsActivatedForEval %s", str);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "publish event:%s data:%s dst:%d", str, str2, iArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String str, String str2, int i16) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "dispatch event:%s data:%s src:%d", str, str2, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String str, String str2) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "dispatch event:%s data:%s", str, str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getAppId", null);
        return this.f428502n;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getAppState", null);
        return r11.b.FOREGROUND;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public xd5.a getAsyncHandler() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getAsyncHandler", null);
        return this.f428495d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public int getComponentId() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getComponentId", null);
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getContext */
    public Context getF139119d() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getContext", null);
        WeakReference weakReference = this.f428499h;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        if (context != null) {
            return context;
        }
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        return context2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g2 getDialogContainer() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getDialogContainer", null);
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public t1 getFileSystem() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getFileSystem", null);
        t1 t1Var = this.f428500i;
        if (t1Var == null) {
            String strO = new r6(p2.f(), "luggage/liteapp/objects").o();
            o.f(strO, "getAbsolutePath(...)");
            this.f428501m = strO;
            m2.j("WxaLiteApp.LiteAppAppBrandComponent", "tmpDirPath: " + this.f428501m, null);
            this.f428500i = new c(this.f428501m, this.f428502n, this.f428503o);
        } else {
            if (t1Var == null) {
                o.o("mFS");
                throw null;
            }
            ((c) t1Var).f428505e = this.f428502n;
            if (t1Var == null) {
                o.o("mFS");
                throw null;
            }
            ((c) t1Var).f428506f = this.f428503o;
        }
        t1 t1Var2 = this.f428500i;
        if (t1Var2 != null) {
            return t1Var2;
        }
        o.o("mFS");
        throw null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public k getInterceptor() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getInterceptor", null);
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getJsRuntime */
    public t getF139120e() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "getJsRuntime", null);
        return this.f428496e;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.c0
    public AppBrandRuntime getRuntime() {
        WeakReference weakReference = this.f428499h;
        if ((weakReference != null ? (Context) weakReference.get() : null) == null) {
            m2.s("WxaLiteApp.LiteAppAppBrandComponent", "not call setContext", null);
            return null;
        }
        WeakReference weakReference2 = this.f428499h;
        Context context = weakReference2 != null ? (Context) weakReference2.get() : null;
        o.d(context);
        this.f428498g = new f(context);
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "context: " + getF139119d(), null);
        f fVar = this.f428498g;
        o.d(fVar);
        return fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "isRunning", null);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
        Object[] objArr = new Object[2];
        objArr[0] = m5Var != null ? m5Var.k() : null;
        objArr[1] = String.valueOf(iArr);
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "publish event:%s dst:%s", objArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "scheduleToUiThreadDelayed", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g0 m(Class clazz) {
        o.g(clazz, "clazz");
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(g0 g0Var) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "attachEnvContext", null);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "scheduleToUiThread", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public Context s() {
        WeakReference weakReference = this.f428499h;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        return context instanceof Activity ? context : getF139119d();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(m5 m5Var) {
        Object[] objArr = new Object[1];
        objArr[0] = m5Var != null ? m5Var.k() : null;
        m2.j("WxaLiteApp.LiteAppAppBrandComponent", "dispatch event:%s", objArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.c0
    public ICommLibReader z() {
        return null;
    }
}
