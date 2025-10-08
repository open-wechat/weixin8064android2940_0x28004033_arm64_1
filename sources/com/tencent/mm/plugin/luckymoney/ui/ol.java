package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import com.tencent.mm.plugin.luckymoney.scaledLayout.ScaleLayoutManager;

/* loaded from: classes10.dex */
public class ol extends ScaleLayoutManager {
    public ol(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, Context context, int i16) {
        super(context, i16);
    }

    @Override // com.tencent.mm.plugin.luckymoney.scaledLayout.ViewPagerLayoutManager
    public void f0() {
        this.I -= 31.0f;
    }
}
