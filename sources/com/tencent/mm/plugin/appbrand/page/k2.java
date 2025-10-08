package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class k2 extends com.tencent.mm.plugin.appbrand.jsapi.n0 {
    private static final int CTRL_INDEX = 49;
    public static final String NAME = "onAppEnterBackground";

    public void x(AppBrandRuntime appBrandRuntime) {
        String str;
        HashMap map = new HashMap(1);
        int iOrdinal = com.tencent.mm.plugin.appbrand.x0.d(appBrandRuntime.f70470m).ordinal();
        if (iOrdinal == 0) {
            str = "close";
        } else if (iOrdinal != 1) {
            str = "hide";
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    str = "hang";
                } else if (iOrdinal != 4 && iOrdinal != 6 && iOrdinal == 7) {
                    str = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l.NAME;
                }
            }
        } else {
            str = "back";
        }
        map.put("mode", str);
        com.tencent.mm.plugin.appbrand.jsapi.n0 n0VarT = t(map);
        n0VarT.u(appBrandRuntime.g0());
        n0VarT.m();
    }
}
