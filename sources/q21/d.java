package q21;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.b0;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.plugin.appbrand.jsapi.k;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.jsapi.s;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.we;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wd1.g2;

/* loaded from: classes8.dex */
public final class d extends b0 implements t, l {

    /* renamed from: q, reason: collision with root package name */
    public final t8 f332535q;

    /* renamed from: r, reason: collision with root package name */
    public ba f332536r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f332537s;

    public d(t8 service) {
        o.g(service, "service");
        this.f332535q = service;
        m2.j("DirectGame.AppBrandServiceDirectGameComponentView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        return this.f332535q.B(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        this.f332535q.a(i16, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public f0 b(Class cls) {
        return this.f332535q.b(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String api, c0 JsRt) {
        o.g(api, "api");
        o.g(JsRt, "JsRt");
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
        this.f332535q.d(str, str2, iArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String str, String str2, int i16) {
        this.f332535q.i0(str, str2, i16, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String str, String str2) {
        this.f332535q.e(str, str2, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        return this.f332535q.getAppId();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        return this.f332535q.getAppState();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public View getContentView() {
        b bVar;
        ViewGroup viewGroup = this.f332537s;
        if (viewGroup != null) {
            return viewGroup;
        }
        AppBrandRuntime runtime = getRuntime();
        boolean z16 = false;
        if (runtime != null && runtime.r0()) {
            z16 = true;
        }
        if (z16) {
            AppBrandRuntime runtime2 = getRuntime();
            if (runtime2 != null) {
                if (runtime2.C == null) {
                    b bVar2 = new b(runtime2.f70463d, runtime2);
                    runtime2.C = bVar2;
                    we.DirectGameCoverViewContainer.a(runtime2, bVar2);
                    m2.j("MicroMsg.AppBrandRuntime", "[DirectGame] create directGameCoverViewContainer, appId:%s", runtime2.f70470m);
                }
                bVar = runtime2.C;
            } else {
                bVar = null;
            }
            this.f332537s = bVar;
            StringBuilder sb6 = new StringBuilder("getContentView, get runtimeCoverViewContainer:");
            ViewGroup viewGroup2 = this.f332537s;
            sb6.append(viewGroup2 != null ? viewGroup2.getClass().getSimpleName() : null);
            m2.j("DirectGame.AppBrandServiceDirectGameComponentView", sb6.toString(), null);
        }
        return this.f332537s;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public Context getContext() {
        return this.f332535q.getContext();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g2 getDialogContainer() {
        return this.f332535q.getDialogContainer();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public t1 getFileSystem() {
        return this.f332535q.getFileSystem();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public k getInterceptor() {
        return this.f332535q.f76747h;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsruntime.t getJsRuntime() {
        return this.f332535q.getJsRuntime();
    }

    public final AppBrandRuntime getRuntime() {
        return this.f332535q.getRuntime();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public ba getCustomViewContainer() {
        ba baVar = this.f332536r;
        if (baVar != null) {
            return baVar;
        }
        if (!(getContentView() instanceof ViewGroup)) {
            return null;
        }
        this.f332536r = new ba((ViewGroup) getContentView());
        m2.j("DirectGame.AppBrandServiceDirectGameComponentView", "getCustomViewContainer, create customViewContainer:" + this.f332536r, null);
        return this.f332536r;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        if (getRuntime() != null) {
            AppBrandRuntime runtime = getRuntime();
            o.d(runtime);
            if (!runtime.q0()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
        this.f332535q.j(m5Var, iArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        this.f332535q.k(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g0 m(Class p06) {
        o.g(p06, "p0");
        return this.f332535q.m(p06);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(g0 g0Var) {
        return this.f332535q.o(g0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        this.f332535q.p(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public s q(boolean z16) {
        if (!z16) {
            return getCustomViewContainer();
        }
        AppBrandRuntime runtime = getRuntime();
        if (runtime != null) {
            return runtime.f70485u1;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(m5 m5Var) {
        t8 t8Var = this.f332535q;
        t8Var.getClass();
        m5Var.p(t8Var).m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public boolean y() {
        return 2 == getContext().getResources().getConfiguration().orientation;
    }
}
