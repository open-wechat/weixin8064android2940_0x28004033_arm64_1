package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes4.dex */
public class f implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180402d;

    public f(AbstractVideoView abstractVideoView) {
        this.f180402d = abstractVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AbstractVideoView abstractVideoView = this.f180402d;
        boolean zIsPlaying = abstractVideoView.isPlaying();
        int currPosMs = abstractVideoView.getCurrPosMs();
        com.tencent.mm.sdk.platformtools.m2.j(abstractVideoView.f179440e, "%s prepare start checker isplaying[%b] currPosMs[%d]", abstractVideoView.N(), Boolean.valueOf(zIsPlaying), Integer.valueOf(currPosMs));
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = abstractVideoView.f179449q;
        if (w3Var == null || currPosMs > 50) {
            return false;
        }
        w3Var.f(0.0d);
        return false;
    }
}
