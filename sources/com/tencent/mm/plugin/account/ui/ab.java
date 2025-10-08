package com.tencent.mm.plugin.account.ui;

import android.view.View;

/* loaded from: classes13.dex */
public class ab implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f69410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69411e;

    public ab(MobileInputUI mobileInputUI, boolean[] zArr) {
        this.f69411e = mobileInputUI;
        this.f69410d = zArr;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            this.f69410d[0] = true;
            return;
        }
        int i16 = MobileInputUI.T;
        MobileInputUI mobileInputUI = this.f69411e;
        boolean zO6 = mobileInputUI.O6();
        xc3.r rVar = xc3.r.INSTANCE;
        if (zO6) {
            rVar.W6("ie_reg_eu");
        }
        if (mobileInputUI.N6()) {
            rVar.W6("ie_login");
        }
    }
}
