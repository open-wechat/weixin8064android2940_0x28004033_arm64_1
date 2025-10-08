package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsWsFoldInputUIC f158956d;

    /* renamed from: e */
    public final /* synthetic */ View f158957e;

    /* renamed from: f */
    public final /* synthetic */ int f158958f;

    /* renamed from: g */
    public final /* synthetic */ int f158959g;

    public a2(SnsWsFoldInputUIC snsWsFoldInputUIC, View view, int i16, int i17) {
        this.f158956d = snsWsFoldInputUIC;
        this.f158957e = view;
        this.f158958f = i16;
        this.f158959g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$checkFixScrollUtilMatchViewBottom$1");
        int i16 = this.f158959g - 1;
        SnsMethodCalculate.markStartTimeMs("access$checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        this.f158956d.G3(this.f158957e, this.f158958f, false, i16);
        SnsMethodCalculate.markEndTimeMs("access$checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$checkFixScrollUtilMatchViewBottom$1");
    }
}
