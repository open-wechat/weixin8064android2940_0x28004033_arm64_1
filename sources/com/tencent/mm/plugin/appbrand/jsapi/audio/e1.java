package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 47;
    public static final String NAME = "operateMusicPlayer";

    /* renamed from: g */
    public JsApiOperateMusicPlayer$OperateMusicPlayer f74720g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        this.f74720g = new JsApiOperateMusicPlayer$OperateMusicPlayer(this, c0Var, i16);
        nt0.i2 i2VarC = nt0.k2.d().c(nt0.k2.a("AppBrandService#" + c0Var.hashCode()), true);
        synchronized (i2VarC) {
            if (((com.tencent.mm.plugin.appbrand.ui.banner.w) i2VarC.c("StickyBannerChangeListener", null)) == null) {
                t0 t0Var = new t0(this, i2VarC, c0Var);
                AppBrandSysConfigWC appBrandSysConfigWCI0 = c0Var.I0().i0();
                if (appBrandSysConfigWCI0 != null) {
                    i2VarC.i("pkgType", Integer.valueOf(appBrandSysConfigWCI0.f258277r.f71036d));
                }
                i2VarC.i("StickyBannerChangeListener", t0Var);
                i2VarC.i("appId", c0Var.getAppId());
            }
            if (((com.tencent.mm.plugin.appbrand.v0) i2VarC.c("AppBrandLifeCycle.Listener", null)) == null) {
                u0 u0Var = new u0(this, i2VarC, c0Var);
                i2VarC.i("AppBrandLifeCycle.Listener", u0Var);
                this.f74720g.f74578g = u0Var;
            }
            jsApiOperateMusicPlayer$OperateMusicPlayer = this.f74720g;
            jsApiOperateMusicPlayer$OperateMusicPlayer.getClass();
            jsApiOperateMusicPlayer$OperateMusicPlayer.f74577f = i2VarC;
        }
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74582n = jSONObject.toString();
        this.f74720g.f74583o = c0Var.getAppId();
        this.f74720g.d();
    }
}
