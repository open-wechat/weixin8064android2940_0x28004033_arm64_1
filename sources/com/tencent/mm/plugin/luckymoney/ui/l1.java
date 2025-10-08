package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class l1 implements vj.w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138498a;

    public l1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138498a = luckyMoneyDetailUI;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138498a;
        luckyMoneyDetailUI.f137378j2 = 2;
        luckyMoneyDetailUI.R6(2, iEmojiInfo.getMd5());
        luckyMoneyDetailUI.Z6("");
        onHide();
    }

    @Override // vj.w9
    public void onHide() throws Resources.NotFoundException {
        int i16 = LuckyMoneyDetailUI.f137356j3;
        this.f138498a.S6();
    }
}
