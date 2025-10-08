package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public class f1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        super(false);
        this.f138253d = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "mEmoji click", null);
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138253d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneyDetailUI.U1)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI", "mEmojiMd5 == null", null);
                return;
            }
            IEmojiInfo iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ga(luckyMoneyDetailUI.U1);
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(luckyMoneyDetailUI.F1, luckyMoneyDetailUI.Q1);
            if (iEmojiInfoGa == null || ((EmojiInfo) iEmojiInfoGa).k()) {
                return;
            }
            vj.u uVar = new vj.u(luckyMoneyDetailUI.U1, iEmojiInfoGa);
            if (i8VarCh != null) {
                String strV0 = i8VarCh.V0();
                if (strV0 == null) {
                    strV0 = "";
                }
                uVar.f383010k = strV0;
                uVar.f383008i = com.tencent.mm.sdk.platformtools.x8.r1(Long.valueOf(i8VarCh.P0()));
                String strJ = i8VarCh.j();
                if (strJ == null) {
                    strJ = "";
                }
                uVar.f383009j = strJ;
                String strV02 = i8VarCh.V0();
                if (strV02 == null) {
                    strV02 = "";
                }
                if (com.tencent.mm.storage.d3.E4(strV02)) {
                    strV02 = nt0.g9.s(i8VarCh.j());
                    if (strV02 == null) {
                        strV02 = "";
                    }
                    String str = luckyMoneyDetailUI.F1;
                    uVar.f383011l = str != null ? str : "";
                }
                uVar.f383007h = strV02;
            }
            uVar.f383171b = true;
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI", "emoticon liteapp service not found", null);
            } else {
                ((com.tencent.mm.feature.emoji.t3) p6Var).aa(luckyMoneyDetailUI, uVar);
            }
        }
    }
}
