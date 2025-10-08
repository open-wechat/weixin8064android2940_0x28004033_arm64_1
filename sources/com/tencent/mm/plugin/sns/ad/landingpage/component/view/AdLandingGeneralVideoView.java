package com.tencent.mm.plugin.sns.ad.landingpage.component.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import nr3.e0;
import oy1.e;
import vj0.b;

/* loaded from: classes4.dex */
public class AdLandingGeneralVideoView extends MMVideoView {
    public int H1;
    public String I1;
    public boolean J1;

    public AdLandingGeneralVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private String getRootPath() {
        String str;
        SnsMethodCalculate.markStartTimeMs("getRootPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        if (x8.K0(this.I1)) {
            str = b.D() + "video/";
        } else {
            str = this.I1;
        }
        SnsMethodCalculate.markEndTimeMs("getRootPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return str;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void K() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        super.K();
        this.f179440e = "MicroMsg.AdLandingGeneralVideoView";
        this.f179439d = "VideoView.AdLandingGeneralVideoView";
        SnsMethodCalculate.markStartTimeMs("setNeedOperateSurfaceTexture", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        w3 w3Var = this.f179449q;
        if (w3Var instanceof VideoPlayerTextureView) {
            ((VideoPlayerTextureView) w3Var).setNeedOperateSurfaceTexture(true);
        }
        SnsMethodCalculate.markEndTimeMs("setNeedOperateSurfaceTexture", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String N() {
        SnsMethodCalculate.markStartTimeMs("logTips", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        String str = this.f67533y0 + " ";
        SnsMethodCalculate.markEndTimeMs("logTips", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return str;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean Z(int i16, PInt pInt, PInt pInt2) {
        SnsMethodCalculate.markStartTimeMs("calcDownloadRange", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        if (this.H1 != 1) {
            boolean Z = super.Z(i16, pInt, pInt2);
            SnsMethodCalculate.markEndTimeMs("calcDownloadRange", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
            return Z;
        }
        SnsMethodCalculate.markStartTimeMs("calcDownloadFirstRange", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        pInt.value = Math.max(i16, this.f67532x1);
        int i17 = this.f67525r1;
        if (i17 == 1) {
            pInt.value = i16;
        }
        if (i17 == 2) {
            int i18 = i16 - 8;
            pInt.value = i18;
            if (i18 < 0) {
                pInt.value = 0;
            }
        }
        if (i17 == 3 || i17 == 4) {
            pInt.value = this.f67532x1;
        }
        pInt2.value = this.f67527t1 + 1;
        m2.j(this.f179440e, "%s calcDownloadRange range[%d, %d] playTime[%d] playStatus[%d] cache[%d, %d] [%s]", N(), Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Integer.valueOf(i16), Integer.valueOf(this.f67525r1), Integer.valueOf(this.f67532x1), Integer.valueOf(this.f67534y1), this.f67533y0);
        SnsMethodCalculate.markEndTimeMs("calcDownloadFirstRange", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        SnsMethodCalculate.markEndTimeMs("calcDownloadRange", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return true;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean a0(int i16) {
        SnsMethodCalculate.markStartTimeMs("checkCanPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        boolean z16 = true;
        if (this.H1 != 1) {
            boolean zA0 = super.a0(i16);
            SnsMethodCalculate.markEndTimeMs("checkCanPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
            return zA0;
        }
        SnsMethodCalculate.markStartTimeMs("checkDownloadFirstCanPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        if (this.f67527t1 - this.f67532x1 > 1 && this.f67524q1 != 3) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("checkDownloadFirstCanPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        SnsMethodCalculate.markEndTimeMs("checkCanPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003b -> B:25:0x004f). Please report as a decompilation issue!!! */
    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        try {
            super.c();
            w3 w3Var = this.f179449q;
            boolean z16 = w3Var instanceof VideoPlayerTextureView;
            VideoPlayerTextureView videoPlayerTextureView = w3Var;
            if (z16) {
                videoPlayerTextureView = (VideoPlayerTextureView) w3Var;
                videoPlayerTextureView.getClass();
                try {
                    if (videoPlayerTextureView.G) {
                        SurfaceTexture surfaceTexture = videoPlayerTextureView.F;
                        videoPlayerTextureView = videoPlayerTextureView;
                        if (surfaceTexture != null) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                videoPlayerTextureView = videoPlayerTextureView;
                                if (!surfaceTexture.isReleased()) {
                                    videoPlayerTextureView.F.release();
                                    videoPlayerTextureView.F = null;
                                    videoPlayerTextureView = videoPlayerTextureView;
                                }
                            } else {
                                surfaceTexture.release();
                                videoPlayerTextureView.F = null;
                                videoPlayerTextureView = videoPlayerTextureView;
                            }
                        }
                    } else {
                        videoPlayerTextureView = videoPlayerTextureView;
                    }
                } catch (Throwable th6) {
                    String string = th6.toString();
                    String str = videoPlayerTextureView.f181006h;
                    m2.e(str, string, null);
                    videoPlayerTextureView = str;
                }
            }
        } catch (Throwable th7) {
            m2.e(this.f179440e, th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void d0() {
        SnsMethodCalculate.markStartTimeMs("createVideoFilePath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        if (!x8.K0(this.T)) {
            this.f67533y0 = e0.h("AdLandingGeneralVideo_" + this.T.hashCode(), this.J1);
            String str = getRootPath() + "AdLandingGeneralVideo_" + this.T.hashCode() + ".mp4";
            this.f67521l1 = str;
            w6.v(w6.s(str));
            m2.j(this.f179440e, "%s set video path [%s %s]", N(), this.f67533y0, this.f67521l1);
            m2.j(this.f179439d, "setVideoPath, cdnMediaId = " + this.f67533y0 + ", url = " + this.T, null);
        }
        SnsMethodCalculate.markEndTimeMs("createVideoFilePath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public View getInnerVideoView() {
        SnsMethodCalculate.markStartTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        if (this.f179454v) {
            Object obj = this.f179449q;
            if ((obj instanceof ThumbPlayerVideoView) || (obj instanceof AdThumbPlayerVideoView)) {
                View view = (View) obj;
                SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
                return view;
            }
        }
        View innerVideoView = super.getInnerVideoView();
        SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return innerVideoView;
    }

    public ImageView getThumbView() {
        SnsMethodCalculate.markStartTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        ImageView imageView = this.f179443h;
        SnsMethodCalculate.markEndTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return imageView;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void i(boolean z16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        m2.j(this.f179440e, "%s set video path isLive [%b] url [%s] durationSec [%d]", N(), Boolean.valueOf(z16), str, Integer.valueOf(i16));
        SnsMethodCalculate.markStartTimeMs("isExptGeneralVideoAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        SnsMethodCalculate.markEndTimeMs("isExptGeneralVideoAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        this.J1 = true;
        this.S = z16;
        String strJ = e0.j(str, true);
        this.T = strJ;
        this.U = i16;
        this.R.f180433i = strJ;
        d0();
        if (this.f179454v && (this.f179449q instanceof AdThumbPlayerVideoView)) {
            this.f179444i.setAlpha(0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean j0(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        m2.j(this.f179439d, "seekTo, time = " + i16 + ", afterSeekPlay = " + z16, null);
        boolean zJ0 = super.j0(i16, z16);
        if (this.f67524q1 == 3 && this.H1 == 1) {
            this.f67528u1 = -1;
        }
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return zJ0;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.t3
    public void r(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        super.r(z16);
        if (this.f179454v && (this.f179449q instanceof AdThumbPlayerVideoView)) {
            this.f179444i.setAlpha(1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void setRootPath(String str) {
        SnsMethodCalculate.markStartTimeMs("setRootPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        this.I1 = str;
        SnsMethodCalculate.markEndTimeMs("setRootPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        if (this.f179454v) {
            w3 w3Var = this.f179449q;
            if (w3Var instanceof ThumbPlayerVideoView) {
                ((ThumbPlayerVideoView) w3Var).setScaleType(k1Var);
                SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
                return;
            } else if (w3Var instanceof AdThumbPlayerVideoView) {
                ((AdThumbPlayerVideoView) w3Var).setScaleType(k1Var);
                SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
                return;
            }
        }
        super.setScaleType(k1Var);
        SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    public void setVideoPlayerMode(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVideoPlayerMode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        this.H1 = i16;
        SnsMethodCalculate.markEndTimeMs("setVideoPlayerMode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public w3 y(Context context) {
        SnsMethodCalculate.markStartTimeMs("createVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        if (this.f179455w == 1) {
            this.f179454v = true;
            this.f179458z = 1;
            AdThumbPlayerVideoView adThumbPlayerVideoView = new AdThumbPlayerVideoView(context);
            adThumbPlayerVideoView.setNeedReuseSurface(true);
            SnsMethodCalculate.markEndTimeMs("createVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
            return adThumbPlayerVideoView;
        }
        SnsMethodCalculate.markStartTimeMs("isUseThumbVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        try {
            int iSa = ((e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_ad_general_comp_use_thumb_video_view, 0);
            m2.j(this.f179440e, "isUseThumbVideoView is " + iSa, null);
            z = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isUseThumbVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        } catch (Throwable th6) {
            m2.e(this.f179440e, "isUseThumbVideoView, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("isUseThumbVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        }
        if (!z) {
            w3 w3VarY = super.y(context);
            SnsMethodCalculate.markEndTimeMs("createVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
            return w3VarY;
        }
        this.f179454v = true;
        this.f179458z = 1;
        ThumbPlayerVideoView thumbPlayerVideoView = new ThumbPlayerVideoView(context);
        SnsMethodCalculate.markEndTimeMs("createVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        return thumbPlayerVideoView;
    }

    public AdLandingGeneralVideoView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
    }

    public AdLandingGeneralVideoView(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.H1 = 0;
        this.J1 = false;
    }
}
