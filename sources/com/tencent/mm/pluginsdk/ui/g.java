package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes4.dex */
public class g implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180409d;

    public g(AbstractVideoView abstractVideoView) {
        this.f180409d = abstractVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AbstractVideoView abstractVideoView = this.f180409d;
        if (abstractVideoView.C <= 0) {
            return false;
        }
        if (!abstractVideoView.isPlaying()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(abstractVideoView.f179440e, "%s reset error count ", abstractVideoView.N());
        abstractVideoView.C = 0;
        abstractVideoView.F(600L, abstractVideoView.getReportIdkey() + 91, 1L, false);
        return false;
    }
}
