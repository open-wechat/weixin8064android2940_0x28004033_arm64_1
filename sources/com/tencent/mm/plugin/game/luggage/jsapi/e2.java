package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class e2 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ Context f131213d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131214e;

    public e2(f2 f2Var, Context context, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131213d = context;
        this.f131214e = q5Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 3345) {
            ((MMActivity) this.f131213d).mmSetOnActivityResultCallback(null);
            this.f131214e.a(null, null);
        }
    }
}
