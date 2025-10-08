package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.modelvideo.AdLandingMMVideoView;
import com.tencent.mm.modelvideo.FullScreenMMVideoView;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.f1;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.i1;
import com.tencent.mm.pluginsdk.ui.j1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.l1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.api.ITPPlayer;
import j61.h0;
import mx3.t0;

/* loaded from: classes4.dex */
public class AdLandingVideoWrapper extends RelativeLayout implements l1, g1, i1, h1, nt0.g {

    /* renamed from: v */
    public static final /* synthetic */ int f155874v = 0;

    /* renamed from: d */
    public final Context f155875d;

    /* renamed from: e */
    public l1 f155876e;

    /* renamed from: f */
    public h1 f155877f;

    /* renamed from: g */
    public f1 f155878g;

    /* renamed from: h */
    public k1 f155879h;

    /* renamed from: i */
    public boolean f155880i;

    /* renamed from: m */
    public float f155881m;

    /* renamed from: n */
    public int f155882n;

    /* renamed from: o */
    public boolean f155883o;

    /* renamed from: p */
    public boolean f155884p;

    /* renamed from: q */
    public String f155885q;

    /* renamed from: r */
    public boolean f155886r;

    /* renamed from: s */
    public final nt0.i f155887s;

    /* renamed from: t */
    public c f155888t;

    /* renamed from: u */
    public final e4 f155889u;

