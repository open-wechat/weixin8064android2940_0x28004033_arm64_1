package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import wq4.nz4;

/* loaded from: classes.dex */
public final class kd implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ PreCheckAffiliateAccountUI f69664d;

    public kd(PreCheckAffiliateAccountUI preCheckAffiliateAccountUI) {
        this.f69664d = preCheckAffiliateAccountUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            Intent intent = new Intent();
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.PrecheckAffiliatedAcctResponse");
            intent.putExtra("rawUrl", ((nz4) fVar).f406159d);
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            oq4.l.n(this.f69664d.getContext(), "webview", ".ui.tools.WebViewUI", intent, 702);
        }
        return 0;
    }
}
