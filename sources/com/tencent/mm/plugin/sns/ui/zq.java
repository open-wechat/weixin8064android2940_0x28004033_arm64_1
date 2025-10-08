package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class zq implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f161834d;

    /* renamed from: e */
    public final /* synthetic */ mr f161835e;

    public zq(mr mrVar, int i16) {
        this.f161835e = mrVar;
        this.f161834d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$4$1");
        mr mrVar = this.f161835e;
        SnsTimeLineUI.e7(mrVar.f159950a).getSnsListView().setSelectionFromTop(SnsTimeLineUI.e7(mrVar.f159950a).getSnsListView().getHeaderViewsCount(), this.f161834d + com.tencent.mm.ui.lk.a(mrVar.f159950a.getContext(), 44));
        com.tencent.mm.plugin.sns.model.l4.Nc().f154311s = false;
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$4$1");
    }
}
