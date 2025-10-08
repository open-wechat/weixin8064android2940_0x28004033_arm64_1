package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final /* synthetic */ class l4$$a implements com.tencent.mm.ui.widget.dialog.t1 {
    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("lambda$handleSnsDBDamage$0", "com.tencent.mm.plugin.sns.model.SnsCore");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "[negativeClick]:click cancel", null);
        SnsMethodCalculate.markEndTimeMs("lambda$handleSnsDBDamage$0", "com.tencent.mm.plugin.sns.model.SnsCore");
    }
}
