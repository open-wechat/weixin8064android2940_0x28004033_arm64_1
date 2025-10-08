package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f159090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f159091f;

    public s(ImproveInputUIC improveInputUIC, View view, int i16) {
        this.f159089d = improveInputUIC;
        this.f159090e = view;
        this.f159091f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$checkFeedRelocate$1$1");
        SnsMethodCalculate.markStartTimeMs("checkFixScrollUtilMatchViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        this.f159089d.F3(this.f159090e, this.f159091f, true, 5);
        SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$checkFeedRelocate$1$1");
    }
}
