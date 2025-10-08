package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public final class m implements b2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImproveMMSightRecordButton f140568a;

    public m(ImproveMMSightRecordButton improveMMSightRecordButton) {
        this.f140568a = improveMMSightRecordButton;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.b2
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "onProgressFinish >> progress is reach maxProgress", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImproveMMSightRecordButton improveMMSightRecordButton = this.f140568a;
        improveMMSightRecordButton.H = jCurrentTimeMillis;
        if (!(improveMMSightRecordButton.f140359u && jCurrentTimeMillis - improveMMSightRecordButton.G >= 1500)) {
            improveMMSightRecordButton.d(new l(improveMMSightRecordButton, z16));
            return;
        }
        improveMMSightRecordButton.f();
        b2 b2Var = improveMMSightRecordButton.F;
        if (b2Var != null) {
            b2Var.a(z16);
        }
    }
}
