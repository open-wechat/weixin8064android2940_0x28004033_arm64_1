package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class g extends n0 {
    private static final int CTRL_INDEX = 760;
    public static final String NAME = "onSplashAdButtonClicked";

    /* renamed from: i, reason: collision with root package name */
    public String f70586i = "launch";

    /* renamed from: m, reason: collision with root package name */
    public String f70587m = "close";

    public void x(c0 c0Var) {
        if (c0Var == null || c0Var.I0() == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = this.f70586i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "launch";
        }
        map.put(oa.b.SOURCE, str);
        String str2 = this.f70587m;
        if (str2 == null) {
            str2 = "close";
        }
        map.put("buttonType", str2);
        m2.j("MicroMsg.JsApiEventOnSplashAdButtonClicked[AppBrandSplashAd]", "dispatch, source:%s, buttonType:%s", this.f70586i, this.f70587m);
        c0Var.I0().f79171s2.d(new f(this, map, c0Var));
    }
}
