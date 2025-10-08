package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldInputUIC f159161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f159162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f159163f;

    public z1(SnsWsFoldInputUIC snsWsFoldInputUIC, View view, int i16) {
        this.f159161d = snsWsFoldInputUIC;
        this.f159162e = view;
        this.f159163f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$checkFeedRelocate$1$1");
        SnsMethodCalculate.markStartTimeMs("checkFixScrollUtilMatchViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        this.f159161d.G3(this.f159162e, this.f159163f, true, 5);
        SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$checkFeedRelocate$1$1");
    }
}
