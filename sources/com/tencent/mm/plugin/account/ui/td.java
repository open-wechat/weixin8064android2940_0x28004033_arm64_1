package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class td implements rt.i0 {

    /* renamed from: d */
    public final /* synthetic */ String f69844d;

    /* renamed from: e */
    public final /* synthetic */ RegAffiliateAccountUI f69845e;

    public td(RegAffiliateAccountUI regAffiliateAccountUI, String str) {
        this.f69845e = regAffiliateAccountUI;
        this.f69844d = str;
    }

    @Override // rt.i0
    public void X(String str, String str2) {
        RegAffiliateAccountUI regAffiliateAccountUI = this.f69845e;
        regAffiliateAccountUI.f69254t = str;
        regAffiliateAccountUI.f69255u = str2;
        regAffiliateAccountUI.findViewById(R.id.mnr).post(new sd(this));
    }

    @Override // rt.i0
    public void j(int i16, int i17, String str) {
        com.tencent.mm.vfs.w6.h(vj0.b.j() + "temp.avatar");
        RegAffiliateAccountUI regAffiliateAccountUI = this.f69845e;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = regAffiliateAccountUI.f69249o;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        regAffiliateAccountUI.f69249o.dismiss();
    }
}
