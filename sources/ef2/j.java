package ef2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.thumbplayer.api.ITPPlayer;
import di5.p;
import pp2.ma;

/* loaded from: classes13.dex */
public final class j implements ma {

    /* renamed from: d */
    public final /* synthetic */ FinderMegaVideoMiniView f220870d;

    public j(FinderMegaVideoMiniView finderMegaVideoMiniView) {
        this.f220870d = finderMegaVideoMiniView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        FinderMegaVideoMiniView finderMegaVideoMiniView = this.f220870d;
        finderMegaVideoMiniView.setContentDescription(finderMegaVideoMiniView.getResources().getString(R.string.jp7));
        finderMegaVideoMiniView.setVideoEnd(true);
        finderMegaVideoMiniView.setMusicCtrlBtnStatus(false);
        di5.a onVideoCompletion = finderMegaVideoMiniView.getOnVideoCompletion();
        if (onVideoCompletion != null) {
            onVideoCompletion.invoke();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        bool.booleanValue();
        FinderMegaVideoMiniView finderMegaVideoMiniView = this.f220870d;
        finderMegaVideoMiniView.setVideoEnd(false);
        finderMegaVideoMiniView.setContentDescription(finderMegaVideoMiniView.getResources().getString(R.string.jp8));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        FinderMegaVideoMiniView finderMegaVideoMiniView = this.f220870d;
        finderMegaVideoMiniView.setContentDescription(finderMegaVideoMiniView.getResources().getString(R.string.jp8));
        finderMegaVideoMiniView.setVideoEnd(false);
        FinderThumbPlayerProxy videoView = finderMegaVideoMiniView.getVideoView();
        if (videoView != null) {
            videoView.stop();
        }
        finderMegaVideoMiniView.setError(true);
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
        p onPlayProgressUpdated = this.f220870d.getOnPlayProgressUpdated();
        if (onPlayProgressUpdated != null) {
            onPlayProgressUpdated.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        c cVar = FinderMegaVideoMiniView.f114121s;
        this.f220870d.e();
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        FinderMegaVideoMiniView finderMegaVideoMiniView = this.f220870d;
        finderMegaVideoMiniView.setMusicCtrlBtnStatus(false);
        di5.a onVideoPause = finderMegaVideoMiniView.getOnVideoPause();
        if (onVideoPause != null) {
            onVideoPause.invoke();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        c cVar = FinderMegaVideoMiniView.f114121s;
        FinderMegaVideoMiniView finderMegaVideoMiniView = this.f220870d;
        finderMegaVideoMiniView.e();
        finderMegaVideoMiniView.setMusicCtrlBtnStatus(true);
        di5.a onVideoPlay = finderMegaVideoMiniView.getOnVideoPlay();
        if (onVideoPlay != null) {
            onVideoPlay.invoke();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
