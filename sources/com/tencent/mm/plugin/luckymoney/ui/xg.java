package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class xg implements vj.w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f139031a;

    public xg(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f139031a = luckyMoneyNewYearSendUIV2;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
        int i16 = LuckyMoneyNewYearSendUIV2.E2;
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f139031a;
        if (iEmojiInfo == null) {
            luckyMoneyNewYearSendUIV2.U6(5);
        } else {
            luckyMoneyNewYearSendUIV2.getClass();
            luckyMoneyNewYearSendUIV2.c7(iEmojiInfo.getMd5());
        }
        onHide();
    }

    @Override // vj.w9
    public void onHide() throws Resources.NotFoundException {
        int i16 = LuckyMoneyNewYearSendUIV2.E2;
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f139031a;
        h23.j.a(luckyMoneyNewYearSendUIV2.getContext(), luckyMoneyNewYearSendUIV2.M1);
        luckyMoneyNewYearSendUIV2.N1.dismiss();
    }
}
