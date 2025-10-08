package com.tencent.mm.plugin.mmsight.ui;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class z implements x {

    /* renamed from: a */
    public final /* synthetic */ x f140654a;

    /* renamed from: b */
    public final /* synthetic */ MMSightRecordButton f140655b;

    public z(MMSightRecordButton mMSightRecordButton, x xVar) {
        this.f140655b = mMSightRecordButton;
        this.f140654a = xVar;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.x
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MMSightRecordButton", "outer, onProgressFinish", new Object[0]);
        MMSightRecordButton mMSightRecordButton = this.f140655b;
        mMSightRecordButton.c();
        mMSightRecordButton.g(new y(this, z16));
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.x
    public void b(ArrayList arrayList) {
        x xVar = this.f140654a;
        if (xVar != null) {
            xVar.b(arrayList);
        }
    }
}
