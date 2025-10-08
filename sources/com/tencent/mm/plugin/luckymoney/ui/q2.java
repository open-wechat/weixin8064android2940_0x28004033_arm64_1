package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class q2 implements com.tencent.mm.feature.emoji.api.q5 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyDetailUI f138701a;

    public q2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138701a = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.feature.emoji.api.q5
    public void a(boolean z16, IEmojiInfo iEmojiInfo) {
        com.tencent.mm.sdk.platformtools.x3.h(new d2(this, iEmojiInfo, z16));
    }
}
