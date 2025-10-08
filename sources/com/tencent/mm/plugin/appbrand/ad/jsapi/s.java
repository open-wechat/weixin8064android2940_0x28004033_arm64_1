package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import s65.x;
import x61.f0;
import zc1.z;

/* loaded from: classes8.dex */
public class s extends n0 {
    private static final int CTRL_INDEX = 1166;
    public static final String NAME = "resizeSplashAd";

    /* renamed from: i, reason: collision with root package name */
    public String f70605i = "launch";

    public void x(t8 t8Var, c0 c0Var, int[] iArr) {
        HashMap map = new HashMap();
        String str = this.f70605i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "launch";
        }
        map.put(oa.b.SOURCE, str);
        int i16 = iArr[0];
        int i17 = iArr[1];
        int iE = z.e(i16);
        int iE2 = z.e(i17);
        int iE3 = z.e(x.a(t8Var.getF139119d(), 8.0f) + f0.E(t8Var));
        map.put("screenWidth", Integer.valueOf(iE));
        map.put("screenHeight", Integer.valueOf(iE2));
        map.put("rightButtonTop", Integer.valueOf(iE3));
        m2.j("MicroMsg.JsApiResizeSplashAd", "dispatch, screenWidth:%s, screenHeight:%s,  rightButtonTop:%s", Integer.valueOf(iE), Integer.valueOf(iE2), Integer.valueOf(iE3));
        t(map);
        u(t8Var);
        n(c0Var);
    }
}
