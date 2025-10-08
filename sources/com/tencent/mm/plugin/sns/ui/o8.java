package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.events.SightSendResultEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o8 implements y45.e1 {

    /* renamed from: a */
    public final /* synthetic */ SightUploadUI f160108a;

    public o8(SightUploadUI sightUploadUI) {
        this.f160108a = sightUploadUI;
    }

    @Override // y45.e1
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onBack", "com.tencent.mm.plugin.sns.ui.SightUploadUI$2");
        SightUploadUI sightUploadUI = this.f160108a;
        sightUploadUI.hideVKB();
        SightSendResultEvent sightSendResultEvent = new SightSendResultEvent();
        dl.ru ruVar = sightSendResultEvent.f52125g;
        ruVar.f214020a = 0;
        ruVar.f214021b = false;
        sightSendResultEvent.e();
        sightUploadUI.finish();
        SnsMethodCalculate.markEndTimeMs("onBack", "com.tencent.mm.plugin.sns.ui.SightUploadUI$2");
    }
}
