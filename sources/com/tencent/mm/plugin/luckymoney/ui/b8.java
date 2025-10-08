package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public final class b8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        super(false);
        this.f138103d = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "mEmoji click", null);
        if (rg0.j1.u().l()) {
            LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138103d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneyNewDetailUI.U1)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUI", "mEmojiMd5 == null", null);
                return;
            }
            IEmojiInfo iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ga(luckyMoneyNewDetailUI.U1);
            com.tencent.mm.storage.i8 i8VarN = sn0.g0.U0.n(luckyMoneyNewDetailUI.F1, luckyMoneyNewDetailUI.Q1);
            if (iEmojiInfoGa == null || ((EmojiInfo) iEmojiInfoGa).k()) {
                return;
            }
            String str = luckyMoneyNewDetailUI.U1;
            if (str == null) {
                str = "";
            }
            vj.u uVar = new vj.u(str, iEmojiInfoGa);
            if (i8VarN != null) {
                String strV0 = i8VarN.V0();
                if (strV0 == null) {
                    strV0 = "";
                }
                uVar.f383010k = strV0;
                uVar.f383008i = com.tencent.mm.sdk.platformtools.x8.r1(Long.valueOf(i8VarN.P0()));
                String strJ = i8VarN.j();
                if (strJ == null) {
                    strJ = "";
                }
                uVar.f383009j = strJ;
                String strV02 = i8VarN.V0();
                if (strV02 == null) {
                    strV02 = "";
                }
                if (com.tencent.mm.storage.d3.E4(strV02)) {
                    strV02 = nt0.g9.s(i8VarN.j());
                    if (strV02 == null) {
                        strV02 = "";
                    }
                    String str2 = luckyMoneyNewDetailUI.F1;
                    uVar.f383011l = str2 != null ? str2 : "";
                }
                uVar.f383007h = strV02;
            }
            uVar.f383171b = true;
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUI", "emoticon liteapp service not found", null);
            } else {
                ((com.tencent.mm.feature.emoji.t3) p6Var).aa(luckyMoneyNewDetailUI, uVar);
            }
        }
    }
}
