package com.tencent.mm.ui.tools;

/* loaded from: classes3.dex */
public class ib implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197173d;

    public ib(ShowVideoUI showVideoUI) {
        this.f197173d = showVideoUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        ShowVideoUI showVideoUI = this.f197173d;
        showVideoUI.A.start();
        showVideoUI.O6();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        ShowVideoUI showVideoUI = this.f197173d;
        showVideoUI.A.start();
        showVideoUI.O6();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
