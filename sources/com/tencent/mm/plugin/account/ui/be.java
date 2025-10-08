package com.tencent.mm.plugin.account.ui;

import android.graphics.Bitmap;

/* loaded from: classes11.dex */
public class be implements com.tencent.mm.sdk.platformtools.v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69438a;

    public be(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69438a = regByMobileRegAIOUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(null);
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69438a;
        if (!zK0) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(("" + ((Object) regByMobileRegAIOUI.D.getText())).trim())) {
                regByMobileRegAIOUI.D.setText(null);
            }
        }
        if (!eo.i.b()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RegByMobileRegAIOUI", "SDcard is not available", null);
            return false;
        }
        Bitmap bitmap = regByMobileRegAIOUI.F;
        if (bitmap != null && !bitmap.isRecycled() && !regByMobileRegAIOUI.A) {
            regByMobileRegAIOUI.B.setImageBitmap(regByMobileRegAIOUI.F);
            regByMobileRegAIOUI.C.setVisibility(8);
            regByMobileRegAIOUI.A = true;
        }
        return true;
    }

    public String toString() {
        return super.toString() + "|initView2";
    }
}
