package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.events.SightSendResultEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q8 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r8 f160347a;

    public q8(r8 r8Var) {
        this.f160347a = r8Var;
    }

    @Override // tw4.c1
    public void l(int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$4$1");
        if (i16 == 0) {
            SightSendResultEvent sightSendResultEvent = new SightSendResultEvent();
            dl.ru ruVar = sightSendResultEvent.f52125g;
            ruVar.f214020a = 0;
            ruVar.getClass();
            ruVar.f214021b = true;
            sightSendResultEvent.e();
            r8 r8Var = this.f160347a;
            r8Var.f160447d.hideVKB();
            r8Var.f160447d.finish();
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$4$1");
    }
}
