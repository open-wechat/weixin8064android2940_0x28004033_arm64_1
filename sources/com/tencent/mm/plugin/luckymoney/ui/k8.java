package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class k8 implements com.tencent.mm.feature.emoji.api.q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138477a;

    public k8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138477a = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.feature.emoji.api.q5
    public final void a(boolean z16, IEmojiInfo iEmojiInfo) {
        com.tencent.mm.sdk.platformtools.x3.h(new j8(iEmojiInfo, this.f138477a, z16));
    }
}
