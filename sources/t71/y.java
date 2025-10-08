package t71;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361991d;

    public y(AbstractVideoView abstractVideoView) {
        this.f361991d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f361991d;
        LinearLayout linearLayout = abstractVideoView.f78768i;
        if (linearLayout == null || linearLayout.getVisibility() == 8) {
            return;
        }
        abstractVideoView.f78768i.setVisibility(8);
    }
}
