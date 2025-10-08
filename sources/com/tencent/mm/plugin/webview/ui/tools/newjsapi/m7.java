package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public final class m7 implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176233d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f176234e;

    public m7(gj4.j jVar, gj4.y2 y2Var) {
        this.f176233d = jVar;
        this.f176234e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (n7.f176265e == i16) {
            gj4.j jVar = this.f176233d;
            gj4.y2 y2Var = this.f176234e;
            if (i17 == -1) {
                n7 n7Var = n7.f176264d;
                af0.c.b("MicroMsg.JsApiOpenHKOfflinePayView", "goto hkoffline pay finish", new Object[0]);
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
                return;
            }
            n7 n7Var2 = n7.f176264d;
            af0.c.b("MicroMsg.JsApiOpenHKOfflinePayView", "check pay jspi fail", new Object[0]);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
    }
}
