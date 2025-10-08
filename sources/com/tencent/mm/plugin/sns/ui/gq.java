package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class gq implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cw3.z f158651a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f158652b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158653c;

    public gq(SnsTimeLineUI snsTimeLineUI, cw3.z zVar, int i16) {
        this.f158653c = snsTimeLineUI;
        this.f158651a = zVar;
        this.f158652b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$23");
        Void r112 = (Void) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$23");
        SnsTimeLineUI snsTimeLineUI = this.f158653c;
        if (SnsTimeLineUI.P6(snsTimeLineUI) != null) {
            SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            snsTimeLineUI.E = false;
            SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsTimeLineUI.P6(snsTimeLineUI).b();
        }
        SnsUIAction snsUIActionE7 = SnsTimeLineUI.e7(snsTimeLineUI);
        cw3.z zVar = this.f158651a;
        snsUIActionE7.f157769s = zVar.i();
        if (zVar.i()) {
            SnsTimeLineUI.e7(snsTimeLineUI).w(zVar.o());
            if (snsTimeLineUI.f157697m2 == 1) {
                SnsTimeLineUI.e7(snsTimeLineUI).x(this.f158652b, zVar.o());
            }
        } else if (zVar.j()) {
            SnsTimeLineUI.U6(snsTimeLineUI).b(((uq) SnsTimeLineUI.Q6(snsTimeLineUI)).getType(), SnsTimeLineUI.R6(snsTimeLineUI), SnsTimeLineUI.S6(snsTimeLineUI), SnsTimeLineUI.T6(snsTimeLineUI), 0);
        }
        SnsUIAction snsUIActionE72 = SnsTimeLineUI.e7(snsTimeLineUI);
        snsUIActionE72.getClass();
        SnsMethodCalculate.markStartTimeMs("resetStoryHeader", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        ie0.a.a("com/tencent/mm/plugin/sns/ui/SnsUIAction", "com/tencent/mm/plugin/sns/ui/SnsUIAction", "resetStoryHeader", "()V", snsUIActionE72);
        if (snsUIActionE72.f157766p != null) {
            SnsMethodCalculate.markStartTimeMs("resetStoryHeader", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            SnsMethodCalculate.markEndTimeMs("resetStoryHeader", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        }
        ie0.a.h(snsUIActionE72, "com/tencent/mm/plugin/sns/ui/SnsUIAction", "com/tencent/mm/plugin/sns/ui/SnsUIAction", "resetStoryHeader", "()V");
        SnsMethodCalculate.markEndTimeMs("resetStoryHeader", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        com.tencent.mm.plugin.sns.model.l4.Nc().j();
        com.tencent.mm.plugin.sns.model.l4.Nc().d(0L);
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$23");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$23");
        return r112;
    }
}
