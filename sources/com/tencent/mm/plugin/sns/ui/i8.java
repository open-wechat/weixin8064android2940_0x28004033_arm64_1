package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f158795d;

    /* renamed from: e */
    public final /* synthetic */ int f158796e;

    /* renamed from: f */
    public final /* synthetic */ Intent f158797f;

    /* renamed from: g */
    public final /* synthetic */ SettingSnsBackgroundUI f158798g;

    public i8(SettingSnsBackgroundUI settingSnsBackgroundUI, int i16, int i17, Intent intent) {
        this.f158798g = settingSnsBackgroundUI;
        this.f158795d = i16;
        this.f158796e = i17;
        this.f158797f = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI$3");
        int i16 = SettingSnsBackgroundUI.f156883i;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        this.f158798g.N6(this.f158795d, this.f158796e, this.f158797f);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI$3");
    }
}
