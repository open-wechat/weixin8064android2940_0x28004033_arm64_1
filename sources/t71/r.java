package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class r implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361984d;

    public r(AbstractVideoView abstractVideoView) {
        this.f361984d = abstractVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AbstractVideoView abstractVideoView = this.f361984d;
        boolean zIsPlaying = abstractVideoView.isPlaying();
        int currPosMs = abstractVideoView.getCurrPosMs();
        abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "prepare start checker isplaying[%b] currPosMs[%d]", Boolean.valueOf(zIsPlaying), Integer.valueOf(currPosMs));
        e0 e0Var = abstractVideoView.f78771o;
        if (e0Var == null || currPosMs > 50) {
            return false;
        }
        ((AbstractVideoTextureView) e0Var).k(0.0d);
        return false;
    }
}
