package t71;

import android.widget.ProgressBar;
import c71.h1;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361989d;

    public w(AbstractVideoView abstractVideoView) {
        this.f361989d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f361989d;
        if (abstractVideoView.B) {
            abstractVideoView.B = false;
            h1 h1Var = abstractVideoView.f78773q;
            if (h1Var != null) {
                h1Var.O(abstractVideoView.getSessionId(), abstractVideoView.getMediaId());
            }
            ProgressBar progressBar = abstractVideoView.f78767h;
            if (progressBar == null || progressBar.getVisibility() == 8) {
                return;
            }
            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "hide loading", new Object[0]);
            abstractVideoView.f78767h.setVisibility(8);
        }
    }
}
