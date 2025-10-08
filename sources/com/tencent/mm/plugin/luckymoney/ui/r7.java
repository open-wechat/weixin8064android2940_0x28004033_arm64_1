package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r7 implements com.tencent.mm.plugin.wallet.balance.model.lqt.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f138744a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138745b;

    public r7(Dialog dialog, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138744a = dialog;
        this.f138745b = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.plugin.wallet.balance.model.lqt.c1
    public final void call(Object obj) {
        String string;
        Dialog dialog = this.f138744a;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[fetchLqtDetail] interrupt-failed: %s", obj);
        if (obj != null) {
            boolean z16 = obj instanceof String;
            LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138745b;
            if (z16) {
                string = obj.toString();
            } else {
                string = luckyMoneyNewDetailUI.getString(R.string.kpu);
                kotlin.jvm.internal.o.d(string);
            }
            co.a.makeText(luckyMoneyNewDetailUI.getContext(), string, 1).show();
        }
    }
}
