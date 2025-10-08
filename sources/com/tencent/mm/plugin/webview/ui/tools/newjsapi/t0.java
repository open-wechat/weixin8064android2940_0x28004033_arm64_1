package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class t0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176399d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f176400e;

    public t0(gj4.j jVar, gj4.y2 y2Var) {
        this.f176399d = jVar;
        this.f176400e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        u0 u0Var = u0.f176416d;
        af0.c.b("MicroMsg.JsApiGetAccessibilitySecureRiskInfo", "callback result", new Object[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_readmode_enable", Boolean.valueOf(bundle.getBoolean("is_readmode_enable")));
        linkedHashMap.put("is_risk", Boolean.valueOf(bundle.getBoolean("is_risk")));
        gj4.g gVar = this.f176399d.f247399d;
        gj4.y2 y2Var = this.f176400e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", linkedHashMap);
    }
}
