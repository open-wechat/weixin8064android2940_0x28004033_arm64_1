package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar;
import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import wq4.q84;

@tw4.a(19)
/* loaded from: classes4.dex */
public class VideoAdPlayerUI extends MMActivity implements com.tencent.mm.plugin.sns.model.g0, com.tencent.mm.plugin.sns.model.h0 {
    public static final /* synthetic */ int U = 0;
    public String A;

    /* renamed from: J */
    public String f157928J;
    public String L;
    public int M;
    public String N;
    public String P;
    public SnsInfo T;

    /* renamed from: e */
    public nt0.i f157929e;

    /* renamed from: f */
    public VideoPlayView f157930f;

    /* renamed from: g */
    public final mt3.b1 f157931g = new mt3.b1("VideoAdPlayerUI");

    /* renamed from: h */
    public String f157932h = "";

    /* renamed from: i */
    public String f157933i = "";

    /* renamed from: m */
    public String f157934m = "";

    /* renamed from: n */
    public String f157935n = "";

    /* renamed from: o */
    public String f157936o = "";

    /* renamed from: p */
    public String f157937p = "";

    /* renamed from: q */
    public boolean f157938q = false;

    /* renamed from: r */
    public int f157939r = 0;

    /* renamed from: s */
    public String f157940s = "";

    /* renamed from: t */
    public String f157941t = "";

    /* renamed from: u */
    public String f157942u = "";

    /* renamed from: v */
    public String f157943v = "";

    /* renamed from: w */
    public String f157944w = "";

    /* renamed from: x */
    public int f157945x = 0;

    /* renamed from: y */
    public int f157946y = 0;

    /* renamed from: z */
    public String f157947z = "";
    public String B = "";
    public long C = 0;
    public int D = 0;
    public int E = 0;
    public String F = "";
    public String G = "";
    public boolean H = false;
    public boolean I = false;
    public q84 K = null;
    public boolean Q = false;
    public String[] R = null;
    public String[] S = null;

    public static /* synthetic */ mt3.b1 K6(VideoAdPlayerUI videoAdPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        mt3.b1 b1Var = videoAdPlayerUI.f157931g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        return b1Var;
    }

    public static /* synthetic */ boolean L6(VideoAdPlayerUI videoAdPlayerUI, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        videoAdPlayerUI.Q = z16;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        return z16;
    }

    public static /* synthetic */ int M6(VideoAdPlayerUI videoAdPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        int i16 = videoAdPlayerUI.f157939r;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        return i16;
    }

