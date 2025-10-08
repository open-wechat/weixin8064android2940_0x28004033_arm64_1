package a12;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class s0 implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f520d;

    public s0(FavVideoView favVideoView) {
        this.f520d = favVideoView;
    }

    @Override // oq3.e
    public void a(int i16) {
        FavVideoView favVideoView = this.f520d;
        if (!favVideoView.d()) {
            favVideoView.I.c(500L, 500L);
            favVideoView.setVideoStateIv(false);
        }
        favVideoView.i(i16);
        if (favVideoView.f95898x) {
            favVideoView.f95880J.c(4000L, 4000L);
        }
    }

    @Override // oq3.e
    public void b() {
        FavVideoView favVideoView = this.f520d;
        if (((VideoPlayerTextureView) favVideoView.f95884g).isPlaying()) {
            m2.j(favVideoView.f95881d, "VideoPlay: pausePlay()", null);
            ((VideoPlayerTextureView) favVideoView.f95884g).pause();
        }
        favVideoView.f95880J.d();
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
