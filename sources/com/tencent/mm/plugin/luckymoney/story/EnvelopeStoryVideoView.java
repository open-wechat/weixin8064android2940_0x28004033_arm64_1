package com.tencent.mm.plugin.luckymoney.story;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes4.dex */
public class EnvelopeStoryVideoView extends MMVideoView {
    public static final String N1 = vj0.b.D() + "hbstoryvideo/";
    public String H1;
    public boolean I1;
    public boolean J1;
    public boolean K1;
    public c1 L1;
    public boolean M1;

    public EnvelopeStoryVideoView(Context context) throws IOException {
        super(context);
        this.K1 = false;
        k0();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        m2.j("MicroMsg.EnvelopeStoryVideoView", "%s onUIPause", N());
        if (this.f179442g) {
            this.f179450r = getCurrPosSec();
            this.f179451s = true;
            this.G = 0;
            this.F = 0;
            pause();
            V();
            this.f179442g = false;
            F(600L, getReportIdkey() + 11, 1L, false);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void g() {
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

    public int getRealPlayDurationSec() {
        return this.K1 ? getVideoDurationSec() : getCurrPosSec();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String getSessionId() {
        return this.H1;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void i(boolean z16, String str, int i16) {
        super.i(z16, str, i16);
        if (this.M1) {
            this.f67521l1 = str;
        }
    }

    public final void k0() throws IOException {
        LinearLayout linearLayout = this.f179446n;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        String str = N1;
        setRootPath(str);
        w6.u(str);
        setLoop(true);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        c1 c1Var;
        this.K1 = true;
        if (this.E1 && (c1Var = this.L1) != null) {
            b1 b1Var = ((o0) c1Var).f137210a;
            int iAddAndGet = b1Var.f137143l.addAndGet(1);
            getVideoDurationSec();
            m2.j("MicroMsg.EnvelopeStoryVideoManager", "sessionId: %s, current loop count: %s", b1Var.f137133b, Integer.valueOf(iAddAndGet));
        }
        h1 h1Var = this.f179452t;
        if (h1Var != null) {
            h1Var.F(getSessionId(), getMediaId());
        }
        super.onCompletion();
    }

    public void setLocal(boolean z16) {
        this.J1 = z16;
    }

    public void setLocalPreDownloadVideo(boolean z16) {
        this.M1 = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setMute(boolean z16) {
        super.setMute(z16);
        this.I1 = z16;
    }

    public void setSessionId(String str) {
        this.H1 = str;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        m2.j("MicroMsg.EnvelopeStoryVideoView", "%s start cdnMediaId[%s] timeDuration[%d] isLocal[%s]", N(), this.f67533y0, Integer.valueOf(this.f67527t1), Boolean.valueOf(this.J1));
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            if (!x8.K0(w3Var.getVideoPath())) {
                play();
            } else {
                if (this.J1 || this.M1) {
                    g0();
                    this.f67524q1 = 3;
                    return;
                }
                T();
                this.D1 = true;
                this.f67527t1 = 0;
                this.f67524q1 = 1;
                aw0.g0 g0Var = this.f67531x0;
                if (g0Var != null) {
                    g0Var.c(this.f67533y0, this.f67521l1, this.T);
                    this.f67531x0.b(this);
                }
                Q();
            }
            F(600L, getReportIdkey() + 1, 1L, false);
        }
    }

    public EnvelopeStoryVideoView(Context context, AttributeSet attributeSet) throws IOException {
        super(context, attributeSet);
        this.K1 = false;
        k0();
    }

    public EnvelopeStoryVideoView(Context context, AttributeSet attributeSet, int i16) throws IOException {
        super(context, attributeSet, i16);
        this.K1 = false;
        k0();
    }
}
