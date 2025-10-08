package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;
import wq4.af0;

/* loaded from: classes10.dex */
public final class o7 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138627d;

    public o7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138627d = luckyMoneyNewDetailUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int type = n1Var.getType();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((type == 697) && (n1Var instanceof du1.b)) {
            du1.b bVar = (du1.b) n1Var;
            if (i16 == 0 && i17 == 0) {
                wq4.yd ydVarL = ((du1.h) bVar).L();
                if ((ydVarL != null ? ydVarL.f415114g : null) == null || ydVarL.f415114g.size() <= 0) {
                    return;
                }
                String str2 = ((af0) ydVarL.f415114g.get(0)).f394713d;
                LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138627d;
                IEmojiInfo iEmojiInfo = luckyMoneyNewDetailUI.T1;
                if (com.tencent.mm.sdk.platformtools.x8.D0(str2, iEmojiInfo != null ? iEmojiInfo.getMd5() : null)) {
                    luckyMoneyNewDetailUI.g7(false);
                }
            }
        }
    }
}
