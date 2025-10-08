package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.widget.TextView;
import wq4.le3;

/* loaded from: classes10.dex */
public final class xb implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f139016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f139017b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f139018c;

    public xb(Dialog dialog, LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI, boolean z16) {
        this.f139016a = dialog;
        this.f139017b = luckyMoneyNewPrepareUI;
        this.f139018c = z16;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        le3 le3Var = (le3) obj;
        Dialog dialog = this.f139016a;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f139017b;
        if (le3Var == null) {
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[openLocalEnvelopeLayout] netCallback failed", null);
            com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyNewPrepareUI.getContext(), "");
            return;
        }
        String str2 = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[openLocalEnvelopeLayout] netCallback retcode: %s", Integer.valueOf(le3Var.f403999d));
        if (le3Var.f403999d != 0) {
            com.tencent.mm.wallet_core.ui.r1.N(le3Var.f404000e);
            return;
        }
        try {
            LuckyMoneyNewPrepareUI.M6(luckyMoneyNewPrepareUI, le3Var.toByteArray(), true, this.f139018c);
        } catch (Exception e16) {
            String str3 = LuckyMoneyNewPrepareUI.f137548r2;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyNewPrepareUI", e16, "", new Object[0]);
        }
        TextView textView = luckyMoneyNewPrepareUI.H;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a.g().j(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_STRING_SYNC, com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_HOME_STRING_SYNC);
    }
}
