package oq3;

import com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar;
import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;

/* loaded from: classes4.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VideoPlayView f321453d;

    public z(VideoPlayView videoPlayView) {
        this.f321453d = videoPlayView;
    }

    @Override // java.lang.Runnable
    public void run() {
        VideoPlayView videoPlayView = this.f321453d;
        if (videoPlayView.f152761m.isPlaying()) {
            return;
        }
        ((AdVideoPlayerLoadingBar) videoPlayView.f152762n).o();
    }
}
