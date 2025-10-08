package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public final class ya implements View.OnFocusChangeListener {
    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v16, boolean z16) {
        kotlin.jvm.internal.o.g(v16, "v");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[wishTv-onFocusChange] " + z16, null);
        if (z16) {
            i13.k.f266230a.a(6);
        }
    }
}
