package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.Iterator;
import wq4.q84;

@tw4.a(35)
/* loaded from: classes4.dex */
public class SnsAdStreamVideoPlayUI extends MMActivity implements com.tencent.mm.pluginsdk.ui.h1, com.tencent.mm.pluginsdk.ui.g1, com.tencent.mm.pluginsdk.ui.i1 {
    public static final /* synthetic */ int L = 0;
    public String A;
    public long B;
    public int C;
    public int D;
    public boolean E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public SnsInfo f157032J;
    public int K;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f157033e;

    /* renamed from: f, reason: collision with root package name */
    public SnsAdStreamVideoView f157034f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f157035g;

    /* renamed from: h, reason: collision with root package name */
    public String f157036h;

    /* renamed from: i, reason: collision with root package name */
    public String f157037i;

    /* renamed from: m, reason: collision with root package name */
    public String f157038m;

    /* renamed from: n, reason: collision with root package name */
    public String f157039n;

    /* renamed from: o, reason: collision with root package name */
    public String f157040o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f157041p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f157042q;

    /* renamed from: r, reason: collision with root package name */
    public String f157043r;

    /* renamed from: s, reason: collision with root package name */
    public final mt3.b1 f157044s = new mt3.b1("SnsAdStreamVideoPlayUI");

    /* renamed from: t, reason: collision with root package name */
    public String f157045t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f157046u;

    /* renamed from: v, reason: collision with root package name */
    public String f157047v;

    /* renamed from: w, reason: collision with root package name */
    public int f157048w;

    /* renamed from: x, reason: collision with root package name */
    public int f157049x;

    /* renamed from: y, reason: collision with root package name */
    public String f157050y;

    /* renamed from: z, reason: collision with root package name */
    public String f157051z;

