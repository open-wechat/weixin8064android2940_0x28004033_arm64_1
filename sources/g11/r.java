package g11;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.appstorage.x0;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.tc;
import com.tencent.mm.plugin.appbrand.ui.uc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import rd5.t0;
import wd1.g2;

/* loaded from: classes8.dex */
public class r extends com.tencent.mm.plugin.appbrand.jsapi.b0 implements com.tencent.mm.plugin.appbrand.jsapi.t {

    /* renamed from: q */
    public final t8 f235073q;

    /* renamed from: r */
    public final com.tencent.mm.plugin.appbrand.c f235074r;

    /* renamed from: s */
    public final t1 f235075s;

    /* renamed from: t */
    public ba f235076t;

    /* renamed from: u */
    public q f235077u;

    public r(t8 t8Var, com.tencent.mm.plugin.appbrand.c cVar) {
        t1 x0Var;
        this.f235073q = t8Var;
        this.f235074r = cVar;
        if (((m0) n0.c(m0.class)) != null) {
            Map map = j.f235055a;
            x0Var = i.f235053a;
        } else {
            x0Var = new x0();
        }
        this.f235075s = x0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        return this.f235073q.B(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        this.f235073q.a(i16, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.f0 b(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
        this.f235074r.d(new v(this, str, str2));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String str, String str2, int i16) {
        this.f235074r.d(new t(this, str, str2, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String str, String str2) {
        e(str, str2, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        return this.f235073q.getAppId();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public View getContentView() {
        q runtimeAdViewContainer;
        q qVar = this.f235077u;
        if (qVar != null) {
            return qVar.getContentContainer();
        }
        if (getRuntime() != null) {
            AppBrandRuntime runtime = getRuntime();
            tc tcVar = runtime.f70480s;
            if (tcVar instanceof uc) {
                runtimeAdViewContainer = ((uc) tcVar).getRuntimeAdViewContainer();
            } else {
                runtimeAdViewContainer = runtime.f70490x;
                if (runtimeAdViewContainer == null) {
                    runtimeAdViewContainer = null;
                }
            }
            Object[] objArr = new Object[3];
            objArr[0] = runtimeAdViewContainer;
            objArr[1] = runtime.f70470m;
            tc tcVar2 = runtime.f70480s;
            objArr[2] = tcVar2 == null ? "null" : tcVar2.getClass().getSimpleName();
            m2.j("MicroMsg.AppBrandRuntime", "getRuntimeAdViewContainer:%s, appId:%s, splash:%s", objArr);
            this.f235077u = runtimeAdViewContainer;
            if (runtimeAdViewContainer != null) {
                return runtimeAdViewContainer.getContentContainer();
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getContext */
    public Context getF139119d() {
        return this.f235073q.getF139119d();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g2 getDialogContainer() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public t1 getFileSystem() {
        return this.f235075s;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.k getInterceptor() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getJsRuntime */
    public com.tencent.mm.plugin.appbrand.jsruntime.t getF139120e() {
        return null;
    }

    public AppBrandRuntime getRuntime() {
        return this.f235073q.getRuntime();
    }

    public void i() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: g11.r$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f235078d.i();
                }
            });
            return;
        }
        m2.j("MicroMsg.AppBrandServiceAdComponentView[AppBrandSplashAd]", "destroy view containers", null);
        ba baVar = this.f235076t;
        if (baVar != null) {
            baVar.h();
            this.f235076t = null;
        }
        q qVar = this.f235077u;
        if (qVar != null) {
            qVar.removeAllViews();
            this.f235077u = null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        return (getRuntime() == null || getRuntime().q0()) ? false : true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
        this.f235074r.d(new u(this, m5Var));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        this.f235073q.k(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.g0 m(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        this.f235073q.p(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public com.tencent.mm.plugin.appbrand.jsapi.s q(boolean z16) {
        if (!z16) {
            return getCustomViewContainer();
        }
        if (getRuntime().f70485u1 != null) {
            return getRuntime().f70485u1;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    /* renamed from: v */
    public ba getCustomViewContainer() {
        ba baVar = this.f235076t;
        if (baVar != null) {
            return baVar;
        }
        if (!(getContentView() instanceof ViewGroup)) {
            return null;
        }
        ba baVar2 = new ba((ViewGroup) getContentView());
        this.f235076t = baVar2;
        return baVar2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(m5 m5Var) {
        this.f235074r.d(new s(this, m5Var));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public boolean y() {
        return false;
    }
}
