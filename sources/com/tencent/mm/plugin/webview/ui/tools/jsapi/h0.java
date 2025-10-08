package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class h0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175038e;

    public h0(gj4.j jVar, gj4.y2 y2Var) {
        this.f175037d = jVar;
        this.f175038e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetRedPacketDone", "on select envelope result: " + i17, null);
        if (i16 == 207) {
            gj4.j jVar = this.f175037d;
            gj4.y2 y2Var = this.f175038e;
            if (i17 == -1) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok confirm", null);
                return;
            }
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok cancel", null);
        }
    }
}
