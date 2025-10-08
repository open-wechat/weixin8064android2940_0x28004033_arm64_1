package com.tencent.mm.plugin.recharge.ui;

import com.tencent.mm.plugin.recharge.ui.form.MallFormView;

/* loaded from: classes13.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PhoneRechargeUI f145940d;

    public f0(PhoneRechargeUI phoneRechargeUI) {
        this.f145940d = phoneRechargeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallFormView mallFormView = this.f145940d.f145888h;
        if (mallFormView.L) {
            mallFormView.getContentEditText().clearFocus();
        } else {
            mallFormView.L = true;
        }
    }
}
