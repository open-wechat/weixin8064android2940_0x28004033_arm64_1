package com.tencent.mm.plugin.appbrand.launching.teenmode;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l44.a0;

/* loaded from: classes6.dex */
public abstract class m {
    public static final boolean a(AppBrandInitConfigWC config, Integer num, String str, int i16) {
        boolean zIsTeenMode;
        o.g(config, "config");
        if (config.f28816z == 7 || config.U1 || !(zIsTeenMode = ((a0) n0.c(a0.class)).isTeenMode())) {
            return true;
        }
        int iOb = ((a0) n0.c(a0.class)).Ob();
        m2.j("MicroMsg.AppBrandTeenModeUtils", "canLaunchAppBrand isTeenMode: %b, miniProgramOption: %d, serviceType: %d, isPluginApp: %b", Boolean.valueOf(zIsTeenMode), Integer.valueOf(iOb), Integer.valueOf(config.f28816z), Boolean.valueOf(config.U1));
        if (iOb != 0) {
            return iOb != 2;
        }
        y5 y5Var = (y5) n0.c(y5.class);
        if (str == null) {
            str = "";
        }
        return y5Var.Z1(str, i16);
    }
}
