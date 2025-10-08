package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class i extends n0 {
    private static final int CTRL_INDEX = 753;
    public static final String NAME = "onSplashAdClose";

    /* renamed from: i, reason: collision with root package name */
    public String f70591i = "launch";

    public void x(c0 c0Var) {
        com.tencent.mm.plugin.appbrand.c cVar;
        if (c0Var == null || c0Var.I0() == null || (cVar = c0Var.I0().f79171s2) == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = this.f70591i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "launch";
        }
        map.put(oa.b.SOURCE, str);
        m2.j("MicroMsg.JsApiEventOnSplashAdClosed[AppBrandSplashAd]", "dispatch, source:%s", this.f70591i);
        cVar.d(new h(this, map, c0Var));
    }
}
