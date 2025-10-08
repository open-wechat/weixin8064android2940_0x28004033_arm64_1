package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import java.util.ArrayList;
import wq4.le3;

/* loaded from: classes10.dex */
public class ul implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f138894a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138895b;

    public ul(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, boolean z16) {
        this.f138895b = luckyMoneyPickEnvelopeUI;
        this.f138894a = z16;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        le3 le3Var = (le3) obj;
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138895b;
        Dialog dialog = luckyMoneyPickEnvelopeUI.C;
        if (dialog != null && dialog.isShowing()) {
            luckyMoneyPickEnvelopeUI.C.dismiss();
        }
        luckyMoneyPickEnvelopeUI.f137881z = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do get show source net callback", null);
        if (le3Var == null) {
            com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyPickEnvelopeUI.getContext(), "");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "retcode: %s", Integer.valueOf(le3Var.f403999d));
        if (le3Var.f403999d != 0) {
            com.tencent.mm.wallet_core.ui.r1.N(le3Var.f404000e);
            return;
        }
        luckyMoneyPickEnvelopeUI.A = le3Var.f404003h;
        luckyMoneyPickEnvelopeUI.B = le3Var.f404002g;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_LAST_RECEIVE_TIMESTAMP_LONG_SYNC, Long.valueOf(le3Var.f404007o));
        boolean z16 = this.f138894a;
        if (z16) {
            ((ArrayList) luckyMoneyPickEnvelopeUI.f137874u).clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "updateByResp use netscene, hasMore: %s, pagedata: %s", Integer.valueOf(luckyMoneyPickEnvelopeUI.A), luckyMoneyPickEnvelopeUI.B);
        luckyMoneyPickEnvelopeUI.g7(le3Var, z16);
        if (z16) {
            luckyMoneyPickEnvelopeUI.f137863m.post(new rk(luckyMoneyPickEnvelopeUI));
            luckyMoneyPickEnvelopeUI.c7();
        }
    }
}
