package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mapsdk.internal.rv;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public class lc extends x61.r0 {
    @Override // x61.r0
    public void C(l lVar, String str) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        String appId = t8Var.getAppId();
        com.tencent.mm.plugin.appbrand.page.g3 g3VarD0 = t8Var.getRuntime().d0();
        if (g3VarD0 == null || g3VarD0.getCurrentPage() == null) {
            return;
        }
        new JsApiSetClipboardDataWC$ReportClipBoardTask(appId, g3VarD0.getCurrentPage().getCurrentUrl(), str.getBytes(Charset.forName(rv.f32703b)).length).d();
    }
}
