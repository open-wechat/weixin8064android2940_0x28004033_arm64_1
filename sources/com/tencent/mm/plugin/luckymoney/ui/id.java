package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;
import java.util.LinkedList;
import wq4.af0;

/* loaded from: classes10.dex */
public final class id implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138404d;

    public id(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138404d = luckyMoneyNewReceiveUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16;
        int type = n1Var.getType();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((type == 697) && ((z16 = n1Var instanceof du1.b))) {
            du1.b bVar = z16 ? (du1.b) n1Var : null;
            if (i16 == 0 && i17 == 0) {
                wq4.yd ydVarL = bVar != null ? ((du1.h) bVar).L() : null;
                if ((ydVarL != null ? ydVarL.f415114g : null) != null) {
                    LinkedList linkedList = ydVarL.f415114g;
                    if ((linkedList != null ? linkedList.size() : 0) <= 0) {
                        return;
                    }
                    String str2 = ((af0) ydVarL.f415114g.get(0)).f394713d;
                    LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138404d;
                    IEmojiInfo iEmojiInfo = luckyMoneyNewReceiveUI.Y;
                    if (com.tencent.mm.sdk.platformtools.x8.D0(str2, iEmojiInfo != null ? iEmojiInfo.getMd5() : null)) {
                        luckyMoneyNewReceiveUI.W6(false);
                    }
                }
            }
        }
    }
}
