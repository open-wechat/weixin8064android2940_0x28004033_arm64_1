package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes.dex */
public class k extends i {
    public static final int CTRL_INDEX = 662;
    public static final String NAME = "onDownloadAppStateChangeForNative";

    public static void z(t8 t8Var) {
        if (i.f74497m.containsKey(t8Var.getAppId())) {
            return;
        }
        i.x(t8Var, new k(t8Var));
    }
}
