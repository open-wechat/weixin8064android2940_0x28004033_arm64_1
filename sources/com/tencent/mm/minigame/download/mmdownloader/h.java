package com.tencent.mm.minigame.download.mmdownloader;

import com.tencent.mm.plugin.appbrand.jsapi.appdownload.i;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class h extends i {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "onWVAPkgDownloadStateChange";

    public static void z(t8 t8Var) {
        if (i.f74497m.containsKey(t8Var.getAppId())) {
            return;
        }
        m2.j(NAME, "listen -> " + t8Var.getAppId(), null);
        i.x(t8Var, new h(t8Var));
    }
}
