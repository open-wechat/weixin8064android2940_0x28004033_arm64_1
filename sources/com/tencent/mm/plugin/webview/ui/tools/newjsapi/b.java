package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.stubs.logger.Log;

/* loaded from: classes.dex */
public final class b implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175883d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f175884e;

    public b(gj4.j jVar, gj4.y2 y2Var) {
        this.f175883d = jVar;
        this.f175884e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (c.f175904e == i16) {
            gj4.j jVar = this.f175883d;
            gj4.y2 y2Var = this.f175884e;
            if (i17 != -1) {
                Log.i("MicroMsg.JSApiRequestHKCashier", "check pay jspi fail");
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
                return;
            }
            Log.i("MicroMsg.JSApiRequestHKCashier", "request hk cashier finish");
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
            Context context = jVar.f247396a;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
