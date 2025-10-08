package t71;

import c71.i1;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class t implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361986a;

    public t(AbstractVideoView abstractVideoView) {
        this.f361986a = abstractVideoView;
    }

    @Override // c71.i1
    public void a(int i16) {
        double d16 = i16;
        AbstractVideoView abstractVideoView = this.f361986a;
        if (abstractVideoView.a(d16, true)) {
            abstractVideoView.p(false);
        }
        VideoPlayerSeekBar videoPlayerSeekBar = abstractVideoView.f78769m;
        if (videoPlayerSeekBar != null) {
            videoPlayerSeekBar.setIsPlay(true);
        }
    }

    @Override // c71.i1
    public void b() {
    }
}
