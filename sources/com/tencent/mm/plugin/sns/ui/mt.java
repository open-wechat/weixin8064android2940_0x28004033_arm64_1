package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mt implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsUIAction f159953d;

    public mt(SnsUIAction snsUIAction) {
        this.f159953d = snsUIAction;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$14");
        lt ltVar = new lt(this);
        SnsHeader snsHeader = this.f159953d.f157766p;
        if (snsHeader != null) {
            snsHeader.setOnDragListener(ltVar);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$14");
    }
}
