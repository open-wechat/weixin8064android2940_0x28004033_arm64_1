package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class qi implements com.tencent.mm.feature.emoji.api.q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138726a;

    public qi(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        this.f138726a = luckyMoneyNotHookReceiveUI;
    }

    @Override // com.tencent.mm.feature.emoji.api.q5
    public void a(boolean z16, IEmojiInfo iEmojiInfo) {
        com.tencent.mm.sdk.platformtools.x3.h(new hi(this, iEmojiInfo, z16));
    }
}
