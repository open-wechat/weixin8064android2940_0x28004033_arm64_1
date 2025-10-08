package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class tq implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.sns.statistics.a f160660a;

    public tq(uq uqVar, com.tencent.mm.plugin.sns.statistics.a aVar) {
        this.f160660a = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35$2");
        Void r112 = (Void) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35$2");
        com.tencent.mm.plugin.sns.statistics.a aVar = this.f160660a;
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("sendCaptureInfo", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
            tv0.w.d(501).f367141d = aVar.f155075a;
            List<com.tencent.mm.plugin.sns.statistics.b> list = aVar.f155076b;
            if (list != null) {
                for (com.tencent.mm.plugin.sns.statistics.b bVar : list) {
                    tv0.w.d(502).f367141d = aVar.f155075a;
                    String str = bVar.f155078a;
                    if (bVar.f155080c != 0) {
                        tv0.w.d(503).f367141d = aVar.f155075a;
                    }
                    if (bVar.f155079b != 0) {
                        tv0.w.d(504).f367141d = aVar.f155075a;
                    }
                }
            }
            tv0.w.d(506).f367141d = aVar.f155075a;
            SnsMethodCalculate.markEndTimeMs("sendCaptureInfo", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
        }
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35$2");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35$2");
        return r112;
    }
}
