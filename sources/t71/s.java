package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class s implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361985d;

    public s(AbstractVideoView abstractVideoView) {
        this.f361985d = abstractVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AbstractVideoView abstractVideoView = this.f361985d;
        if (abstractVideoView.f78778v <= 0) {
            return false;
        }
        if (!abstractVideoView.isPlaying()) {
            return true;
        }
        abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "reset error count ", new Object[0]);
        abstractVideoView.f78778v = 0;
        return false;
    }
}
