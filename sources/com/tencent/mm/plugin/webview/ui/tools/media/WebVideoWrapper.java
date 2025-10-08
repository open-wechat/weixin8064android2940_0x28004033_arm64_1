package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.pluginsdk.ui.AbstractVideoView;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.pluginsdk.ui.i1;
import com.tencent.mm.pluginsdk.ui.j1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes4.dex */
public class WebVideoWrapper extends RelativeLayout implements l1, i1, com.tencent.mm.pluginsdk.ui.h1, nt0.g {

    /* renamed from: d, reason: collision with root package name */
    public int f175675d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f175676e;

    /* renamed from: f, reason: collision with root package name */
    public final l1 f175677f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.h1 f175678g;

    /* renamed from: h, reason: collision with root package name */
    public final nt0.i f175679h;

    public WebVideoWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        m2.j("MicroMsg.WebVideoWrapper", "%d onVideoEnded", Integer.valueOf(hashCode()));
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.F(str, str2);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.H5(str, str2, bool);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        m2.j("MicroMsg.WebVideoWrapper", "%d onGetVideoSize[%d %d]", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.J(str, str2, i16, i17);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.s("MicroMsg.WebVideoWrapper", "%d onError[%s %d, %d]", Integer.valueOf(hashCode()), str3, Integer.valueOf(i16), Integer.valueOf(i17));
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.M(str, str2, str3, i16, i17);
        }
    }

    @Override // nt0.g
    public void M5() {
    }

    @Override // nt0.g
    public void P0() {
    }

    @Override // nt0.g
    public void W3() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean a(double d16, boolean z16) {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            return ((CommonVideoView) l1Var).a(d16, z16);
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            ((AbstractVideoView) l1Var).c();
        }
        this.f175679h.a();
        setKeepScreenOn(false);
    }

    @Override // nt0.g
    public void c3() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean d(float f16) {
        l1 l1Var;
        if (f16 > 0.0f && (l1Var = this.f175677f) != null) {
            return ((CommonVideoView) l1Var).d(f16);
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            ((CommonVideoView) l1Var).e();
        }
        this.f175679h.a();
        setKeepScreenOn(false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void g() throws IllegalStateException {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            ((CommonVideoView) l1Var).g();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.g2(str, str2, true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCacheTimeSec() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            return l1Var.getCacheTimeSec();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosMs() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            return l1Var.getCurrPosMs();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosSec() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            return l1Var.getCurrPosSec();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getPlayerType() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            return l1Var.getPlayerType();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getVideoDurationSec() {
        l1 l1Var = this.f175677f;
        return l1Var != null ? l1Var.getVideoDurationSec() : this.f175675d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        hashCode();
        setKeepScreenOn(false);
        this.f175679h.a();
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.h(str, str2);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void i(boolean z16, String str, int i16) {
        this.f175675d = i16;
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            ((CommonVideoView) l1Var).i(z16, str, i16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean isPlaying() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            return ((AbstractVideoView) l1Var).isPlaying();
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean j() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            return ((CommonVideoView) l1Var).j();
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        hashCode();
        setKeepScreenOn(true);
        this.f175679h.c(this);
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.k(str, str2);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(i16, str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        m2.j("MicroMsg.WebVideoWrapper", "%d onPrepared", Integer.valueOf(hashCode()));
        com.tencent.mm.pluginsdk.ui.h1 h1Var = this.f175678g;
        if (h1Var != null) {
            h1Var.n(str, str2);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean pause() {
        l1 l1Var = this.f175677f;
        if (l1Var == null) {
            return false;
        }
        setKeepScreenOn(false);
        this.f175679h.a();
        return ((AbstractVideoView) l1Var).pause();
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean play() {
        l1 l1Var = this.f175677f;
        if (l1Var == null) {
            return false;
        }
        setKeepScreenOn(true);
        this.f175679h.c(this);
        return ((AbstractVideoView) l1Var).play();
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setCover(Bitmap bitmap) {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            l1Var.setCover(bitmap);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setFullDirection(int i16) {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            l1Var.setFullDirection(i16);
        }
    }

    public void setIMMVideoViewCallback(com.tencent.mm.pluginsdk.ui.h1 h1Var) {
        this.f175678g = h1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setIsShowBasicControls(boolean z16) {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            l1Var.setIsShowBasicControls(z16);
        }
    }

    @Override // android.view.View
    public void setKeepScreenOn(boolean z16) {
        boolean z17 = x8.f182599a;
        super.setKeepScreenOn(z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setLoop(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setLoopCompletionCallback(j1 j1Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setMute(boolean z16) {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            l1Var.setMute(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            l1Var.setScaleType(k1Var);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setVideoFooterView(com.tencent.mm.pluginsdk.ui.f1 f1Var) {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            l1Var.setVideoFooterView(f1Var);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            ((CommonVideoView) l1Var).start();
            setKeepScreenOn(true);
            this.f175679h.c(this);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        l1 l1Var = this.f175677f;
        if (l1Var != null) {
            ((AbstractVideoView) l1Var).stop();
            this.f175679h.a();
            setKeepScreenOn(false);
        }
    }

    public WebVideoWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f175676e = context;
        this.f175679h = new nt0.i();
        if (this.f175677f == null) {
            CommonVideoView commonVideoView = new CommonVideoView(context);
            commonVideoView.setReporter(this);
            commonVideoView.setIMMVideoViewCallback(this);
            idkeyStat(600L, 200L, 1L, false);
            this.f175677f = commonVideoView;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        addView((View) this.f175677f, layoutParams);
    }
}
