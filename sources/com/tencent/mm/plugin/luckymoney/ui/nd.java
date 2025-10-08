package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class nd implements com.tencent.mm.feature.emoji.api.q5 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138604a;

    public nd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138604a = luckyMoneyNewReceiveUI;
    }

    @Override // com.tencent.mm.feature.emoji.api.q5
    public final void a(boolean z16, IEmojiInfo iEmojiInfo) {
        com.tencent.mm.sdk.platformtools.x3.h(new md(this.f138604a, iEmojiInfo, z16));
    }
}
