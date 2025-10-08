package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class m extends n0 {
    private static final int CTRL_INDEX = 751;
    public static final String NAME = "onSplashAdShow";

    /* renamed from: i */
    public String f70599i = "launch";

    public void x(c0 c0Var) {
        if (c0Var == null || c0Var.I0() == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = this.f70599i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "launch";
        }
        map.put(oa.b.SOURCE, str);
        m2.j("MicroMsg.JsApiEventOnSplashAdShow[AppBrandSplashAd]", "dispatch, source:%s", this.f70599i);
        c0Var.I0().f79171s2.d(new l(this, map, c0Var));
    }
}
