package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class pf implements com.tencent.mm.feature.emoji.api.q5 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138683a;

    public pf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f138683a = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // com.tencent.mm.feature.emoji.api.q5
    public void a(boolean z16, IEmojiInfo iEmojiInfo) {
        com.tencent.mm.sdk.platformtools.x3.h(new hf(this, iEmojiInfo, z16));
    }
}
