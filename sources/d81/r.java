package d81;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import ph5.b0;
import wd1.g2;

/* loaded from: classes6.dex */
public final class r implements com.tencent.mm.plugin.appbrand.jsapi.l {

    /* renamed from: d, reason: collision with root package name */
    public final n f208971d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f208972e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f208973f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f208974g;

    /* renamed from: h, reason: collision with root package name */
    public final e f208975h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f208976i;

    public r(n view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f208971d = view;
        new q3(Looper.getMainLooper());
        this.f208972e = new AtomicBoolean(false);
        this.f208973f = oh5.h.a(new p(this));
        this.f208974g = oh5.h.a(new q(this));
        this.f208975h = new e(view);
        HashMap map = new HashMap();
        for (j0 j0Var : b0.c(new c())) {
            String strK = j0Var.k();
            kotlin.jvm.internal.o.f(strK, "getName(...)");
            map.put(strK, j0Var);
        }
        this.f208976i = map;
        new CopyOnWriteArraySet();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        return (uc.b) this.f208971d.getRt().i1(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        e eVar = this.f208975h;
        eVar.getClass();
        StringBuilder sb6 = new StringBuilder("typeof WeixinJSBridge !== 'undefined' && WeixinJSBridge.invokeCallbackHandler(");
        sb6.append(i16);
        sb6.append(", ");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "{}";
        }
        sb6.append(str);
        sb6.append(')');
        e.a(eVar, sb6.toString(), null, 2, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public f0 b(Class cls) {
        c0 c0Var;
        if (cls == null || (c0Var = (c0) this.f208971d.getRt().f70473p) == null) {
            return null;
        }
        return c0Var.b(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
        e(str, str2, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String str, String str2, int i16) {
        e eVar = this.f208975h;
        eVar.getClass();
        if (str == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("typeof WeixinJSBridge !== 'undefined' && WeixinJSBridge.subscribeHandler('");
        sb6.append(str);
        sb6.append("', ");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "{}";
        }
        sb6.append(str2);
        sb6.append(')');
        e.a(eVar, sb6.toString(), null, 2, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String str, String str2) {
        e(str, str2, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        return this.f208971d.getAppId();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        return this.f208971d.getRt().M.b();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public xd5.a getAsyncHandler() {
        return (q3) ((oh5.n) this.f208973f).getValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public int getComponentId() {
        return hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public Context getContext() {
        return this.f208971d.getAndroidContext();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g2 getDialogContainer() {
        return this.f208971d.getRt().W();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public t1 getFileSystem() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.k getInterceptor() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsruntime.t getJsRuntime() {
        return (com.tencent.mm.plugin.appbrand.jsruntime.t) ((oh5.n) this.f208974g).getValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        return !this.f208971d.getRt().q0();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
        if (m5Var == null) {
            return;
        }
        if (!(m5Var instanceof com.tencent.mm.plugin.appbrand.jsapi.webview.b)) {
            w(m5Var);
            return;
        }
        c0 c0Var = (c0) this.f208971d.getRt().f70473p;
        if (c0Var == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.webview.b bVar = (com.tencent.mm.plugin.appbrand.jsapi.webview.b) m5Var;
        bVar.s("webviewId", Integer.valueOf(this.f208971d.hashCode()));
        bVar.s("htmlId", Integer.valueOf(this.f208971d.getHtmlId()));
        bVar.v(c0Var, this.f208971d.hashCode());
        bVar.m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        this.f208971d.getRt().h1(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g0 m(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        return this.f208971d.getRt().Y(clazz);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(g0 g0Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        this.f208971d.getRt().g1(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(m5 m5Var) {
        if (m5Var == null) {
            return;
        }
        e(m5Var.k(), m5Var.o(), 0);
    }
}
