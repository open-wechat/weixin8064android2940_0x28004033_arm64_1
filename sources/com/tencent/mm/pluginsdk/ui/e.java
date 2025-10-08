package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes4.dex */
public class e implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180373d;

    public e(AbstractVideoView abstractVideoView) {
        this.f180373d = abstractVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AbstractVideoView abstractVideoView = this.f180373d;
        if (!abstractVideoView.isPlaying()) {
            return false;
        }
        if (abstractVideoView.f179451s) {
            h1 h1Var = abstractVideoView.f179452t;
            if (h1Var != null) {
                h1Var.k(abstractVideoView.getSessionId(), abstractVideoView.getMediaId());
            }
            abstractVideoView.f179451s = false;
        }
        abstractVideoView.W(abstractVideoView.getCurrPosSec());
        abstractVideoView.X(abstractVideoView.isPlaying());
        if (abstractVideoView.P()) {
            return abstractVideoView.s();
        }
        return true;
    }
}
