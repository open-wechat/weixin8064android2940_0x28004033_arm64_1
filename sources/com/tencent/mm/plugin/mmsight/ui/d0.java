package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSightRecordButton f140510d;

    public d0(MMSightRecordButton mMSightRecordButton) {
        this.f140510d = mMSightRecordButton;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSightRecordButton mMSightRecordButton = this.f140510d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "on Long Press, isDispatchSimpleTap: %s, isDispatchLongPress: %s", Boolean.valueOf(mMSightRecordButton.f140397m), Boolean.valueOf(mMSightRecordButton.f140398n));
        if (mMSightRecordButton.f140397m) {
            return;
        }
        mMSightRecordButton.f140398n = true;
        h0 h0Var = mMSightRecordButton.f140410z;
        if (h0Var != null) {
            h0Var.a();
        }
    }
}
