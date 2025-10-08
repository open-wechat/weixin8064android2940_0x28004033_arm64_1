package xd;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.websocket.libwcwss.WcwssNative;
import java.lang.ref.WeakReference;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes8.dex */
public class x0 {

    /* renamed from: h, reason: collision with root package name */
    public WcwssNative f422592h;

    /* renamed from: i, reason: collision with root package name */
    public WcwssNative.IWcWssReportListener f422593i;

    /* renamed from: j, reason: collision with root package name */
    public WcwssNative.IWcWssWebSocketListener f422594j;

    /* renamed from: a, reason: collision with root package name */
    public String f422585a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f422586b = -1;

    /* renamed from: c, reason: collision with root package name */
    public ia1.a f422587c = null;

    /* renamed from: d, reason: collision with root package name */
    public X509TrustManager f422588d = null;

    /* renamed from: e, reason: collision with root package name */
    public boolean f422589e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f422590f = true;

    /* renamed from: g, reason: collision with root package name */
    public String f422591g = null;

    /* renamed from: k, reason: collision with root package name */
    public final v0 f422595k = new v0(this, new r0(this));

    public void a(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        String string;
        m2.j("Luggage.WcWssNativeInstallHelper", "createWcWssBinding", null);
        w0 w0Var = (w0) bv4.n0.c(w0.class);
        if (w0Var != null) {
            ((u51.i0) w0Var).getClass();
            boolean z16 = true;
            Boolean bool = (1 >= m2.g() && (string = a3.l().getString("appbrandgame_open_nativewss", "")) != null && string.equalsIgnoreCase("close")) ? Boolean.TRUE : Boolean.FALSE;
            if (bool.booleanValue()) {
                m2.j("MicroMsg.AppBrand.WcWssNativeSwitchDelegateImpl", "createWcWssBinding Command close", null);
                z16 = false;
            }
            this.f422589e = z16;
        }
        if (!this.f422589e) {
            m2.e("Luggage.WcWssNativeInstallHelper", "createWcWssBinding xSwitch false", null);
            return;
        }
        if (tVar == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "createWcWssBinding jsruntime is null", null);
            return;
        }
        this.f422591g = String.valueOf(i16);
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
        if (f0Var == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "createWcWssBinding jsThreadHandler is null", null);
            return;
        }
        WeakReference weakReference = new WeakReference(f0Var);
        WeakReference weakReference2 = new WeakReference(lVar);
        a0 a0Var = (a0) bv4.n0.c(a0.class);
        if (a0Var != null) {
            boolean zAa = ((u51.g0) a0Var).aa();
            this.f422590f = zAa;
            m2.j("Luggage.WcWssNativeInstallHelper", "createWcWssBinding xLibUVSwitch:%b ", Boolean.valueOf(zAa));
        }
        n0 n0Var = new n0(this);
        com.tencent.mm.plugin.appbrand.jsruntime.y lifecycleOwner = (com.tencent.mm.plugin.appbrand.jsruntime.y) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class);
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        this.f422593i = new a1(n0Var, lifecycleOwner);
        p0 p0Var = new p0(this, weakReference, weakReference2);
        com.tencent.mm.plugin.appbrand.jsruntime.y lifecycleOwner2 = (com.tencent.mm.plugin.appbrand.jsruntime.y) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class);
        kotlin.jvm.internal.o.g(lifecycleOwner2, "lifecycleOwner");
        this.f422594j = new d1(p0Var, lifecycleOwner2);
        f0Var.v0(new q0(this, tVar));
    }

    public void b(com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        m2.j("Luggage.WcWssNativeInstallHelper", "destroyWcWssBinding mContextId:%s", this.f422585a);
        if (!this.f422589e) {
            m2.e("Luggage.WcWssNativeInstallHelper", "destroyWcWssBinding xSwitch false", null);
        } else if (tVar == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "destroyWcWssBinding jsruntime is null", null);
        } else {
            ((com.tencent.mm.plugin.appbrand.jsruntime.y) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class)).r(this.f422595k);
        }
    }

    public void c(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var) {
        m2.j("Luggage.WcWssNativeInstallHelper", "initConfigWcWss mContextId:%s", this.f422585a);
        if (!this.f422589e) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss xSwitch false", null);
            return;
        }
        if (tVar == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss jsruntime is null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
        if (f0Var == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss jsThreadHandler is null", null);
            return;
        }
        WcwssNative.IWcWssReportListener iWcWssReportListener = this.f422593i;
        if (iWcWssReportListener instanceof a1) {
            a1 a1Var = (a1) iWcWssReportListener;
            androidx.lifecycle.y lifecycleOwner = c0Var.getLifecycleOwner();
            a1Var.getClass();
            if (lifecycleOwner != null) {
                zs4.b.g(new z0(lifecycleOwner, a1Var));
            }
        }
        WcwssNative.IWcWssWebSocketListener iWcWssWebSocketListener = this.f422594j;
        if (iWcWssWebSocketListener instanceof d1) {
            d1 d1Var = (d1) iWcWssWebSocketListener;
            androidx.lifecycle.y lifecycleOwner2 = c0Var.getLifecycleOwner();
            d1Var.getClass();
            if (lifecycleOwner2 != null) {
                zs4.b.g(new c1(lifecycleOwner2, d1Var));
            }
        }
        w0 w0Var = (w0) bv4.n0.c(w0.class);
        boolean z16 = false;
        if (w0Var != null) {
            ((u51.i0) w0Var).getClass();
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_wcwss_binding_close_when_suspend, 1) > 0) {
                z16 = true;
            }
        }
        m2.j("Luggage.WcWssNativeInstallHelper", "initConfigWcWss appId:%s, closeWcWssSocketsWhenSuspend:%b", c0Var.getAppId(), Boolean.valueOf(z16));
        if (z16) {
            c0Var.getRuntime().M.a(new t0(this, f0Var));
        }
        f0Var.v0(new u0(this, c0Var));
    }
}
