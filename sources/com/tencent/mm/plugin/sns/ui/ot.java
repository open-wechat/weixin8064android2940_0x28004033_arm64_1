package com.tencent.mm.plugin.sns.ui;

import android.util.DisplayMetrics;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ot implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160155d;

    public ot(SnsUIAction snsUIAction) {
        this.f160155d = snsUIAction;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$1");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        SnsUIAction.a(this.f160155d).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        com.tencent.mm.plugin.sns.model.l4.mc().P3(displayMetrics.widthPixels, displayMetrics.heightPixels);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$1");
    }
}
