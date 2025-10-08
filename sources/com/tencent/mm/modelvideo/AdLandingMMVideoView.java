package com.tencent.mm.modelvideo;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class AdLandingMMVideoView extends MMVideoView {
    public boolean H1;
    public g1 I1;

    public AdLandingMMVideoView(Context context) {
        super(context);
        this.f179439d = "VideoView.AdLandingMMVideoView";
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String N() {
        return this.f67533y0 + " ";
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean a(double d16, boolean z16) {
        try {
            boolean z17 = this.H1;
            if (z17) {
                m2.j(this.f179440e, "seekTo adjust needPause[%b]", Boolean.valueOf(z17));
                z16 = false;
            }
            return j0((int) d16, z16);
        } catch (Throwable th6) {
            m2.e(this.f179440e, th6.toString(), null);
            return false;
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, aw0.f0
    public void n(String str, int i16) {
        try {
            if (x8.D0(this.f67533y0, str) && this.f67524q1 != 3) {
                m2.j(this.f179440e, "%s download finish [%d] needPause[%b]", N(), Integer.valueOf(i16), Boolean.valueOf(this.H1));
                if (i16 == 0) {
                    this.f67524q1 = 3;
                }
                g1 g1Var = this.I1;
                if (g1Var != null) {
                    g1Var.q(this.f67521l1, this.f67525r1 > 0);
                }
                m2.j(this.f179439d, "onFinish", null);
                if (!this.H1) {
                    m2.j(this.f179439d, "onFinish, startTimer, needPause is false", null);
                    U(true);
                }
                this.A1 = false;
            }
        } catch (Throwable th6) {
            m2.e(this.f179440e, th6.toString(), null);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, aw0.f0
    public void onDataAvailable(String str, long j16, long j17) {
        try {
            this.A1 = false;
            if (j16 > -1 && j17 > -1) {
                if (x8.D0(this.f67533y0, str)) {
                    try {
                        this.f67532x1 = this.f67526s1.d((int) j16, (int) j17);
                    } catch (Exception e16) {
                        m2.e(this.f179440e, "%s deal data available file pos to video time error[%s] ", N(), e16.toString());
                    }
                    m2.j(this.f179440e, "%s deal data available. offset[%d] length[%d] cachePlayTime[%d] needPause[%b]", N(), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(this.f67532x1), Boolean.valueOf(this.H1));
                    m2.j(this.f179439d, "onDataAvailable", null);
                    if (this.H1) {
                        return;
                    }
                    m2.j(this.f179439d, "onDataAvailable, startTimer, needPause is false", null);
                    U(true);
                    return;
                }
                return;
            }
            m2.s(this.f179440e, "%s deal data available error offset[%d], length[%d]", N(), Long.valueOf(j16), Long.valueOf(j17));
        } catch (Throwable th6) {
            m2.e(this.f179440e, th6.toString(), null);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void setIMMDownloadFinish(g1 g1Var) {
        this.I1 = g1Var;
    }

    public void setNeedPause(boolean z16) {
        this.H1 = z16;
    }

    public AdLandingMMVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179439d = "VideoView.AdLandingMMVideoView";
    }

    public AdLandingMMVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179439d = "VideoView.AdLandingMMVideoView";
    }
}
