package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSightRecordButton f140514d;

    public e0(MMSightRecordButton mMSightRecordButton) {
        this.f140514d = mMSightRecordButton;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSightRecordButton mMSightRecordButton = this.f140514d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "startTransition, isDown: %s", Boolean.valueOf(mMSightRecordButton.f140405u));
        if (mMSightRecordButton.f140405u) {
            mMSightRecordButton.j(null);
        }
    }
}