    public static /* synthetic */ SnsAdStreamVideoView K6(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsAdStreamVideoView snsAdStreamVideoView = snsAdStreamVideoPlayUI.f157034f;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        return snsAdStreamVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "%s video ended", str2);
        this.f157044s.f306647i.f314648b++;
        this.f157034f.stop();
        SnsAdStreamVideoView snsAdStreamVideoView = this.f157034f;
        snsAdStreamVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("showThumbView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        snsAdStreamVideoView.f179443h.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("showThumbView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        SnsAdStreamVideoView snsAdStreamVideoView2 = this.f157034f;
        snsAdStreamVideoView2.getClass();
        SnsMethodCalculate.markStartTimeMs("stopHideSeekBarTimer", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        snsAdStreamVideoView2.H1.d();
        SnsMethodCalculate.markEndTimeMs("stopHideSeekBarTimer", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        this.f157034f.setIsShowBasicControls(true);
        SnsMethodCalculate.markEndTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markStartTimeMs("stopPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "stop play", null);
        this.f157034f.c();
        this.f157034f.k0();
        com.tencent.mm.plugin.sns.model.l4.Zb().x(this.f157040o, null);
        SnsMethodCalculate.markEndTimeMs("stopPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        mt3.b1 b1Var = this.f157044s;
        if (b1Var != null && (str2 = this.f157045t) != null && str2.length() > 0) {
            b1Var.f();
            Intent intent = new Intent();
            intent.putExtra("KComponentCid", this.f157045t);
            intent.putExtra("KStreamVideoPlayCount", b1Var.f306644f);
            intent.putExtra("KStreamVideoPlayCompleteCount", b1Var.f306645g);
            intent.putExtra("KStreamVideoTotalPlayTimeInMs", b1Var.f306646h);
            setResult(-1, intent);
        }
        int i16 = this.f157049x;
        if (i16 != 0) {
            str = "finish";
            mt3.s1.b(mt3.n1.LeaveCompleteVideo, this.f157047v, this.f157046u, this.f157048w, i16, this.f157050y, this.f157051z, this.A, this.B, this.C, this.D);
        } else {
            str = "finish";
        }
        if (this.E) {
            SnsMethodCalculate.markStartTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsInfo snsInfo = this.f157032J;
            int adRecSrc = snsInfo == null ? 0 : snsInfo.getAdRecSrc();
            if (this.f157032J == null) {
                SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            } else {
                String strD = b1Var.d();
                int i17 = b1Var.f306641c;
                long j16 = i17 - b1Var.f306643e;
                if (j16 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdStreamVideoPlayUI", "reportVideo minus staytime found! totaltime[%d], offscreenTime[%ld]", Integer.valueOf(i17), Long.valueOf(b1Var.f306643e));
                    j16 = b1Var.f306641c;
                }
                int i18 = (int) j16;
                ADInfo adInfo = this.f157032J.getAdInfo();
                String str3 = adInfo == null ? "" : adInfo.waidPkg;
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new mt3.l0(this.G, 6, 2, b1Var.f306641c, null, null, 2, strD, -1, adRecSrc, i18, i18, 0, this.f157032J.getAdSnsInfo().getTimelineRemindInfoSourceInfo(), this.f157032J.getAdSnsInfo().getTimelineRemindInfoSelfInfo(), str3));
                SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            }
        }
        super.finish();
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        SnsMethodCalculate.markStartTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        if (this.f157041p) {
            SnsMethodCalculate.markEndTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            return 0;
        }
        SnsMethodCalculate.markEndTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        return 4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        return R.layout.cqc;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        nt3.b bVar = this.f157044s.f306647i;
        int i16 = bVar.f314649c;
        long j16 = bVar.f314653g;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        bVar.f314649c = i16 + ((int) (SystemClock.elapsedRealtime() - j16));
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("idkeyStat", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("idkeyStat", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Bitmap bitmapF;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        this.f157033e = (FrameLayout) findViewById(R.id.m7j);
        this.f157034f = (SnsAdStreamVideoView) findViewById(R.id.p0x);
        this.f157033e.setOnClickListener(new zd(this));
        this.f157033e.setPadding(0, 0, 0, com.tencent.mm.ui.oj.j(this));
        this.f157035g = (TextView) findViewById(R.id.mva);
        if (com.tencent.mm.sdk.platformtools.x8.N0(this.H, this.I)) {
            this.f157035g.setVisibility(8);
        } else {
            this.f157035g.setVisibility(0);
            this.f157035g.setText(this.H);
            this.f157035g.setOnClickListener(new ae(this));
        }
        SnsMethodCalculate.markStartTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        this.f157034f.setReporter(this);
        this.f157034f.setIMMVideoViewCallback(this);
        this.f157034f.setIMMDownloadFinish(this);
        this.f157034f.setRootPath(com.tencent.mm.plugin.sns.model.l4.Db());
        this.f157034f.i(false, this.f157037i, 0);
        this.f157034f.setScaleType(com.tencent.mm.pluginsdk.ui.k1.CONTAIN);
        this.f157034f.setIOnlineVideoProxy(new com.tencent.mm.plugin.sns.model.g4());
        SnsMethodCalculate.markEndTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markStartTimeMs("initThumb", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157039n) || !com.tencent.mm.vfs.w6.k(this.f157039n) || (bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f157039n, null)) == null) {
            String str = "attach" + this.f157040o;
            String strD = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.Db(), str);
            String strX = pw3.x0.X(str);
            String str2 = strD + strX;
            this.f157039n = str2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "try download thumb img %s, save to %s", this.f157040o, str2);
            String str3 = this.f157039n;
            String str4 = this.f157038m;
            q84 q84VarG = tv0.y.g(str3, 2, str4, str4, 1, 1, "");
            pw3.q0 q0Var = new pw3.q0(q84VarG);
            q0Var.d(3);
            q0Var.e(q84VarG.f408099d);
            com.tencent.mm.plugin.sns.model.l4.Zb().c(new be(this, q84VarG.f408099d));
            com.tencent.mm.plugin.sns.model.m0 m0VarZb = com.tencent.mm.plugin.sns.model.l4.Zb();
            com.tencent.mm.storage.w6 w6VarD = com.tencent.mm.storage.w6.d();
            w6VarD.f183871b = (int) (System.currentTimeMillis() / 1000);
            m0VarZb.g(q84VarG, 8, q0Var, w6VarD, strD, strX);
            SnsMethodCalculate.markEndTimeMs("initThumb", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        } else {
            this.f157034f.setCover(bitmapF);
            SnsMethodCalculate.markEndTimeMs("initThumb", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        }
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "start play", null);
        if (!this.f157034f.isPlaying()) {
            if (this.f157034f.getCurrPosSec() == this.f157034f.getVideoDurationSec()) {
                SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                SnsAdStreamVideoView snsAdStreamVideoView = this.f157034f;
                if (snsAdStreamVideoView != null) {
                    snsAdStreamVideoView.a(0, true);
                }
                SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            } else {
                int currPosSec = this.f157034f.getCurrPosSec();
                SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                SnsAdStreamVideoView snsAdStreamVideoView2 = this.f157034f;
                if (snsAdStreamVideoView2 != null) {
                    snsAdStreamVideoView2.a(currPosSec, true);
                }
                SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            }
            this.f157034f.start();
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsAdStreamVideoView snsAdStreamVideoView = this.f157034f;
        snsAdStreamVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("hideThumbView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        snsAdStreamVideoView.f179443h.setVisibility(4);
        SnsMethodCalculate.markEndTimeMs("hideThumbView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        SnsMethodCalculate.markEndTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("kvStat", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("kvStat", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "%s prepared, video total time %d", str2, Integer.valueOf(this.f157034f.getVideoDurationSec()));
        this.f157034f.k0();
        if (this.K == 0) {
            this.K = this.f157034f.getVideoDurationSec();
        }
        mt3.b1 b1Var = this.f157044s;
        b1Var.f306647i.f314652f = getResources().getConfiguration().orientation == 2 ? 2 : 1;
        nt3.b bVar = b1Var.f306647i;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        bVar.f314653g = SystemClock.elapsedRealtime();
        nt3.b bVar2 = b1Var.f306647i;
        bVar2.f314651e = 2;
        bVar2.f314649c = 0;
        bVar2.f314647a++;
        bVar2.f314653g = SystemClock.elapsedRealtime();
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        String str;
        String str2;
        int i18;
        String str3;
        String str4;
        String str5;
        Iterator it;
        String str6;
        String str7 = "onActivityResult";
        String str8 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI";
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        int i19 = -1;
        if (999 != i16) {
            str = "onActivityResult";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI";
        } else if (-1 == i17) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            Iterator it5 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")).iterator();
            while (it5.hasNext()) {
                String str9 = (String) it5.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "send sight to %s", str9);
                SnsMethodCalculate.markStartTimeMs("sendAppMsg", str8);
                rn0.q qVar = new rn0.q();
                qVar.f347423f = this.f157043r;
                qVar.f347435i = 4;
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157036h)) {
                    qVar.f347439j = this.f157037i;
                } else {
                    qVar.f347439j = this.f157036h;
                }
                String str10 = this.f157038m;
                qVar.f347499y = str10;
                qVar.X1 = this.f157037i;
                qVar.Y1 = this.K;
                qVar.Z1 = this.f157043r;
                qVar.f347410b2 = this.I;
                qVar.f347406a2 = this.H;
                qVar.f347414c2 = str10;
                qVar.f347418d2 = this.f157046u;
                qVar.f347422e2 = this.f157047v;
                qVar.V1 = this.F;
                byte[] bArrO = com.tencent.mm.vfs.w6.O(this.f157039n, 0, i19);
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(bArrO == null ? 0 : bArrO.length);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "read buf size %d", objArr);
                if (rn0.d1.a() != null) {
                    ((ww.w0) rn0.d1.a()).getClass();
                    i18 = 0;
                    str3 = "sendAppMsg";
                    com.tencent.mm.pluginsdk.model.app.t0.I(qVar, "", "", str9, "", bArrO);
                } else {
                    i18 = 0;
                    str3 = "sendAppMsg";
                }
                SnsMethodCalculate.markEndTimeMs(str3, str8);
                ((b45.u5) p53.s1.a()).ma(stringExtra2, str9);
                if (this.E) {
                    pw3.x0.x0(new SnsAdClick(0, 6, this.f157032J.field_snsId, 12, 0));
                }
                if (this.f157049x != 0) {
                    boolean zE4 = com.tencent.mm.storage.d3.E4(str9);
                    str4 = str7;
                    str5 = str8;
                    it = it5;
                    str6 = stringExtra2;
                    mt3.s1.e(zE4 ? mt3.p1.Chatroom : mt3.p1.Chat, this.f157047v, this.f157046u, this.f157048w, this.f157049x, this.f157050y, this.f157051z, this.A, this.B, this.C, this.D, zE4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str9) : i18);
                } else {
                    str4 = str7;
                    str5 = str8;
                    it = it5;
                    str6 = stringExtra2;
                }
                str7 = str4;
                str8 = str5;
                it5 = it;
                stringExtra2 = str6;
                i19 = -1;
            }
            str = str7;
            str2 = str8;
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.fw6), null, this, null, null);
        } else {
            str = "onActivityResult";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI";
            if (this.E) {
                pw3.x0.x0(new SnsAdClick(0, 6, this.f157032J.field_snsId, 13, 0));
            }
        }
        if (998 == i16) {
            int i26 = this.f157049x;
            if (i26 != 0) {
                mt3.s1.e(mt3.p1.Sns, this.f157047v, this.f157046u, this.f157048w, i26, this.f157050y, this.f157051z, this.A, this.B, this.C, this.D, 0);
            }
            if (-1 == i17) {
                if (this.E) {
                    pw3.x0.x0(new SnsAdClick(0, 6, this.f157032J.field_snsId, 15, 0));
                }
            } else if (this.E) {
                pw3.x0.x0(new SnsAdClick(0, 6, this.f157032J.field_snsId, 16, 0));
            }
        }
        super.onActivityResult(i16, i17, intent);
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        super.onCreate(bundle);
        this.f157036h = getIntent().getStringExtra("KUrl");
        this.f157037i = getIntent().getStringExtra("KStremVideoUrl");
        this.f157038m = getIntent().getStringExtra("KThumUrl");
        this.f157039n = getIntent().getStringExtra("KThumbPath");
        this.f157040o = getIntent().getStringExtra("KMediaId");
        this.f157041p = getIntent().getBooleanExtra("ForceLandscape", false);
        this.f157042q = getIntent().getBooleanExtra("KBlockFav", false);
        String stringExtra = getIntent().getStringExtra("KMediaTitle");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f157043r = stringExtra;
        this.K = getIntent().getIntExtra("KMediaVideoTime", 0);
        String stringExtra2 = getIntent().getStringExtra("KSta_SnSId");
        this.f157032J = com.tencent.mm.plugin.sns.model.l4.ic().g1("" + pw3.x0.E0(stringExtra2));
        this.E = getIntent().getBooleanExtra("KFromTimeLine", false);
        this.f157044s.f306642d = SystemClock.elapsedRealtime();
        this.f157045t = getIntent().getStringExtra("KComponentCid");
        this.f157046u = getIntent().getStringExtra("KSta_StremVideoAduxInfo");
        this.f157047v = getIntent().getStringExtra("KSta_StremVideoPublishId");
        this.f157048w = getIntent().getIntExtra("KSta_SourceType", 0);
        this.f157049x = getIntent().getIntExtra("KSta_Scene", 0);
        this.f157050y = getIntent().getStringExtra("KSta_FromUserName");
        this.f157051z = getIntent().getStringExtra("KSta_ChatName");
        this.A = getIntent().getStringExtra("KSta_SnSId");
        this.B = getIntent().getLongExtra("KSta_MsgId", 0L);
        this.C = getIntent().getIntExtra("KSta_FavID", 0);
        this.D = getIntent().getIntExtra("KSta_ChatroomMembercount", 0);
        this.F = getIntent().getStringExtra("KSta_SnsStatExtStr");
        String stringExtra3 = getIntent().getStringExtra("KViewId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.G = stringExtra3;
        this.H = getIntent().getStringExtra("StreamWording");
        this.I = getIntent().getStringExtra("StremWebUrl");
        setMMTitle("");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        i1Var.f198461i = new ud(this);
        i1Var.f198469q = new vd(this);
        i1Var.f198453d = new wd(this);
        addIconOptionMenu(1001, R.drawable.bud, new xd(this, i1Var));
        setBackBtn(new yd(this), R.drawable.buc);
        SnsMethodCalculate.markStartTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        getWindow().getDecorView().setSystemUiVisibility(1792);
        SnsMethodCalculate.markEndTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        setActionbarColor(getResources().getColor(R.color.a9e));
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        initView();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        if (i16 != 4) {
            SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            return false;
        }
        finish();
        SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        super.onResume();
        mt3.b1 b1Var = this.f157044s;
        if (b1Var != null) {
            b1Var.c();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        super.onStop();
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "pause play", null);
        this.f157034f.pause();
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        boolean z16 = this.E;
        mt3.b1 b1Var = this.f157044s;
        if (z16) {
            int i16 = getResources().getConfiguration().orientation;
            SnsMethodCalculate.markStartTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            b1Var.e(this.f157034f.getCurrPosSec());
            nt3.b bVar = b1Var.f306647i;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            bVar.f314653g = SystemClock.elapsedRealtime();
            nt3.b bVar2 = b1Var.f306647i;
            bVar2.f314652f = i16 == 2 ? 2 : 1;
            bVar2.f314651e = 2;
            SnsMethodCalculate.markEndTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        }
        if (b1Var != null) {
            b1Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.g1
    public void q(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "%s download finish", str);
        this.f157044s.f306640b = 1;
        SnsMethodCalculate.markEndTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markEndTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
    }
}
