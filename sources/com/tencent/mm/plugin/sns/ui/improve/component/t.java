package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f159094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f159095f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f159096g;

    public t(ImproveInputUIC improveInputUIC, View view, int i16, int i17) {
        this.f159093d = improveInputUIC;
        this.f159094e = view;
        this.f159095f = i16;
        this.f159096g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$checkFixScrollUtilMatchViewBottom$1");
        int i16 = this.f159096g - 1;
        SnsMethodCalculate.markStartTimeMs("access$checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        this.f159093d.F3(this.f159094e, this.f159095f, false, i16);
        SnsMethodCalculate.markEndTimeMs("access$checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$checkFixScrollUtilMatchViewBottom$1");
    }
}
