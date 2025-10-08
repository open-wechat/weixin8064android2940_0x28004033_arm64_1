package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f159643d;

    public k6(i6 i6Var) {
        this.f159643d = i6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.NewSightWidget$11");
        tw4.u7.makeText(this.f159643d.f159994d, R.string.iil, 0).show();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.NewSightWidget$11");
    }
}
