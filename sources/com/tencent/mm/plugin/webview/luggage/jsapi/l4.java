package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class l4 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f172350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f172352f;

    public l4(j4 j4Var, q5 q5Var, String str, MMActivity mMActivity) {
        this.f172350d = q5Var;
        this.f172351e = str;
        this.f172352f = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        boolean z16;
        if (i16 == 2) {
            q5 q5Var = this.f172350d;
            if (i17 == -1) {
                q5Var.a(null, null);
                z16 = true;
            } else {
                z16 = false;
            }
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 3, z16 ? 48 : 56, 0, this.f172351e);
            this.f172352f.mmSetOnActivityResultCallback(null);
            q5Var.a("cancel", null);
        }
    }
}
