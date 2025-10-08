package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes.dex */
public class j extends i {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "onDownloadAppStateChange";

    public static void z(t8 t8Var) {
        if (i.f74497m.containsKey(t8Var.getAppId())) {
            return;
        }
        i.x(t8Var, new j(t8Var));
    }
}
