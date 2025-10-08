package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f158969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f158970e;

    public c1(View view, ImproveMainUIC improveMainUIC) {
        this.f158969d = view;
        this.f158970e = improveMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onResume$$inlined$doOnPreDraw$1");
        ImproveMainUIC improveMainUIC = this.f158970e;
        if (x8.U0(improveMainUIC.getContext())) {
            m2.j("MicroMsg.Improve.MainUIC", "onResume doOnPreDraw onScrollStateChanged", null);
            ImproveMainUIC.E3(improveMainUIC, improveMainUIC.getRecycleView(), 0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onResume$$inlined$doOnPreDraw$1");
    }
}