    public AdLandingVideoWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        m2.j("MicroMsg.AdLandingVideoWrapper", "%d onVideoEnded", Integer.valueOf(hashCode()));
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.F(str, str2);
        }
        g0.INSTANCE.y(h0.CTRL_INDEX, 35);
        SnsMethodCalculate.markEndTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.H5(str, str2, bool);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        m2.j("MicroMsg.AdLandingVideoWrapper", "%d onGetVideoSize[%d %d]", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.J(str, str2, i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        m2.s("MicroMsg.AdLandingVideoWrapper", "%d onError[%s %d, %d]", Integer.valueOf(hashCode()), str3, Integer.valueOf(i16), Integer.valueOf(i17));
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.M(str, str2, str3, i16, i17);
        }
        g0.INSTANCE.y(h0.CTRL_INDEX, 36);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // nt0.g
    public void M5() {
        SnsMethodCalculate.markStartTimeMs("lossTransient", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("lossTransient", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // nt0.g
    public void P0() {
        SnsMethodCalculate.markStartTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // nt0.g
    public void W3() {
        SnsMethodCalculate.markStartTimeMs("gain", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("gain", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean a(double d16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return false;
        }
        boolean zA = l1Var.a(d16, z16);
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return zA;
    }

    public final l1 b() {
        Context context = this.f155875d;
        SnsMethodCalculate.markStartTimeMs("createFullScreenMMPlayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        try {
            FullScreenMMVideoView fullScreenMMVideoView = new FullScreenMMVideoView(context);
            fullScreenMMVideoView.setReporter(this);
            fullScreenMMVideoView.setIMMVideoViewCallback(this);
            fullScreenMMVideoView.setIMMDownloadFinish(this);
            String strG = t0.g();
            w6.v(strG);
            fullScreenMMVideoView.setRootPath(strG);
            fullScreenMMVideoView.setIOnlineVideoProxy(new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.g());
            SnsMethodCalculate.markEndTimeMs("createFullScreenMMPlayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return fullScreenMMVideoView;
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLandingVideoWrapper", th6.toString(), null);
            FullScreenMMVideoView fullScreenMMVideoView2 = new FullScreenMMVideoView(context);
            SnsMethodCalculate.markEndTimeMs("createFullScreenMMPlayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return fullScreenMMVideoView2;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.c();
        }
        this.f155887s.a();
        setKeepScreenOn(false);
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // nt0.g
    public void c3() {
        SnsMethodCalculate.markStartTimeMs("loss", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("loss", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean d(float f16) {
        SnsMethodCalculate.markStartTimeMs("setPlayRate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        if (f16 <= 0.0f) {
            SnsMethodCalculate.markEndTimeMs("setPlayRate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return false;
        }
        this.f155881m = f16;
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("setPlayRate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return false;
        }
        boolean zD = l1Var.d(f16);
        SnsMethodCalculate.markEndTimeMs("setPlayRate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return zD;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.e();
        }
        this.f155887s.a();
        setKeepScreenOn(false);
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public final l1 f() {
        SnsMethodCalculate.markStartTimeMs("createMMPlayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        AdLandingMMVideoView adLandingMMVideoView = new AdLandingMMVideoView(this.f155875d);
        adLandingMMVideoView.setReporter(this);
        adLandingMMVideoView.setIMMVideoViewCallback(this);
        adLandingMMVideoView.setIMMDownloadFinish(this);
        String strG = t0.g();
        w6.v(strG);
        adLandingMMVideoView.setRootPath(strG);
        adLandingMMVideoView.setIOnlineVideoProxy(new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.g());
        SnsMethodCalculate.markEndTimeMs("createMMPlayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return adLandingMMVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.g();
        }
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.g2(str, str2, true);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCacheTimeSec() {
        SnsMethodCalculate.markStartTimeMs("getCacheTimeSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getCacheTimeSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return 0;
        }
        int cacheTimeSec = l1Var.getCacheTimeSec();
        SnsMethodCalculate.markEndTimeMs("getCacheTimeSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return cacheTimeSec;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosMs() {
        SnsMethodCalculate.markStartTimeMs("getCurrPosMs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrPosMs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return 0;
        }
        int currPosMs = l1Var.getCurrPosMs();
        SnsMethodCalculate.markEndTimeMs("getCurrPosMs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return currPosMs;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosSec() {
        SnsMethodCalculate.markStartTimeMs("getCurrPosSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrPosSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return 0;
        }
        int currPosSec = l1Var.getCurrPosSec();
        SnsMethodCalculate.markEndTimeMs("getCurrPosSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return currPosSec;
    }

    public View getInnerVideoView() {
        SnsMethodCalculate.markStartTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var instanceof AdLandingMMVideoView) {
            View innerVideoView = ((AdLandingMMVideoView) l1Var).getInnerVideoView();
            SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return innerVideoView;
        }
        if (!(l1Var instanceof MMVideoView)) {
            SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return null;
        }
        View innerVideoView2 = ((MMVideoView) l1Var).getInnerVideoView();
        SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return innerVideoView2;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getPlayerType() {
        SnsMethodCalculate.markStartTimeMs("getPlayerType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getPlayerType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return 0;
        }
        int playerType = l1Var.getPlayerType();
        SnsMethodCalculate.markEndTimeMs("getPlayerType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return playerType;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getVideoDurationSec() {
        SnsMethodCalculate.markStartTimeMs("getVideoDurationSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            int videoDurationSec = l1Var.getVideoDurationSec();
            SnsMethodCalculate.markEndTimeMs("getVideoDurationSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return videoDurationSec;
        }
        int i16 = this.f155882n;
        SnsMethodCalculate.markEndTimeMs("getVideoDurationSec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        hashCode();
        setKeepScreenOn(false);
        this.f155887s.a();
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.h(str, str2);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x005a A[Catch: all -> 0x006a, TRY_ENTER, TryCatch #1 {all -> 0x006a, blocks: (B:77:0x004a, B:80:0x005a, B:82:0x0061, B:84:0x0065, B:89:0x0073, B:90:0x0097, B:92:0x00a1, B:93:0x00ba, B:87:0x006d, B:94:0x00d1, B:96:0x00d8, B:98:0x00dc, B:101:0x00e7, B:103:0x00ed, B:108:0x0125, B:109:0x013d, B:111:0x0143, B:113:0x014d, B:116:0x0178, B:120:0x01a4, B:99:0x00e1), top: B:131:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d1 A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:77:0x004a, B:80:0x005a, B:82:0x0061, B:84:0x0065, B:89:0x0073, B:90:0x0097, B:92:0x00a1, B:93:0x00ba, B:87:0x006d, B:94:0x00d1, B:96:0x00d8, B:98:0x00dc, B:101:0x00e7, B:103:0x00ed, B:108:0x0125, B:109:0x013d, B:111:0x0143, B:113:0x014d, B:116:0x0178, B:120:0x01a4, B:99:0x00e1), top: B:131:0x004a }] */
    @Override // com.tencent.mm.pluginsdk.ui.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(boolean r10, java.lang.String r11, int r12) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper.i(boolean, java.lang.String, int):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("idkeyStat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
        SnsMethodCalculate.markEndTimeMs("idkeyStat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean isPlaying() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return false;
        }
        boolean zIsPlaying = l1Var.isPlaying();
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return zIsPlaying;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("isLive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var == null) {
            SnsMethodCalculate.markEndTimeMs("isLive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return false;
        }
        boolean zJ = l1Var.j();
        SnsMethodCalculate.markEndTimeMs("isLive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return zJ;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        hashCode();
        setKeepScreenOn(true);
        this.f155887s.c(this);
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.k(str, str2);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("kvStat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        g0.INSTANCE.kvStat(i16, str);
        SnsMethodCalculate.markEndTimeMs("kvStat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public void l() {
        SnsMethodCalculate.markStartTimeMs("startPlayTimer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        e4 e4Var = this.f155889u;
        e4Var.d();
        e4Var.c(1000L, 1000L);
        SnsMethodCalculate.markEndTimeMs("startPlayTimer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public void m() {
        SnsMethodCalculate.markStartTimeMs("stopPlayTimer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        this.f155889u.d();
        SnsMethodCalculate.markEndTimeMs("stopPlayTimer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        m2.j("MicroMsg.AdLandingVideoWrapper", "%d onPrepared", Integer.valueOf(hashCode()));
        h1 h1Var = this.f155877f;
        if (h1Var != null) {
            h1Var.n(str, str2);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        if (this.f155876e == null) {
            SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return false;
        }
        setKeepScreenOn(false);
        this.f155887s.a();
        boolean zPause = this.f155876e.pause();
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return zPause;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean play() {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        if (this.f155876e == null) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
            return false;
        }
        setKeepScreenOn(true);
        this.f155887s.c(this);
        boolean zPlay = this.f155876e.play();
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        return zPlay;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g1
    public void q(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        m2.j("MicroMsg.AdLandingVideoWrapper", "%d onDownloadFinish path [%s] isPlayNow [%b]", Integer.valueOf(hashCode()), str, Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setCover(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setCover", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.setCover(bitmap);
        }
        SnsMethodCalculate.markEndTimeMs("setCover", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setFullDirection(int i16) {
        SnsMethodCalculate.markStartTimeMs("setFullDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.setFullDirection(i16);
        }
        SnsMethodCalculate.markEndTimeMs("setFullDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public void setFullScreen(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        this.f155886r = z16;
        SnsMethodCalculate.markEndTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public void setIMMVideoViewCallback(h1 h1Var) {
        SnsMethodCalculate.markStartTimeMs("setIMMVideoViewCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        this.f155877f = h1Var;
        SnsMethodCalculate.markEndTimeMs("setIMMVideoViewCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setIsShowBasicControls(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsShowBasicControls", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.setIsShowBasicControls(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setIsShowBasicControls", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // android.view.View
    public void setKeepScreenOn(boolean z16) {
        SnsMethodCalculate.markStartTimeMs(x61.t0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        boolean z17 = x8.f182599a;
        super.setKeepScreenOn(z16);
        SnsMethodCalculate.markEndTimeMs(x61.t0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setLoop(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setLoop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        try {
            l1 l1Var = this.f155876e;
            if (l1Var != null) {
                l1Var.setLoop(z16);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLandingVideoWrapper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setLoop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setLoopCompletionCallback(j1 j1Var) {
        SnsMethodCalculate.markStartTimeMs("setLoopCompletionCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        try {
            l1 l1Var = this.f155876e;
            if (l1Var != null) {
                l1Var.setLoopCompletionCallback(j1Var);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLandingVideoWrapper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setLoopCompletionCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setMute(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        this.f155880i = z16;
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.setMute(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public void setNeedPause(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setNeedPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var instanceof AdLandingMMVideoView) {
            ((AdLandingMMVideoView) l1Var).setNeedPause(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setNeedPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("setScaleType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        this.f155879h = k1Var;
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.setScaleType(k1Var);
        }
        SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setVideoFooterView(f1 f1Var) {
        SnsMethodCalculate.markStartTimeMs("setVideoFooterView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        this.f155878g = f1Var;
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.setVideoFooterView(f1Var);
        }
        SnsMethodCalculate.markEndTimeMs("setVideoFooterView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public void setVideoPlayCallback(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setVideoPlayCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        this.f155888t = cVar;
        SnsMethodCalculate.markEndTimeMs("setVideoPlayCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.start();
            setKeepScreenOn(true);
            this.f155887s.c(this);
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
        l1 l1Var = this.f155876e;
        if (l1Var != null) {
            l1Var.stop();
            this.f155887s.a();
            setKeepScreenOn(false);
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper");
    }

    public AdLandingVideoWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f155879h = k1.CONTAIN;
        this.f155880i = false;
        this.f155881m = -1.0f;
        this.f155886r = false;
        this.f155889u = new e4(new b(this), true);
        this.f155875d = context;
        this.f155887s = new nt0.i();
    }
}
