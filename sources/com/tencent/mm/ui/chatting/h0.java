package com.tencent.mm.ui.chatting;

/* loaded from: classes13.dex */
public class h0 implements com.tencent.mm.modelbase.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f189577d;

    public h0(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f189577d = appAttachNewDownloadUI;
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        float f16 = j17 == 0 ? 0.0f : (j16 * 100.0f) / j17;
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f189577d;
        if (j16 < j17 && appAttachNewDownloadUI.f186470g.getVisibility() != 0) {
            appAttachNewDownloadUI.v7(true);
        }
        appAttachNewDownloadUI.f186470g.setProgress((int) f16);
    }
}
