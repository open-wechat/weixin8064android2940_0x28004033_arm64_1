package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final /* synthetic */ class rv$$a implements com.tencent.mm.ui.widget.dialog.x0 {
    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("lambda$selectImageOrVideo$0", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "BottomSheet click cancel", null);
        kx3.b.f294493a.a(false, 0, 2);
        SnsMethodCalculate.markEndTimeMs("lambda$selectImageOrVideo$0", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
    }
}
