package com.tencent.mm.plugin.webview.fts.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.AbstractVideoView;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.pluginsdk.ui.f1;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.i1;
import com.tencent.mm.pluginsdk.ui.j1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import nt0.g;
import nt0.i;

/* loaded from: classes4.dex */
public class FtsVideoWrapper extends RelativeLayout implements l1, g1, i1, h1, g {

    /* renamed from: d */
    public final Context f172019d;

    /* renamed from: e */
    public l1 f172020e;

    /* renamed from: f */
    public h1 f172021f;

    /* renamed from: g */
    public f1 f172022g;

    /* renamed from: h */
    public k1 f172023h;

    /* renamed from: i */
    public boolean f172024i;

    /* renamed from: m */
    public float f172025m;

    /* renamed from: n */
    public int f172026n;

    /* renamed from: o */
    public boolean f172027o;

    /* renamed from: p */
    public String f172028p;

    /* renamed from: q */
    public final i f172029q;

    public FtsVideoWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        m2.j("MicroMsg.AppBrandVideoWrapper", "%d onVideoEnded", Integer.valueOf(hashCode()));
        h1 h1Var = this.f172021f;
        if (h1Var != null) {
            h1Var.F(str, str2);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        h1 h1Var = this.f172021f;
        if (h1Var != null) {
            h1Var.H5(str, str2, bool);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        m2.j("MicroMsg.AppBrandVideoWrapper", "%d onGetVideoSize[%d %d]", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
        h1 h1Var = this.f172021f;
        if (h1Var != null) {
            h1Var.J(str, str2, i16, i17);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.s("MicroMsg.AppBrandVideoWrapper", "%d onError[%s %d, %d]", Integer.valueOf(hashCode()), str3, Integer.valueOf(i16), Integer.valueOf(i17));
        h1 h1Var = this.f172021f;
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
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return ((CommonVideoView) l1Var).a(d16, z16);
        }
        return false;
    }

    public boolean b(double d16) {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return ((AbstractVideoView) l1Var).S(d16);
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            ((AbstractVideoView) l1Var).c();
        }
        this.f172029q.a();
        setKeepScreenOn(false);
    }

    @Override // nt0.g
    public void c3() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean d(float f16) {
        if (f16 <= 0.0f) {
            return false;
        }
        this.f172025m = f16;
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return l1Var.d(f16);
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            ((CommonVideoView) l1Var).e();
        }
        this.f172029q.a();
        setKeepScreenOn(false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void g() throws IllegalStateException {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            ((CommonVideoView) l1Var).g();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        h1 h1Var = this.f172021f;
        if (h1Var != null) {
            h1Var.g2(str, str2, true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCacheTimeSec() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return l1Var.getCacheTimeSec();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosMs() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return l1Var.getCurrPosMs();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosSec() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return l1Var.getCurrPosSec();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getPlayerType() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return l1Var.getPlayerType();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getVideoDurationSec() {
        l1 l1Var = this.f172020e;
        return l1Var != null ? l1Var.getVideoDurationSec() : this.f172026n;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        hashCode();
        setKeepScreenOn(false);
        this.f172029q.a();
        h1 h1Var = this.f172021f;
        if (h1Var != null) {
            h1Var.h(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // com.tencent.mm.pluginsdk.ui.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(boolean r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.f172026n = r5
            r2.f172027o = r3
            com.tencent.mm.pointers.PString r3 = new com.tencent.mm.pointers.PString
            r3.<init>()
            r3.value = r4
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            r2.f172028p = r4
            com.tencent.mm.pluginsdk.ui.l1 r3 = r2.f172020e
            android.content.Context r4 = r2.f172019d
            java.lang.String r5 = "%d use common video view !"
            java.lang.String r0 = "MicroMsg.AppBrandVideoWrapper"
            if (r3 != 0) goto L36
            int r3 = r2.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r3)
            com.tencent.mm.pluginsdk.ui.CommonVideoView r3 = new com.tencent.mm.pluginsdk.ui.CommonVideoView
            r3.<init>(r4)
            r3.setReporter(r2)
            r3.setIMMVideoViewCallback(r2)
            r2.f172020e = r3
            goto L69
        L36:
            boolean r1 = r3 instanceof com.tencent.mm.modelvideo.MMVideoView
            if (r1 == 0) goto L6b
            com.tencent.mm.pluginsdk.ui.AbstractVideoView r3 = (com.tencent.mm.pluginsdk.ui.AbstractVideoView) r3
            r3.stop()
            com.tencent.mm.pluginsdk.ui.l1 r3 = r2.f172020e
            com.tencent.mm.pluginsdk.ui.AbstractVideoView r3 = (com.tencent.mm.pluginsdk.ui.AbstractVideoView) r3
            r3.h()
            com.tencent.mm.pluginsdk.ui.l1 r3 = r2.f172020e
            android.view.View r3 = (android.view.View) r3
            r2.removeView(r3)
            int r3 = r2.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r3)
            com.tencent.mm.pluginsdk.ui.CommonVideoView r3 = new com.tencent.mm.pluginsdk.ui.CommonVideoView
            r3.<init>(r4)
            r3.setReporter(r2)
            r3.setIMMVideoViewCallback(r2)
            r2.f172020e = r3
        L69:
            r3 = 1
            goto L84
        L6b:
            int r3 = r2.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%d use last common video view !"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r3)
            com.tencent.mm.pluginsdk.ui.l1 r3 = r2.f172020e
            com.tencent.mm.pluginsdk.ui.AbstractVideoView r3 = (com.tencent.mm.pluginsdk.ui.AbstractVideoView) r3
            r3.stop()
            r3 = 0
        L84:
            com.tencent.mm.pluginsdk.ui.k1 r4 = r2.f172023h
            r2.setScaleType(r4)
            float r4 = r2.f172025m
            r2.d(r4)
            boolean r4 = r2.f172024i
            r2.setMute(r4)
            if (r3 == 0) goto Lad
            com.tencent.mm.pluginsdk.ui.f1 r3 = r2.f172022g
            r2.setVideoFooterView(r3)
            android.widget.RelativeLayout$LayoutParams r3 = new android.widget.RelativeLayout$LayoutParams
            r4 = -1
            r5 = -2
            r3.<init>(r4, r5)
            r4 = 13
            r3.addRule(r4)
            com.tencent.mm.pluginsdk.ui.l1 r4 = r2.f172020e
            android.view.View r4 = (android.view.View) r4
            r2.addView(r4, r3)
        Lad:
            com.tencent.mm.pluginsdk.ui.l1 r3 = r2.f172020e
            boolean r4 = r2.f172027o
            java.lang.String r5 = r2.f172028p
            int r0 = r2.f172026n
            com.tencent.mm.pluginsdk.ui.CommonVideoView r3 = (com.tencent.mm.pluginsdk.ui.CommonVideoView) r3
            r3.i(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.fts.ui.FtsVideoWrapper.i(boolean, java.lang.String, int):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean isPlaying() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return l1Var.isPlaying();
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean j() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            return l1Var.j();
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        hashCode();
        setKeepScreenOn(true);
        this.f172029q.c(this);
        h1 h1Var = this.f172021f;
        if (h1Var != null) {
            h1Var.k(str, str2);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
        g0.INSTANCE.kvStat(i16, str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        m2.j("MicroMsg.AppBrandVideoWrapper", "%d onPrepared", Integer.valueOf(hashCode()));
        h1 h1Var = this.f172021f;
        if (h1Var != null) {
            h1Var.n(str, str2);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean pause() {
        if (this.f172020e == null) {
            return false;
        }
        setKeepScreenOn(false);
        this.f172029q.a();
        return this.f172020e.pause();
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean play() {
        if (this.f172020e == null) {
            return false;
        }
        setKeepScreenOn(true);
        this.f172029q.c(this);
        return this.f172020e.play();
    }

    @Override // com.tencent.mm.pluginsdk.ui.g1
    public void q(String str, boolean z16) {
        boolean z17;
        m2.j("MicroMsg.AppBrandVideoWrapper", "%d onDownloadFinish path [%s] isPlayNow [%b]", Integer.valueOf(hashCode()), str, Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        l1 l1Var = this.f172020e;
        if (l1Var instanceof MMVideoView) {
            ((AbstractVideoView) l1Var).stop();
            ((AbstractVideoView) this.f172020e).h();
            removeView((View) this.f172020e);
            m2.j("MicroMsg.AppBrandVideoWrapper", "%d onDownloadFinish use common video view !", Integer.valueOf(hashCode()));
            CommonVideoView commonVideoView = new CommonVideoView(this.f172019d);
            commonVideoView.setReporter(this);
            commonVideoView.setIMMVideoViewCallback(this);
            this.f172020e = commonVideoView;
            z17 = true;
        } else {
            z17 = false;
        }
        setScaleType(this.f172023h);
        d(this.f172025m);
        setMute(this.f172024i);
        if (z17) {
            setVideoFooterView(this.f172022g);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            addView((View) this.f172020e, layoutParams);
            ((CommonVideoView) this.f172020e).i(this.f172027o, this.f172028p, this.f172026n);
            ((CommonVideoView) this.f172020e).start();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setCover(Bitmap bitmap) {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            l1Var.setCover(bitmap);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setFullDirection(int i16) {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            l1Var.setFullDirection(i16);
        }
    }

    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f172021f = h1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setIsShowBasicControls(boolean z16) {
        l1 l1Var = this.f172020e;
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
        this.f172024i = z16;
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            l1Var.setMute(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        this.f172023h = k1Var;
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            l1Var.setScaleType(k1Var);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setVideoFooterView(f1 f1Var) {
        this.f172022g = f1Var;
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            l1Var.setVideoFooterView(f1Var);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            l1Var.start();
            setKeepScreenOn(true);
            this.f172029q.c(this);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        l1 l1Var = this.f172020e;
        if (l1Var != null) {
            l1Var.stop();
            this.f172029q.a();
            setKeepScreenOn(false);
        }
    }

    public FtsVideoWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f172023h = k1.CONTAIN;
        this.f172024i = false;
        this.f172025m = -1.0f;
        this.f172019d = context;
        this.f172029q = new i();
    }
}
