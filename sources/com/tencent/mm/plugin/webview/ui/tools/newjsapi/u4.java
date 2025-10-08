package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class u4 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a */
    public final /* synthetic */ gj4.g f176430a;

    /* renamed from: b */
    public final /* synthetic */ v4 f176431b;

    public u4(gj4.g gVar, v4 v4Var) {
        this.f176430a = gVar;
        this.f176431b = v4Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public final void a(boolean z16, boolean z17) {
        v4 v4Var = this.f176431b;
        gj4.g gVar = this.f176430a;
        if (z16 || z17) {
            String str = v4Var.f176446b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("err_desc", "");
            gVar.c(str, "launchAppByScheme:ok", linkedHashMap);
            return;
        }
        String str2 = v4Var.f176446b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("err_desc", "open url fail");
        gVar.c(str2, "launchAppByScheme:fail", linkedHashMap2);
    }
}