    public final void N6(int i16) {
        SnsMethodCalculate.markStartTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (!this.f157938q) {
            SnsMethodCalculate.markEndTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            return;
        }
        int duration = this.f157930f.getDuration();
        mt3.b1 b1Var = this.f157931g;
        b1Var.e(duration);
        nt3.b bVar = b1Var.f306647i;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        bVar.f314653g = SystemClock.elapsedRealtime();
        nt3.b bVar2 = b1Var.f306647i;
        bVar2.f314652f = i16 == 2 ? 2 : 1;
        bVar2.f314651e = 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "duration  orient " + b1Var.f306647i.f314652f, null);
        SnsMethodCalculate.markEndTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        String str;
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (this.Q) {
            this.f157930f.e(-1);
        }
        mt3.b1 b1Var = this.f157931g;
        if (b1Var != null && (str = this.F) != null && str.length() > 0) {
            b1Var.f();
            Intent intent = new Intent();
            intent.putExtra("KComponentCid", this.F);
            intent.putExtra("KStreamVideoPlayCount", b1Var.f306644f);
            intent.putExtra("KStreamVideoPlayCompleteCount", b1Var.f306645g);
            intent.putExtra("KStreamVideoTotalPlayTimeInMs", b1Var.f306646h);
            setResult(-1, intent);
        }
        super.finish();
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        SnsMethodCalculate.markStartTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (this.I) {
            SnsMethodCalculate.markEndTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            return 0;
        }
        SnsMethodCalculate.markEndTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        return 4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        return R.layout.d3o;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        String str;
        String str2;
        String str3;
        int i18;
        String str4;
        String str5;
        Iterator it;
        String str6;
        String str7;
        String str8;
        String str9 = "onActivityResult";
        String str10 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI";
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        String str11 = "MicroMsg.VideoPlayerUI";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "onActivityResult %d", Integer.valueOf(i16));
        int i19 = -1;
        if (4097 != i16) {
            str = "onActivityResult";
            str2 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI";
        } else if (-1 == i17) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            String str12 = ",";
            Iterator it5 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")).iterator();
            while (it5.hasNext()) {
                String str13 = (String) it5.next();
                com.tencent.mm.sdk.platformtools.m2.j(str11, "send sight to %s", str13);
                SnsMethodCalculate.markStartTimeMs("sendAppMsg", str10);
                rn0.q qVar = new rn0.q();
                qVar.f347423f = this.f157940s;
                qVar.f347435i = 4;
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.K.f408102g)) {
                    qVar.f347439j = this.K.f408126x;
                } else {
                    qVar.f347439j = this.K.f408102g;
                }
                qVar.f347499y = com.tencent.mm.sdk.platformtools.x8.K0(this.K.B) ? this.K.f408104i : this.K.B;
                q84 q84Var = this.K;
                qVar.X1 = q84Var.f408126x;
                qVar.Y1 = q84Var.A;
                qVar.Z1 = this.f157940s;
                qVar.f347410b2 = this.f157942u;
                qVar.f347406a2 = this.f157941t;
                qVar.f347414c2 = this.f157936o;
                qVar.f347418d2 = this.f157943v;
                qVar.f347422e2 = this.f157944w;
                qVar.V1 = this.f157928J;
                byte[] bArrO = com.tencent.mm.vfs.w6.O(this.f157933i, 0, i19);
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(bArrO != null ? bArrO.length : 0);
                com.tencent.mm.sdk.platformtools.m2.j(str11, "read buf size %d", objArr);
                if (rn0.d1.a() != null) {
                    ((ww.w0) rn0.d1.a()).getClass();
                    i18 = 0;
                    str3 = "sendAppMsg";
                    com.tencent.mm.pluginsdk.model.app.t0.I(qVar, "", "", str13, "", bArrO);
                } else {
                    str3 = "sendAppMsg";
                    i18 = 0;
                }
                if (this.M != 0) {
                    nt3.b bVar = this.f157931g.f306647i;
                    int iElapsedRealtime = bVar.f314649c;
                    if (this.Q) {
                        long j16 = bVar.f314653g;
                        if (j16 != 0) {
                            iElapsedRealtime += (int) ((SystemClock.elapsedRealtime() - j16) / 1000);
                        }
                    }
                    com.tencent.mm.modelstat.u uVar = new com.tencent.mm.modelstat.u(13228, "1,3," + iElapsedRealtime + str12 + this.N + str12 + this.P + str12 + com.tencent.mm.sdk.platformtools.x8.i1() + str12 + this.L + str12 + this.f157939r, (int) com.tencent.mm.sdk.platformtools.x8.i1());
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(uVar);
                }
                SnsMethodCalculate.markEndTimeMs(str3, str10);
                ((b45.u5) p53.s1.a()).ma(stringExtra2, str13);
                if (this.f157938q) {
                    pw3.x0.x0(new SnsAdClick(0, 6, this.T.field_snsId, 12, 0));
                }
                if (this.f157946y != 0) {
                    boolean zE4 = com.tencent.mm.storage.d3.E4(str13);
                    it = it5;
                    str6 = str11;
                    str7 = stringExtra2;
                    str8 = str12;
                    str4 = str9;
                    str5 = str10;
                    mt3.s1.e(zE4 ? mt3.p1.Chatroom : mt3.p1.Chat, this.f157944w, this.f157943v, this.f157945x, this.f157946y, this.f157947z, this.A, this.B, this.C, this.D, this.E, zE4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str13) : i18);
                } else {
                    str4 = str9;
                    str5 = str10;
                    it = it5;
                    str6 = str11;
                    str7 = stringExtra2;
                    str8 = str12;
                }
                it5 = it;
                str11 = str6;
                stringExtra2 = str7;
                str12 = str8;
                str9 = str4;
                str10 = str5;
                i19 = -1;
            }
            str = str9;
            str2 = str10;
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.fw6), null, this, null, null);
        } else {
            str = "onActivityResult";
            str2 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI";
            if (this.f157938q) {
                pw3.x0.x0(new SnsAdClick(0, 6, this.T.field_snsId, 13, 0));
            }
        }
        if (4098 == i16) {
            int i26 = this.f157946y;
            if (i26 != 0) {
                mt3.s1.e(mt3.p1.Sns, this.f157944w, this.f157943v, this.f157945x, i26, this.f157947z, this.A, this.B, this.C, this.D, this.E, 0);
            }
            if (-1 == i17) {
                if (this.f157938q) {
                    pw3.x0.x0(new SnsAdClick(0, 6, this.T.field_snsId, 15, 0));
                }
            } else if (this.f157938q) {
                pw3.x0.x0(new SnsAdClick(0, 6, this.T.field_snsId, 16, 0));
            }
        }
        super.onActivityResult(i16, i17, intent);
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        super.onConfigurationChanged(configuration);
        VideoPlayView videoPlayView = this.f157930f;
        videoPlayView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayView", "onConfigurationChanged " + configuration.orientation + " " + videoPlayView.G, null);
        int i16 = videoPlayView.G;
        int i17 = configuration.orientation;
        if (i16 != i17) {
            if (i17 == 1) {
                videoPlayView.i(1);
            } else {
                videoPlayView.i(2);
            }
            int i18 = configuration.orientation;
            videoPlayView.G = i18;
            if (i18 == 2) {
                View view = videoPlayView.f152764p;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "updateConfig", "(Landroid/content/res/Configuration;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "updateConfig", "(Landroid/content/res/Configuration;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        N6(configuration.orientation);
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VideoPlayView videoPlayView;
        ImageView imageView;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        super.onCreate(bundle);
        hideTitleView();
        if (com.tencent.mm.ui.oj.u(getContext(), false)) {
            getController().q0(getResources().getColor(R.color.bk));
        }
        this.R = new String[]{getString(R.string.j8t), getString(R.string.j8u), getString(R.string.j8r)};
        this.S = new String[]{getString(R.string.j8t), getString(R.string.j8u)};
        String stringExtra = getIntent().getStringExtra("KSta_SnSId");
        this.T = com.tencent.mm.plugin.sns.model.l4.ic().g1("" + pw3.x0.E0(stringExtra));
        this.f157929e = new nt0.i();
        tv0.w.f(getIntent());
        this.f157932h = getIntent().getStringExtra("KFullVideoPath");
        this.f157934m = getIntent().getStringExtra("KStremVideoUrl");
        this.f157936o = getIntent().getStringExtra("KThumUrl");
        this.f157937p = getIntent().getStringExtra("KMediaId");
        this.f157938q = getIntent().getBooleanExtra("KFromTimeLine", false);
        this.f157935n = getIntent().getStringExtra("KUrl");
        String stringExtra2 = getIntent().getStringExtra("KMediaTitle");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f157940s = stringExtra2;
        this.f157939r = getIntent().getIntExtra("KMediaVideoTime", 0);
        this.H = getIntent().getBooleanExtra("KBlockFav", false);
        this.I = getIntent().getBooleanExtra("ForceLandscape", false);
        this.f157941t = getIntent().getStringExtra("StreamWording");
        this.f157942u = getIntent().getStringExtra("StremWebUrl");
        this.F = getIntent().getStringExtra("KComponentCid");
        this.f157943v = getIntent().getStringExtra("KSta_StremVideoAduxInfo");
        this.f157944w = getIntent().getStringExtra("KSta_StremVideoPublishId");
        this.f157945x = getIntent().getIntExtra("KSta_SourceType", 0);
        this.f157946y = getIntent().getIntExtra("KSta_Scene", 0);
        this.f157947z = getIntent().getStringExtra("KSta_FromUserName");
        this.A = getIntent().getStringExtra("KSta_ChatName");
        this.B = getIntent().getStringExtra("KSta_SnSId");
        this.C = getIntent().getLongExtra("KSta_MsgId", 0L);
        this.D = getIntent().getIntExtra("KSta_FavID", 0);
        this.E = getIntent().getIntExtra("KSta_ChatroomMembercount", 0);
        this.f157928J = getIntent().getStringExtra("KSta_SnsStatExtStr");
        String stringExtra3 = getIntent().getStringExtra("KViewId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.G = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("ReportArgs");
        this.L = stringExtra4 != null ? stringExtra4 : "";
        int intExtra = getIntent().getIntExtra("NeedReportData", 0);
        this.M = intExtra;
        if (intExtra != 0) {
            com.tencent.mm.sdk.platformtools.i0 i0Var = com.tencent.mm.sdk.platformtools.v0.f182545a;
            this.N = i0Var.e(false);
            this.P = i0Var.d(false);
        }
        q84 q84Var = new q84();
        this.K = q84Var;
        q84Var.f408104i = this.f157936o;
        q84Var.f408126x = this.f157934m;
        q84Var.f408099d = this.f157937p;
        q84Var.f408102g = this.f157935n;
        q84Var.f408103h = 1;
        q84Var.A = this.f157939r;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        mt3.b1 b1Var = this.f157931g;
        b1Var.f306642d = jElapsedRealtime;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "init streamvideo " + this.K.f408099d + " attachurl:" + this.K.f408126x + " videoattachTotalTime:" + this.K.A + " streamvideowording: " + this.f157941t + " streamvideoweburl: " + this.f157942u + " mediaTitle: " + this.f157940s + " thumburl " + this.f157936o + " streamvideoaduxinfo " + this.f157943v + " streamvideopublishid " + this.f157944w, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157932h)) {
            this.f157932h = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), this.K.f408099d) + pw3.x0.K(this.K);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157933i) || !com.tencent.mm.vfs.w6.k(this.f157933i)) {
            String str = "attach" + this.K.f408099d;
            this.f157933i = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), str) + pw3.x0.X(str);
        }
        boolean zK = com.tencent.mm.vfs.w6.k(this.f157933i);
        com.tencent.mm.storage.w6 w6Var = com.tencent.mm.storage.w6.f183865k;
        if (!zK) {
            try {
                q84 q84Var2 = new q84();
                q84Var2.parseFrom(this.K.toByteArray());
                q84Var2.f408099d = "attach" + q84Var2.f408099d;
                pw3.q0 q0Var = new pw3.q0(this.K);
                q0Var.d(1);
                q0Var.e(this.K.f408099d);
                com.tencent.mm.plugin.sns.model.l4.Zb().d(q84Var2, 7, q0Var, w6Var);
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoPlayerUI", "error for download thumb", null);
            }
            getWindow().addFlags(128);
        }
        VideoPlayView videoPlayView2 = (VideoPlayView) findViewById(R.id.ozu);
        this.f157930f = videoPlayView2;
        AdVideoPlayerLoadingBar adVideoPlayerLoadingBar = new AdVideoPlayerLoadingBar(getContext());
        videoPlayView2.getClass();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = videoPlayView2.getContext().getResources().getDimensionPixelSize(R.dimen.i1);
        videoPlayView2.f152762n = adVideoPlayerLoadingBar;
        videoPlayView2.f152761m.setPlayProgressCallback(true);
        videoPlayView2.addView((View) videoPlayView2.f152762n, layoutParams);
        videoPlayView2.f152762n.setIplaySeekCallback(new oq3.w(videoPlayView2));
        videoPlayView2.f152762n.setOnPlayButtonClickListener(new oq3.x(videoPlayView2));
        videoPlayView2.f152762n.setIsPlay(videoPlayView2.f152761m.isPlaying());
        Object obj = videoPlayView2.f152762n;
        if (obj != null) {
            View view = (View) obj;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "addProgressBarView", "(Lcom/tencent/mm/plugin/sight/decode/ui/IVideoPlayProgressBar;Landroid/widget/RelativeLayout$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "addProgressBarView", "(Lcom/tencent/mm/plugin/sight/decode/ui/IVideoPlayProgressBar;Landroid/widget/RelativeLayout$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        adVideoPlayerLoadingBar.a(0);
        this.f157930f.setVideoPlayViewEvent(new py(this));
        this.f157930f.setVideoTotalTime(this.K.A);
        if (com.tencent.mm.vfs.w6.k(this.f157932h)) {
            b1Var.f306640b = 1;
            this.f157930f.setVideoPath(this.f157932h);
        } else {
            this.f157930f.f152758g.setVisibility(0);
            this.f157930f.setIsDownloading(true);
            com.tencent.mm.plugin.sns.model.l4.Zb().d(this.K, 6, null, w6Var);
        }
        this.f157930f.setLeftButtonOnClickListener(new qy(this));
        this.f157930f.setRightButtonOnCliclListener(new sy(this));
        VideoPlayView videoPlayView3 = this.f157930f;
        String str2 = this.f157941t;
        uy uyVar = new uy(this);
        videoPlayView3.f152766r = str2;
        videoPlayView3.f152765q.setText(str2);
        videoPlayView3.f152765q.setOnClickListener(uyVar);
        this.f157930f.c();
        if (getIntent().getIntExtra("ShareBtnHidden", 0) != 0 && (imageView = (videoPlayView = this.f157930f).f152769u) != null) {
            videoPlayView.f152770v = false;
            imageView.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        super.onDestroy();
        getWindow().clearFlags(128);
        int i16 = this.f157946y;
        if (i16 != 0) {
            mt3.s1.b(mt3.n1.LeaveCompleteVideo, this.f157944w, this.f157943v, this.f157945x, i16, this.f157947z, this.A, this.B, this.C, this.D, this.E);
        }
        SnsMethodCalculate.markStartTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        boolean z16 = this.f157938q;
        mt3.b1 b1Var = this.f157931g;
        if (z16) {
            SnsInfo snsInfo = this.T;
            int adRecSrc = snsInfo == null ? 0 : snsInfo.getAdRecSrc();
            if (this.T == null) {
                SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            } else {
                String strD = b1Var.d();
                int i17 = b1Var.f306641c;
                long j16 = i17 - b1Var.f306643e;
                if (j16 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoPlayerUI", "reportVideo minus staytime found! totaltime[%d], offscreenTime[%ld]", Integer.valueOf(i17), Long.valueOf(b1Var.f306643e));
                    j16 = b1Var.f306641c;
                }
                int i18 = (int) j16;
                ADInfo adInfo = this.T.getAdInfo();
                String str = adInfo == null ? "" : adInfo.waidPkg;
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new mt3.l0(this.G, 6, 2, b1Var.f306641c, null, null, 2, strD, -1, adRecSrc, i18, i18, 0, this.T.getAdSnsInfo().getTimelineRemindInfoSourceInfo(), this.T.getAdSnsInfo().getTimelineRemindInfoSelfInfo(), str));
                SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        }
        SnsMethodCalculate.markStartTimeMs("exitCgiReport", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (this.M != 0) {
            nt3.b bVar = b1Var.f306647i;
            int iElapsedRealtime = bVar.f314649c;
            if (this.Q) {
                long j17 = bVar.f314653g;
                if (j17 != 0) {
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    iElapsedRealtime += (int) ((SystemClock.elapsedRealtime() - j17) / 1000);
                }
            }
            com.tencent.mm.modelstat.u uVar = new com.tencent.mm.modelstat.u(13228, "1,2," + iElapsedRealtime + "," + this.N + "," + this.P + "," + com.tencent.mm.sdk.platformtools.x8.i1() + "," + this.L + "," + this.f157939r, (int) com.tencent.mm.sdk.platformtools.x8.i1());
            rg0.j1.i();
            rg0.j1.n().f345592b.g(uVar);
        }
        SnsMethodCalculate.markEndTimeMs("exitCgiReport", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        setResult(-1, getIntent().putExtra("key_activity_browse_time", getActivityBrowseTimeMs()));
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        super.onPause();
        int i16 = getResources().getConfiguration().orientation;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "onpause  " + i16, null);
        N6(i16);
        VideoPlayView videoPlayView = this.f157930f;
        if (videoPlayView != null && videoPlayView.isPlaying()) {
            this.f157930f.e(-1);
        }
        if (this.f157930f != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "onDetach", null);
            this.f157930f.onDetach();
        }
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = com.tencent.mm.plugin.sns.model.l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("removeSightDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
        ((HashSet) m0VarZb.f154690k).remove(this);
        SnsMethodCalculate.markEndTimeMs("removeSightDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
        com.tencent.mm.plugin.sns.model.l4.Zb().w(this);
        mt3.b1 b1Var = this.f157931g;
        if (b1Var != null) {
            b1Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        super.onResume();
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = com.tencent.mm.plugin.sns.model.l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("addSightDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
        ((HashSet) m0VarZb.f154690k).add(this);
        SnsMethodCalculate.markEndTimeMs("addSightDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
        com.tencent.mm.plugin.sns.model.l4.Zb().c(this);
        mt3.b1 b1Var = this.f157931g;
        if (b1Var != null) {
            b1Var.c();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        q84 q84Var;
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "onSightFinish " + str, null);
        this.f157930f.setIsDownloading(false);
        this.f157930f.setVideoPath(this.f157932h);
        VideoPlayView videoPlayView = this.f157930f;
        videoPlayView.f(videoPlayView.getLastProgresstime());
        this.f157930f.setLoop(false);
        if (this.f157938q && !com.tencent.mm.sdk.platformtools.x8.K0(str) && (q84Var = this.K) != null && str.equals(q84Var.f408099d) && com.tencent.mm.vfs.w6.k(this.f157932h)) {
            this.f157931g.f306640b = 1;
        }
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
    }
}
