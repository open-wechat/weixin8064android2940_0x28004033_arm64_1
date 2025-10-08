package com.tencent.mm.plugin.account.ui;

import wq4.ym5;

/* loaded from: classes7.dex */
public class dh implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r1 f69489a;

    /* renamed from: b */
    public final /* synthetic */ ShareToFacebookRedirectUI f69490b;

    public dh(ShareToFacebookRedirectUI shareToFacebookRedirectUI, com.tencent.mm.ui.widget.dialog.r1 r1Var) {
        this.f69490b = shareToFacebookRedirectUI;
        this.f69489a = r1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        ShareToFacebookRedirectUI shareToFacebookRedirectUI = this.f69490b;
        shareToFacebookRedirectUI.hideVKB();
        this.f69489a.f198589c.dismiss();
        if (!z16) {
            shareToFacebookRedirectUI.finish();
            return;
        }
        ym5 ym5Var = new ym5();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = " ";
        }
        ym5Var.f415337d = str;
        ym5Var.f415340g = shareToFacebookRedirectUI.f69345e;
        ym5Var.f415341h = shareToFacebookRedirectUI.f69346f;
        ym5Var.f415339f = shareToFacebookRedirectUI.f69348h;
        ym5Var.f415338e = shareToFacebookRedirectUI.f69347g;
        rg0.j1.d().g(new vz0.d0(ym5Var));
        ShareToFacebookRedirectUI shareToFacebookRedirectUI2 = this.f69490b;
        shareToFacebookRedirectUI2.f69350m = tw4.e1.P(shareToFacebookRedirectUI2, "", "", false, false, new ch(this));
    }
}
