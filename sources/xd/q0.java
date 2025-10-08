package xd;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.websocket.libwcwss.WcwssNative;

/* loaded from: classes8.dex */
public class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f422566d;

    /* renamed from: e */
    public final /* synthetic */ x0 f422567e;

    public q0(x0 x0Var, com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        this.f422567e = x0Var;
        this.f422566d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("Luggage.WcWssNativeInstallHelper", "createWcWssBinding setCallback ", null);
        x0 x0Var = this.f422567e;
        if (x0Var.f422585a != null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "createWcWssBinding mContextId != null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) this.f422566d.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        if (l0Var == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "createWcWssBinding v8Addon is null", null);
            return;
        }
        x0Var.f422592h = new WcwssNative();
        WcwssNative wcwssNative = x0Var.f422592h;
        if (wcwssNative == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "createWcWssBinding mWcwssNative = null", null);
            return;
        }
        if (x0Var.f422590f) {
            x0Var.f422585a = wcwssNative.initWcwss(l0Var.Q(), l0Var.L(), l0Var.B());
        } else {
            x0Var.f422585a = wcwssNative.initWcwss(l0Var.Q(), l0Var.L(), 0L);
        }
        x0Var.f422586b = x0Var.f422592h.setCallback(x0Var.f422594j, x0Var.f422593i);
        m2.j("Luggage.WcWssNativeInstallHelper", "createWcWssBinding setCallback mContextId:%s,mInitCallBack:%d", x0Var.f422585a, Integer.valueOf(x0Var.f422586b));
    }
}
