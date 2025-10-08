package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o4 implements n9 {
    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void c(String workTagId, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.GlobalSightExportProgressManager$2");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        p4.a().put(workTagId, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.GlobalSightExportProgressManager$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void d(int i16, sr4.a aVar, String workTagId) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.GlobalSightExportProgressManager$2");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        p4.a().put(workTagId, 100);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalSightExportProgressManager", "SightWidgetTemplateBackgroundVideoHandler finish:".concat(workTagId), null);
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.GlobalSightExportProgressManager$2");
    }
}
