package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a6 implements qa0.u {

    /* renamed from: a */
    public final /* synthetic */ b6 f157993a;

    public a6(b6 b6Var) {
        this.f157993a = b6Var;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget$initThumbData$1");
        if (z16) {
            b6.o(this.f157993a, str);
        }
        SnsMethodCalculate.markEndTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget$initThumbData$1");
    }
}
