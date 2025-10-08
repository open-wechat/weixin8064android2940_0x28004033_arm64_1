package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class hg implements vj.w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138356a;

    public hg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138356a = luckyMoneyNewYearSendUI;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
        int i16 = LuckyMoneyNewYearSendUI.f137692z1;
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138356a;
        if (iEmojiInfo == null) {
            luckyMoneyNewYearSendUI.P6(0);
        } else {
            luckyMoneyNewYearSendUI.getClass();
            luckyMoneyNewYearSendUI.R6(iEmojiInfo.getMd5());
        }
        onHide();
    }

    @Override // vj.w9
    public void onHide() throws Resources.NotFoundException {
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138356a;
        h23.j.a(luckyMoneyNewYearSendUI, luckyMoneyNewYearSendUI.Q);
        luckyMoneyNewYearSendUI.R.dismiss();
    }
}
