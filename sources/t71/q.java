package t71;

import c71.h1;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class q implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361983d;

    public q(AbstractVideoView abstractVideoView) {
        this.f361983d = abstractVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AbstractVideoView abstractVideoView = this.f361983d;
        if (!abstractVideoView.isPlaying()) {
            return false;
        }
        if (abstractVideoView.f78772p) {
            h1 h1Var = abstractVideoView.f78773q;
            if (h1Var != null) {
                h1Var.k(abstractVideoView.getSessionId(), abstractVideoView.getMediaId());
            }
            abstractVideoView.f78772p = false;
        }
        abstractVideoView.r(abstractVideoView.getCurrPosSec());
        abstractVideoView.s(abstractVideoView.isPlaying());
        abstractVideoView.getClass();
        return true;
    }
}
