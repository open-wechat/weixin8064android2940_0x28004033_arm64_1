package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class g9 implements vj.w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138309a;

    public g9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138309a = luckyMoneyNewDetailUI;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(iEmojiInfo, "iEmojiInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138309a;
        luckyMoneyNewDetailUI.f137500j2 = 2;
        luckyMoneyNewDetailUI.R6(2, iEmojiInfo.getMd5());
        LuckyMoneyNewDetailUI.d7(luckyMoneyNewDetailUI, null, 1, null);
        onHide();
    }

    @Override // vj.w9
    public void onHide() throws Resources.NotFoundException {
        int i16 = LuckyMoneyNewDetailUI.f137478l3;
        this.f138309a.U6();
    }
}
