package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.pluginsdk.ui.tools.VideoTextureView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class CommonVideoView extends AbstractVideoView {
    public boolean S;
    public String T;
    public int U;
    public int V;
    public boolean W;

    public CommonVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = 0;
        this.W = false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void A() {
        super.A();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void K() {
        super.K();
        this.f179440e = "MicroMsg.CommonVideoView";
        this.f179439d = "VideoView.CommonVideoView";
    }

    public void Y() {
        try {
            int videoDurationSec = getVideoDurationSec();
            com.tencent.mm.sdk.platformtools.m2.j(this.f179439d, "onLoopCompletion, updateUI and videoDurationSec is " + videoDurationSec, null);
            W(videoDurationSec);
            j1 j1Var = this.f179453u;
            if (j1Var != null) {
                j1Var.c();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f179440e, th6.toString(), null);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean a(double d16, boolean z16) {
        if (!j()) {
            return super.a(d16, z16);
        }
        com.tencent.mm.sdk.platformtools.m2.s(this.f179440e, "%s it is live, don't seek ", N());
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean d(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s set play rate [%f]", N(), Float.valueOf(f16));
        if (!(this.f179449q instanceof VideoTextureView)) {
            return false;
        }
        F(600L, getReportIdkey() + 13, 1L, false);
        return ((VideoTextureView) this.f179449q).I(f16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        super.e();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void g() throws IllegalStateException {
        super.g();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var == null || !(w3Var instanceof VideoTextureView)) {
            return;
        }
        if (this.f179451s) {
            play();
        } else {
            ((VideoTextureView) w3Var).F();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public int getCacheTimeSec() {
        try {
            if (!(this.f179449q instanceof VideoTextureView)) {
                return 0;
            }
            return (int) (super.getVideoDurationSec() * ((((VideoTextureView) r0).getDownloadPercent() * 1.0f) / 100.0f));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f179440e, e16, "%s get cache time sec error", N());
            return 0;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public int getReportIdkey() {
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public int getVideoDurationSec() {
        int i16 = this.U;
        return i16 <= 0 ? super.getVideoDurationSec() : i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public int getVideoSource() {
        return this.V;
    }

    public void i(boolean z16, String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s set video path isLive [%b] url [%s] durationSec [%d]", N(), Boolean.valueOf(z16), str, Integer.valueOf(i16));
        this.S = z16;
        this.T = str;
        this.U = i16;
        this.R.f180433i = str;
    }

    public boolean j() {
        boolean zL = L();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        boolean z16 = false;
        int duration = w3Var != null ? w3Var.getDuration() : 0;
        if (this.S || (zL && duration <= 0)) {
            z16 = true;
        }
        N();
        L();
        return z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.s3
    public void k(int i16, int i17) {
        N();
        i3 i3Var = this.R;
        if (i16 == 701) {
            T();
            i3Var.f180432h++;
            boolean z16 = x8.f182599a;
            i3Var.f180429e = System.currentTimeMillis();
            F(600L, getReportIdkey() + 40, 1L, false);
            return;
        }
        if (i16 == 702) {
            super.A();
            boolean z17 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            i3Var.f180430f = jCurrentTimeMillis;
            long j16 = i3Var.f180429e;
            if (j16 > 0) {
                i3Var.f180431g += jCurrentTimeMillis - j16;
            }
            R();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        if (j()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s it is live video, do not completion", N());
            stop();
            start();
        } else {
            super.onCompletion();
            if (this.W) {
                a(0.0d, true);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setLoop(boolean z16) {
        this.W = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var instanceof VideoTextureView) {
            ((VideoTextureView) w3Var).setScaleType(k1Var);
            F(600L, getReportIdkey() + 14, 1L, false);
        }
    }

    public void start() {
        if (this.f179449q != null) {
            String str = this.f179440e;
            String strN = N();
            String videoPath = this.f179449q.getVideoPath();
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j(str, "%s start path [%s] [%s]", strN, videoPath, new com.tencent.mm.sdk.platformtools.c4());
            if (x8.K0(this.f179449q.getVideoPath())) {
                this.f179449q.setVideoPath(this.T);
                T();
                Q();
            } else {
                play();
            }
            F(600L, getReportIdkey() + 1, 1L, false);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public com.tencent.mm.pluginsdk.ui.tools.w3 y(Context context) {
        this.f179458z = 0;
        return new VideoTextureView(context, null);
    }

    public CommonVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.V = 0;
        this.W = false;
    }

    public CommonVideoView(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.V = 0;
        this.W = false;
    }

    public CommonVideoView(Context context) {
        super(context, null);
        this.V = 0;
        this.W = false;
    }
}
