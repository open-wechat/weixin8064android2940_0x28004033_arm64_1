package x94;

import android.content.Context;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryVideoPlayTextureView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import wq4.ma6;

/* loaded from: classes4.dex */
public class c1 extends MMVideoView {
    public b H1;
    public String I1;

    public c1(Context context, b bVar) {
        super(context);
        this.I1 = "";
        this.f179441f = context;
        this.H1 = bVar;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void K() {
        super.K();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public boolean O() {
        return false;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean Z(int i16, PInt pInt, PInt pInt2) {
        boolean zE;
        pInt.value = Math.max(i16, this.f67532x1);
        int i17 = this.f67525r1;
        if (i17 == 1 || i17 == 0) {
            if (this.f67526s1 == null || !k0()) {
                zE = false;
            } else {
                pInt2.value = 0;
                pInt.value = 0;
                zE = this.f67526s1.e(i16 + 1, pInt, pInt2);
            }
            if (!zE) {
                pInt.value = i16;
                pInt2.value = i16 + 4;
            }
        } else {
            zE = false;
        }
        if (this.f67525r1 == 2) {
            ez0.f fVar = this.f67526s1;
            if (fVar != null) {
                zE = fVar.e(i16, pInt, pInt2);
                pInt2.value += 4;
            }
            if (!zE) {
                int i18 = i16 - 8;
                pInt.value = i18;
                if (i18 < 0) {
                    pInt.value = 0;
                }
                pInt2.value = pInt.value + this.f67534y1 + 8;
            }
        }
        int i19 = this.f67525r1;
        if (i19 == 3 || i19 == 4) {
            pInt.value = this.f67532x1;
            pInt2.value = this.f67527t1 + 1;
        }
        int i26 = pInt2.value;
        int i27 = this.f67527t1;
        if (i26 >= i27 + 1) {
            pInt2.value = i27 + 1;
        }
        int i28 = pInt2.value;
        int i29 = pInt.value;
        if (i28 < i29) {
            pInt2.value = i29 + 2;
            return false;
        }
        N();
        return true;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean a0(int i16) {
        boolean zE;
        ez0.f fVar;
        if (this.f67524q1 == 3) {
            return true;
        }
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        boolean zG = false;
        try {
            PInt pInt3 = new PInt();
            PInt pInt4 = new PInt();
            if (i16 == 0 && this.f67526s1 != null && k0()) {
                pInt4.value = 0;
                pInt3.value = 0;
                zE = this.f67526s1.e(i16 + 1, pInt3, pInt4);
            } else {
                zE = false;
            }
            int i17 = i16 + 1;
            if (zE) {
                i17 = pInt4.value;
            }
            if (this.f67531x0 != null && (fVar = this.f67526s1) != null && fVar.b(i16, i17, pInt, pInt2) && (zG = this.f67531x0.g(this.f67533y0, pInt.value, pInt2.value))) {
                this.f67532x1 = i17;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TopStory.TopStoryVideoView", "%s check video data error %s ", N(), e16.toString());
        }
        return zG;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        super.c();
        this.H1 = null;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        m2.j("MicroMsg.TopStory.TopStoryVideoView", "%s onUIPause", N());
        if (this.f179442g) {
            this.f179450r = getCurrPosSec();
            this.f179451s = isPlaying();
            this.G = 0;
            this.F = 0;
            pause();
            V();
            this.f179442g = false;
            F(600L, getReportIdkey() + 11, 1L, false);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, aw0.f0
    public void f(String str, long j16, long j17) {
        if (x8.D0(this.f67533y0, str)) {
            N();
            if (this.f67530w1 && this.f67525r1 == 3) {
                b0(getCurrPosSec());
            }
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void f0() {
        aw0.l0 l0Var = this.C1;
        l0Var.f9807a = 4;
        l0Var.f9808b = 2;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void g() {
        m2.j("MicroMsg.TopStory.TopStoryVideoView", "%s onUIResume", N());
        if (this.f179442g) {
            return;
        }
        this.f179442g = true;
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            if (this.f179451s) {
                play();
            } else {
                ((VideoPlayerTextureView) w3Var).E();
            }
        }
        F(600L, getReportIdkey() + 10, 1L, false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosMs() {
        w3 w3Var = this.f179449q;
        int currentPosition = w3Var != null ? w3Var.getCurrentPosition() : 0;
        int i16 = this.f67528u1;
        return i16 > 0 ? i16 * 1000 : currentPosition;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosSec() {
        int iRound = this.f179449q != null ? Math.round((r0.getCurrentPosition() * 1.0f) / 1000.0f) : 0;
        int i16 = this.f67528u1;
        return i16 > 0 ? i16 : iRound;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String getSessionId() {
        return this.I1;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean isPlaying() {
        boolean zIsPlaying = super.isPlaying();
        if (zIsPlaying) {
            int i16 = this.f67525r1;
        }
        N();
        return zIsPlaying;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean j0(int i16, boolean z16) {
        int iF;
        ez0.f fVar = this.f67526s1;
        if (fVar != null && i16 > (iF = fVar.f()) && iF > 0) {
            m2.j("MicroMsg.TopStory.TopStoryVideoView", "%s seek to reset time ori[%d] last key frame[%d]", N(), Integer.valueOf(i16), Integer.valueOf(iF));
            i16 = iF;
        }
        return super.j0(i16, z16);
    }

    public final boolean k0() {
        try {
            rg0.j1.i();
            return rg0.j1.u().d().o(y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, false);
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryVideoView", e16, "check need reset error", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, aw0.f0
    public void n(String str, int i16) {
        com.tencent.mm.pluginsdk.ui.h1 h1Var;
        super.n(str, i16);
        if (i16 == 0 || (h1Var = this.f179452t) == null) {
            return;
        }
        h1Var.M(getSessionId(), getMediaId(), "download error", i16, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        super.onError(i16, i17);
        if (i17 == -3) {
            oh4.b.a(3);
            return;
        }
        if (i17 != -2) {
            if (i17 != -1) {
                return;
            }
            oh4.b.a(1);
            return;
        }
        try {
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, Boolean.TRUE);
            w3 w3Var = this.f179449q;
            if (w3Var instanceof TopStoryVideoPlayTextureView) {
                ((TopStoryVideoPlayTextureView) w3Var).setNeedResetExtractor(true);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryVideoView", e16, "%s onError [%s]", N(), e16.toString());
        }
        oh4.b.a(2);
    }

    public void setVideoInfo(ma6 ma6Var) {
        i(false, ma6Var.f404803e, 0);
        this.f67533y0 = o94.u.c(ma6Var.f404806h, ma6Var.f404818v);
        this.f67521l1 = this.H1.B4() + this.f67533y0 + ".mp4";
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        super.start();
        oh4.a.a(5);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        super.stop();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public w3 y(Context context) {
        TopStoryVideoPlayTextureView topStoryVideoPlayTextureView = new TopStoryVideoPlayTextureView(context);
        topStoryVideoPlayTextureView.setOpenWithNoneSurface(true);
        topStoryVideoPlayTextureView.setNeedResetExtractor(k0());
        topStoryVideoPlayTextureView.setIsOnlineVideoType(true);
        return topStoryVideoPlayTextureView;
    }
}
