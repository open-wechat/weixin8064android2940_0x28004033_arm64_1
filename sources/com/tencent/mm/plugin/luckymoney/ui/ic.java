package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class ic implements vj.w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138403a;

    public ic(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138403a = luckyMoneyNewPrepareUI;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(iEmojiInfo, "iEmojiInfo");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(iEmojiInfo.getMd5());
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138403a;
        luckyMoneyNewPrepareUI.E1 = iEmojiInfoAa;
        luckyMoneyNewPrepareUI.k7(luckyMoneyNewPrepareUI.E1);
        onHide();
    }

    @Override // vj.w9
    public void onHide() throws Resources.NotFoundException {
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138403a;
        h23.j.a(luckyMoneyNewPrepareUI, luckyMoneyNewPrepareUI.A1);
        b bVar = luckyMoneyNewPrepareUI.B1;
        if (bVar != null) {
            bVar.dismiss();
        }
    }
}
