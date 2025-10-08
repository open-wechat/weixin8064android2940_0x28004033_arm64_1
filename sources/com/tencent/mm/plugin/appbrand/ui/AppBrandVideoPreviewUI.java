package com.tencent.mm.plugin.appbrand.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoWrapper;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AppBrandVideoViewControlBar;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import org.json.JSONException;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/AppBrandVideoPreviewUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lrn0/i1;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class AppBrandVideoPreviewUI extends MMActivity implements rn0.i1 {

    /* renamed from: f, reason: collision with root package name */
    public String f84241f;

    /* renamed from: g, reason: collision with root package name */
    public AppBrandVideoView f84242g;

    /* renamed from: m, reason: collision with root package name */
    public Bundle f84245m;

    /* renamed from: u, reason: collision with root package name */
    public AppBrandVideoViewControlBar f84253u;

    /* renamed from: v, reason: collision with root package name */
    public int f84254v;

    /* renamed from: w, reason: collision with root package name */
    public int f84255w;

    /* renamed from: e, reason: collision with root package name */
    public final String f84240e = "MicroMsg.AppBrandVideoPreviewUI";

    /* renamed from: h, reason: collision with root package name */
    public String f84243h = "";

    /* renamed from: i, reason: collision with root package name */
    public Integer f84244i = 0;

    /* renamed from: n, reason: collision with root package name */
    public Integer f84246n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f84247o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f84248p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f84249q = "";

    /* renamed from: r, reason: collision with root package name */
    public Long f84250r = -1L;

    /* renamed from: s, reason: collision with root package name */
    public String f84251s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f84252t = "";

    @Override // rn0.i1
    public boolean C3() {
        return false;
    }

    public final void K6(int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(com.tencent.mm.storage.d3.E4(this.f84251s) ? 2 : 1);
        objArr[1] = this.f84249q;
        objArr[2] = Integer.valueOf(i16);
        objArr[3] = 1;
        g0Var.c(17608, objArr);
    }

    @Override // rn0.i1
    public void d2(rn0.h1 h1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f84240e, "hy: doInBackground do job: %s", h1Var);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44210hk;
    }

    @Override // rn0.i1
    public void o6(rn0.h1 h1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f84240e, "hy: fail do job: %s", h1Var);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        boolean z16;
        Long l16;
        AppBrandVideoViewControlBar appBrandVideoViewControlBar;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        ((e50.i) ((f50.l) bv4.n0.c(f50.l.class))).getClass();
        s63.d.f352260a = true;
        getWindow().setNavigationBarColor(-16777216);
        getWindow().setStatusBarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new tb(this));
        this.f84254v = is4.a.f(this, R.dimen.f36680hi);
        this.f84255w = is4.a.f(this, R.dimen.f36909o0) + this.f84254v;
        this.f84241f = getIntent().getStringExtra("key_video_url");
        this.f84243h = getIntent().getStringExtra("key_cover_path");
        getIntent().getStringExtra("key_local_file_path");
        getIntent().getBooleanExtra("key_auto_save", false);
        this.f84244i = Integer.valueOf(getIntent().getIntExtra("key_scene", 0));
        this.f84245m = getIntent().getBundleExtra("key_ext_data");
        String str = this.f84243h;
        if (str != null) {
            kotlin.jvm.internal.o.d(str);
            if (wk5.i0.w(str, "/", false)) {
                this.f84243h = "file:/" + this.f84243h;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f84241f)) {
            z16 = false;
        } else {
            Integer num = this.f84244i;
            if (num != null && num.intValue() == 1) {
                Bundle bundle2 = this.f84245m;
                this.f84246n = bundle2 != null ? Integer.valueOf(bundle2.getInt("key_chatting_type")) : null;
                Bundle bundle3 = this.f84245m;
                this.f84247o = bundle3 != null ? bundle3.getString("key_chatting_wording") : null;
                Bundle bundle4 = this.f84245m;
                this.f84248p = bundle4 != null ? bundle4.getString("key_chatting_text") : null;
                Bundle bundle5 = this.f84245m;
                this.f84249q = bundle5 != null ? bundle5.getString("key_chatting_appid") : null;
                Bundle bundle6 = this.f84245m;
                this.f84250r = bundle6 != null ? Long.valueOf(bundle6.getLong("key_msg_id", -1L)) : null;
                Bundle bundle7 = this.f84245m;
                this.f84251s = bundle7 != null ? bundle7.getString("key_talker_username") : null;
                Bundle bundle8 = this.f84245m;
                this.f84252t = bundle8 != null ? bundle8.getString("key_sender_username") : null;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f84249q) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f84251s) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f84252t) && (l16 = this.f84250r) != null && l16.longValue() != -1) {
                    sn0.f0 f0Var = sn0.g0.U0;
                    String str2 = this.f84251s;
                    Long l17 = this.f84250r;
                    kotlin.jvm.internal.o.d(l17);
                    if (f0Var.n(str2, l17.longValue()) == null) {
                    }
                }
                z16 = false;
            }
            z16 = true;
        }
        if (!z16) {
            finish();
            return;
        }
        K6(2);
        Integer num2 = this.f84244i;
        if (num2 != null && num2.intValue() == 1) {
            ((ImageView) findViewById(R.id.l3v)).setOnClickListener(new qb(this));
            ((ImageView) findViewById(R.id.l4q)).setOnClickListener(new rb(this));
        } else {
            setBackBtn(new sb(this));
            setMMTitle("");
            hideActionbarLine();
            setActionbarColor(-16777216);
        }
        AppBrandVideoWrapper appBrandVideoWrapper = new AppBrandVideoWrapper(this, null);
        this.f84242g = new AppBrandVideoView(this, appBrandVideoWrapper);
        AppBrandVideoViewControlBar appBrandVideoViewControlBar2 = new AppBrandVideoViewControlBar(this);
        this.f84253u = appBrandVideoViewControlBar2;
        appBrandVideoViewControlBar2.setId(R.id.a0w);
        AppBrandVideoView appBrandVideoView = this.f84242g;
        if (appBrandVideoView != null) {
            appBrandVideoView.k(this.f84253u);
        }
        appBrandVideoWrapper.setVideoFooterView(this.f84253u);
        Integer num3 = this.f84246n;
        if (num3 != null && num3.intValue() == 48 && (appBrandVideoViewControlBar = this.f84253u) != null) {
            appBrandVideoViewControlBar.setAutoHide(false);
        }
        ((RelativeLayout) findViewById(R.id.cgj)).addView(this.f84242g, 0, new RelativeLayout.LayoutParams(-1, -1));
        AppBrandVideoView appBrandVideoView2 = this.f84242g;
        if (appBrandVideoView2 != null) {
            appBrandVideoView2.setAutoPlay(true);
        }
        AppBrandVideoView appBrandVideoView3 = this.f84242g;
        if (appBrandVideoView3 != null) {
            appBrandVideoView3.setLoop(true);
        }
        AppBrandVideoView appBrandVideoView4 = this.f84242g;
        if (appBrandVideoView4 != null) {
            appBrandVideoView4.setMute(false);
        }
        AppBrandVideoView appBrandVideoView5 = this.f84242g;
        if (appBrandVideoView5 != null) {
            appBrandVideoView5.setCookieData(null);
        }
        AppBrandVideoView appBrandVideoView6 = this.f84242g;
        if (appBrandVideoView6 != null) {
            appBrandVideoView6.v(this.f84243h, "cover");
        }
        AppBrandVideoView appBrandVideoView7 = this.f84242g;
        if (appBrandVideoView7 != null) {
            appBrandVideoView7.setObjectFit("contain");
        }
        AppBrandVideoView appBrandVideoView8 = this.f84242g;
        if (appBrandVideoView8 != null) {
            appBrandVideoView8.setShowDanmakuBtn(false);
        }
        AppBrandVideoView appBrandVideoView9 = this.f84242g;
        if (appBrandVideoView9 != null) {
            appBrandVideoView9.setShowMuteBtn(false);
        }
        AppBrandVideoView appBrandVideoView10 = this.f84242g;
        if (appBrandVideoView10 != null) {
            appBrandVideoView10.setShowPlayBtn(true);
        }
        AppBrandVideoView appBrandVideoView11 = this.f84242g;
        if (appBrandVideoView11 != null) {
            appBrandVideoView11.setShowProgress(true);
        }
        AppBrandVideoView appBrandVideoView12 = this.f84242g;
        if (appBrandVideoView12 != null) {
            appBrandVideoView12.setShowFullScreenBtn(false);
        }
        AppBrandVideoView appBrandVideoView13 = this.f84242g;
        if (appBrandVideoView13 != null) {
            appBrandVideoView13.setIsShowBasicControls(true);
        }
        AppBrandVideoView appBrandVideoView14 = this.f84242g;
        if (appBrandVideoView14 != null) {
            appBrandVideoView14.setIsEnableBottomProgressBar(false);
        }
        AppBrandVideoView appBrandVideoView15 = this.f84242g;
        if (appBrandVideoView15 != null) {
            appBrandVideoView15.setShowCenterPlayBtn(false);
        }
        AppBrandVideoView appBrandVideoView16 = this.f84242g;
        if (appBrandVideoView16 != null) {
            appBrandVideoView16.setShowControlProgress(true);
        }
        AppBrandVideoView appBrandVideoView17 = this.f84242g;
        if (appBrandVideoView17 != null) {
            appBrandVideoView17.setPageGesture(true);
        }
        AppBrandVideoView appBrandVideoView18 = this.f84242g;
        if (appBrandVideoView18 != null) {
            appBrandVideoView18.g(true);
        }
        AppBrandVideoView appBrandVideoView19 = this.f84242g;
        if (appBrandVideoView19 != null) {
            appBrandVideoView19.w(this.f84241f, false, 0);
        }
        Integer num4 = this.f84244i;
        if (num4 != null && num4.intValue() == 1) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.f44209hj, (ViewGroup) findViewById(R.id.cgj), false);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            layoutParams.bottomMargin = this.f84255w;
            ((RelativeLayout) findViewById(R.id.cgj)).addView(viewInflate, layoutParams);
            ((TextView) viewInflate.findViewById(R.id.f39462m6)).setText(this.f84247o);
            Button button = (Button) viewInflate.findViewById(R.id.f39461m5);
            button.setText(this.f84248p);
            button.setOnClickListener(new ob(this));
            AppBrandVideoViewControlBar appBrandVideoViewControlBar3 = this.f84253u;
            if (appBrandVideoViewControlBar3 != null) {
                appBrandVideoViewControlBar3.x(new pb(this, viewInflate));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AppBrandVideoView appBrandVideoView = this.f84242g;
        if (appBrandVideoView != null) {
            appBrandVideoView.o("onUIDestroy", new Object[0]);
            appBrandVideoView.f();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AppBrandVideoView appBrandVideoView = this.f84242g;
        if (appBrandVideoView != null) {
            appBrandVideoView.f78612f.e();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AppBrandVideoView appBrandVideoView = this.f84242g;
        if (appBrandVideoView != null) {
            appBrandVideoView.r();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean onSwipeBackFinish() {
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        getWindow().getDecorView().setSystemUiVisibility(1280);
    }

    @Override // rn0.i1
    public boolean w1() {
        return false;
    }

    @Override // rn0.i1
    public boolean x6() {
        return true;
    }

    @Override // rn0.i1
    public void z1(Bundle bundle) {
    }

    @Override // rn0.i1
    public void z6(rn0.h1 h1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f84240e, "hy: requestExitSelectedMode do job: %s", h1Var);
        if (h1Var == rn0.h1.trans) {
            K6(4);
        }
    }
}
