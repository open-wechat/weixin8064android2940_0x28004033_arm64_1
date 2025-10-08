package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class x implements v9 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131352d;

    /* renamed from: e */
    public final /* synthetic */ Context f131353e;

    public x(y yVar, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, Context context) {
        this.f131352d = q5Var;
        this.f131353e = context;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1137) {
            com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131352d;
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("ret_info");
                if ("0".equals(stringExtra)) {
                    q5Var.a(null, null);
                } else {
                    q5Var.a(stringExtra, null);
                }
            } else {
                q5Var.a("cancel", null);
            }
            ((MMActivity) this.f131353e).mmSetOnActivityResultCallback(null);
        }
    }
}
