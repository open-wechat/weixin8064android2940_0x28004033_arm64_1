package com.tencent.mm.plugin.appbrand.page;

import com.tencent.xwebsdk.BuildConfig;
import org.chromium.base.BaseSwitches;

/* loaded from: classes8.dex */
public final class jb {
    public jb(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        String strJ = ym5.l.j(new String[]{appId, BaseSwitches.V + i16}, '-');
        kotlin.jvm.internal.o.f(strJ, "join(...)");
        return strJ;
    }

    public final String b(int i16) {
        String strJ = ym5.l.j(new String[]{BuildConfig.INSTALL_TYPE, BaseSwitches.V + i16}, '-');
        kotlin.jvm.internal.o.f(strJ, "join(...)");
        return strJ;
    }

    public final String c() {
        String str = lb.f81745d + "page_scripts";
        com.tencent.mm.vfs.w6.v(str);
        return str;
    }
}
