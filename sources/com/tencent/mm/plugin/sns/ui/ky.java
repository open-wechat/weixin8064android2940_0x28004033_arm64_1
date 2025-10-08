package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ky implements qa0.u {

    /* renamed from: a */
    public final /* synthetic */ my f159683a;

    public ky(my myVar) {
        this.f159683a = myVar;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.TingMusicWidget$2");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        my myVar = this.f159683a;
        boolean z17 = myVar.f159988y;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        if (z17) {
            SnsMethodCalculate.markEndTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.TingMusicWidget$2");
            return;
        }
        if (z16) {
            my.o(myVar, str);
        }
        SnsMethodCalculate.markEndTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.TingMusicWidget$2");
    }
}
