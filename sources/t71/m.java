package t71;

import c71.h1;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class m implements m71.n {

    /* renamed from: a */
    public final /* synthetic */ AbstractVideoTextureView f361978a;

    public m(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361978a = abstractVideoTextureView;
    }

    @Override // m71.n
    public void a(m71.e eVar) {
        Integer numValueOf = Integer.valueOf(eVar != null ? eVar.getCurrentPosition() : -1);
        AbstractVideoTextureView abstractVideoTextureView = this.f361978a;
        abstractVideoTextureView.e("video seek complete curPos[%d] mStartWhenPrepared[%b] pauseWhenUpdated[%b]", numValueOf, Boolean.valueOf(abstractVideoTextureView.f78750n), Boolean.valueOf(abstractVideoTextureView.I));
        if (!abstractVideoTextureView.f78750n) {
            abstractVideoTextureView.i();
        } else if (abstractVideoTextureView.I) {
            return;
        } else {
            abstractVideoTextureView.l();
        }
        b0 b0Var = abstractVideoTextureView.f78753q;
        if (b0Var != null) {
            boolean z16 = abstractVideoTextureView.f78750n;
            AbstractVideoView abstractVideoView = (AbstractVideoView) b0Var;
            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "on seek complete startPlay[%b]", Boolean.valueOf(z16));
            e0 e0Var = abstractVideoView.f78771o;
            if (e0Var != null) {
                e0Var.setOneTimeVideoTextureUpdateCallback(abstractVideoView);
            }
            abstractVideoView.h();
            abstractVideoView.s(z16);
            abstractVideoView.r(abstractVideoView.getCurrPosSec());
            if (z16) {
                abstractVideoView.p(false);
                abstractVideoView.f78772p = false;
                h1 h1Var = abstractVideoView.f78773q;
                if (h1Var != null) {
                    h1Var.k(abstractVideoView.getSessionId(), abstractVideoView.getMediaId());
                }
            }
        }
        abstractVideoTextureView.G = 0L;
    }
}
