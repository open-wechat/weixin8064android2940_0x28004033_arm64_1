package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class ne implements com.tencent.mm.feature.emoji.api.q5 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUI f138605a;

    public ne(LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI) {
        this.f138605a = luckyMoneyNewYearReceiveUI;
    }

    @Override // com.tencent.mm.feature.emoji.api.q5
    public void a(boolean z16, IEmojiInfo iEmojiInfo) {
        com.tencent.mm.sdk.platformtools.x3.h(new le(this, iEmojiInfo, z16));
    }
}
