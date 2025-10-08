package t71;

import android.widget.ProgressBar;
import c71.h1;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361988d;

    public v(AbstractVideoView abstractVideoView) {
        this.f361988d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f361988d;
        abstractVideoView.B = true;
        ProgressBar progressBar = abstractVideoView.f78767h;
        if (progressBar != null && progressBar.getVisibility() != 0) {
            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "show loading", new Object[0]);
            abstractVideoView.f78767h.setVisibility(0);
        }
        h1 h1Var = abstractVideoView.f78773q;
        if (h1Var != null) {
            h1Var.N(abstractVideoView.getSessionId(), abstractVideoView.getMediaId());
        }
    }
}
