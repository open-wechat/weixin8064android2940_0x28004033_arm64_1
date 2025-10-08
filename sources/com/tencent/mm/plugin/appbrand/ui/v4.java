package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionCoverImageInfo;
import com.tencent.mm.plugin.appbrand.game.preload.ui.BootstrapProgressBar;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes8.dex */
final class v4 extends fc implements com.tencent.mm.plugin.appbrand.launching.y4 {
    public ImageView A;
    public LinearLayout B;
    public TextView C;
    public TextView D;
    public TextView E;
    public LinearLayout F;
    public LinearLayout G;
    public AppBrandCircleProgressView H;
    public cb1.i I;

    /* renamed from: J, reason: collision with root package name */
    public nb1.m f85036J;
    public TextView K;
    public boolean L;
    public Runnable M;
    public RelativeLayout N;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public final int U;
    public RelativeLayout V;
    public ImageView W;

    /* renamed from: l1, reason: collision with root package name */
    public Boolean f85037l1;

    /* renamed from: p0, reason: collision with root package name */
    public BootstrapProgressBar f85038p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f85039p1;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.k6 f85040x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f85041x0;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f85042y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f85043y0;

    /* renamed from: z, reason: collision with root package name */
    public ImageView f85044z;

    public v4(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var) throws JSONException, Resources.NotFoundException {
        super(context);
        this.f85036J = nb1.m.PORTRAIT;
        this.M = null;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.T = false;
        this.U = 30;
        this.f85039p1 = false;
        this.f85040x = k6Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LayoutInflater.from(getContext()).inflate(R.layout.f44193h6, this);
        this.V = (RelativeLayout) findViewById(R.id.f39853wy);
        this.W = (ImageView) findViewById(R.id.f39854wz);
        this.f85038p0 = (BootstrapProgressBar) findViewById(R.id.f39855x0);
        com.tencent.mm.plugin.appbrand.game.preload.j.a().b(999, 1);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_appbrand_game_splashscreen, false) && k6Var != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
            WxaAttributes$WxaVersionCoverImageInfo wxaAttributes$WxaVersionCoverImageInfo = appBrandInitConfigWCA0.N.f73028i;
            String str = wxaAttributes$WxaVersionCoverImageInfo == null ? null : wxaAttributes$WxaVersionCoverImageInfo.f73021d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.plugin.appbrand.game.preload.j.a().b(1000, 0);
            } else {
                this.P = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "loadingImgUrl:%s", str);
                com.tencent.mm.plugin.appbrand.game.preload.j.a().b(1000, 1);
                iv4.a.a(new l4(this, str, new k4(this, jElapsedRealtime)));
                WxaAttributes$WxaVersionCoverImageInfo wxaAttributes$WxaVersionCoverImageInfo2 = appBrandInitConfigWCA0.N.f73028i;
                String str2 = wxaAttributes$WxaVersionCoverImageInfo2 == null ? null : wxaAttributes$WxaVersionCoverImageInfo2.f73022e;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    int color = getContext().getResources().getColor(R.color.f35479cy);
                    this.S = color;
                    this.f85038p0.setProgressColor(color);
                } else {
                    int color2 = Color.parseColor(str2);
                    this.S = color2;
                    this.f85038p0.setProgressColor(color2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "loadingProgressBarColor:%s", Integer.valueOf(this.S));
                }
                this.f85038p0.setAnimated(true);
                this.f85038p0.setStriped(true);
                com.tencent.mm.sdk.platformtools.x3.i(new m4(this), 1000L);
                com.tencent.mm.sdk.platformtools.x3.i(new n4(this), 2000L);
            }
        }
        this.N = (RelativeLayout) findViewById(R.id.f39865xa);
        ImageView imageView = (ImageView) findViewById(R.id.f39860x5);
        this.f85042y = imageView;
        imageView.setImageDrawable(wt0.a.h());
        this.C = (TextView) findViewById(R.id.f39864x9);
        this.f85044z = (ImageView) findViewById(R.id.f39867xc);
        this.B = (LinearLayout) findViewById(R.id.tz6);
        this.G = (LinearLayout) findViewById(R.id.f39857x2);
        this.K = (TextView) findViewById(R.id.ilx);
        AppBrandCircleProgressView appBrandCircleProgressView = (AppBrandCircleProgressView) findViewById(R.id.f39863x8);
        this.H = appBrandCircleProgressView;
        appBrandCircleProgressView.setCircleColor(getResources().getColor(R.color.BW_0_Alpha_0_1));
        this.H.setDotWidth(getResources().getDimensionPixelSize(R.dimen.f36885n7));
        this.H.setDotColor(getResources().getColor(R.color.f35342m));
        this.H.setCircleStrokeWidth(getResources().getDimensionPixelSize(R.dimen.f36884n6));
        this.H.setProgressColor(getResources().getColor(R.color.f35342m));
        this.H.setProgressWidth(getResources().getDimensionPixelSize(R.dimen.f36886n8));
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            this.H.setTransitionTimingMs(Integer.MAX_VALUE);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.B.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f85044z.getLayoutParams();
        this.I = (cb1.i) k6Var.V().a(getContext(), cb1.i.class);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 21;
        boolean zB = nb1.m.b(k6Var.k0().getOrientationHandler().a());
        cb1.d3.c(this.I, this.G.getContext(), zB);
        this.G.addView(this.I, layoutParams3);
        cb1.d3.b(this.G, zB);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f85038p0.getLayoutParams();
        nb1.m mVarA = k6Var.k0().getOrientationHandler().a();
        this.f85036J = mVarA;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "mLastDeviceOrientation :%s", mVarA);
        nb1.m mVar = this.f85036J;
        if (mVar == nb1.m.LANDSCAPE_SENSOR || mVar == nb1.m.LANDSCAPE_LOCKED || mVar == nb1.m.LANDSCAPE_LEFT || mVar == nb1.m.LANDSCAPE_RIGHT) {
            if (this.B.getVisibility() == 0) {
                layoutParams2.bottomMargin = is4.a.f(getContext(), R.dimen.f36873mv);
                layoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36877mz);
                this.B.setLayoutParams(layoutParams);
            } else {
                layoutParams2.bottomMargin = is4.a.f(getContext(), R.dimen.f36874mw);
            }
            layoutParams4.bottomMargin = is4.a.f(getContext(), R.dimen.f36865mn);
            layoutParams4.width = is4.a.f(getContext(), R.dimen.f36866mo);
        } else {
            if (this.B.getVisibility() == 0) {
                layoutParams2.bottomMargin = is4.a.f(getContext(), R.dimen.f36874mw);
                layoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36879n1);
                this.B.setLayoutParams(layoutParams);
            } else {
                layoutParams2.bottomMargin = is4.a.f(getContext(), R.dimen.f36874mw);
            }
            layoutParams4.width = is4.a.f(getContext(), R.dimen.f36868mq);
            layoutParams4.bottomMargin = is4.a.f(getContext(), R.dimen.f36867mp);
        }
        this.f85038p0.setLayoutParams(layoutParams4);
        this.f85044z.setLayoutParams(layoutParams2);
        F(getResources().getColor(R.color.f35332c), true, true);
        if (vt0.h.f385975a.b(null, k6Var.f70470m)) {
            TextView textView = (TextView) findViewById(R.id.h8s);
            this.E = textView;
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams5.bottomMargin = is4.a.f(getContext(), R.dimen.f36844m4);
            layoutParams5.addRule(2, this.C.getId());
            this.E.setLayoutParams(layoutParams5);
            this.E.setVisibility(0);
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.f39862x7);
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.bottomMargin = is4.a.f(getContext(), R.dimen.ajg);
            frameLayout.setLayoutParams(layoutParams6);
            this.I.setVisibility(8);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.m0u);
            this.F = linearLayout;
            RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams7.rightMargin = is4.a.f(getContext(), R.dimen.f36881n3);
            layoutParams7.leftMargin = is4.a.f(getContext(), R.dimen.f36881n3);
            layoutParams7.topMargin = is4.a.f(getContext(), R.dimen.f36889nb);
            this.F.setLayoutParams(layoutParams7);
            this.F.setVisibility(0);
            ((ImageButton) findViewById(R.id.ham)).setOnClickListener(new g4(this));
            ViewGroup.LayoutParams layoutParams8 = this.f85044z.getLayoutParams();
            layoutParams8.height = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.ajh);
            layoutParams8.width = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aji);
            if (this.f85037l1 == null) {
                this.f85037l1 = Boolean.valueOf(oj.C());
            }
            if (this.f85037l1.booleanValue()) {
                this.f85044z.setImageDrawable(getContext().getDrawable(R.raw.app_brand_loading_litegame_night));
            } else {
                this.f85044z.setImageDrawable(getContext().getDrawable(R.raw.app_brand_loading_litegame_normal));
            }
            ((TextView) findViewById(R.id.f39859x4)).setText(getContext().getString(R.string.cld));
        } else {
            this.I.setBackgroundColor(0);
            cb1.i iVar = this.I;
            if (this.f85037l1 == null) {
                this.f85037l1 = Boolean.valueOf(oj.C());
            }
            iVar.setStyleColor(this.f85037l1.booleanValue() ? -1 : -16777216);
            this.I.setHomeButtonOnClickListener(new s4(this));
        }
        ma.g(getContext(), true);
        if (!this.P) {
            this.H.f();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.id.f39864x9));
        arrayList.add(Integer.valueOf(R.id.f39258go));
        arrayList.add(Integer.valueOf(R.id.f39257gn));
        t5.d(arrayList, this);
        this.D = (TextView) findViewById(R.id.f39859x4);
        this.D.setTextSize(0, is4.a.g(getContext()) * 11.0f);
        g7.a(this.f85042y, this.H, this.C);
        if (!ym5.l.e(k6Var.a0().f72856o) && !k6Var.a0().f72856o.equals("[]")) {
            rd.f84768a.a(this.B, k6Var.a0().f72856o, true);
        }
        if (this.B.getChildCount() > 0) {
            this.B.setVisibility(0);
        } else {
            this.B.setVisibility(8);
        }
        this.A = (ImageView) findViewById(R.id.f39858x3);
        if (k6Var.a0().f72857p <= 0) {
            this.A.setVisibility(8);
            this.D.setGravity(17);
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "setAgeAppropriateImageView ageAppropriateLevel:%d,ageAppropriateIcon:%s", Integer.valueOf(k6Var.a0().f72857p), AppBrandGlobalSystemConfig.b().Y);
            String str3 = (String) new lf0.g(AppBrandGlobalSystemConfig.b().Y).get(String.valueOf(k6Var.a0().f72857p));
            if (str3 != null) {
                this.D.setGravity(19);
                this.A.setVisibility(0);
                this.A.setOnClickListener(new h4(this, "https://game.weixin.qq.com/cgi-bin/minigame/static/age-tips/index.html?appid=" + k6Var.f70470m + "&age=" + k6Var.a0().f72857p + "#wechat_redirect"));
                wt0.d0.f417016a.b(this.A, str3, null, new i4(this));
                return;
            }
        } catch (lf0.f e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandGameUILoadingSplash", e16, "JSONException: setAgeAppropriateImageView ageAppropriateIcon age error", new Object[0]);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandGameUILoadingSplash", e17, "Exception: setAgeAppropriateImageView ageAppropriateIcon age error", new Object[0]);
        }
        this.A.setVisibility(8);
        this.D.setGravity(17);
    }

    public static void I(v4 v4Var) {
        if (v4Var.R && v4Var.Q) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "showCutomView", null);
            v4Var.V.setVisibility(0);
            v4Var.N.setVisibility(4);
            v4Var.f85038p0.bringToFront();
            v4Var.G.bringToFront();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc
    public String G() {
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.f85040x;
        return "AppBrandGameUILoadingSplash:" + (k6Var == null ? "null" : k6Var.f70470m);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void m(String str, String str2) {
        wt0.b bVar = wt0.d0.f417016a;
        ImageView imageView = this.f85042y;
        wt0.q0 q0Var = wt0.q0.f417042d;
        bVar.b(imageView, str, null, q0Var);
        this.C.setText(str2);
        vt0.h hVar = vt0.h.f385975a;
        if (hVar.b(null, this.f85040x.f70470m)) {
            this.C.setTypeface(Typeface.create("sans-serif-normal", 1));
            this.C.setTextSize(1, 20.0f);
            if (this.f85040x.a0().f28805u1 != null) {
                String str3 = (String) hVar.a(this.f85040x.a0().f28805u1.f72776e, "developer");
                if (str3 != null) {
                    this.E.setText(str3);
                    this.E.setTextSize(1, 17.0f);
                }
                String str4 = (String) hVar.a(this.f85040x.a0().f28805u1.f72776e, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                if (str4 != null) {
                    this.C.setText(str4);
                }
                String str5 = (String) hVar.a(this.f85040x.a0().f28805u1.f72776e, "icon");
                if (str5 != null) {
                    bVar.b(this.f85042y, str5, null, q0Var);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void n(int i16) {
    }

    @Override // android.view.View
    public void onCancelPendingInputEvents() {
        super.onCancelPendingInputEvents();
        cb1.i iVar = this.I;
        if (iVar != null) {
            iVar.cancelPendingInputEvents();
        }
    }

    @Override // s35.h, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        nb1.m mVarA = this.f85040x.k0().getOrientationHandler().a();
        if (mVarA != this.f85036J) {
            this.f85036J = mVarA;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.B.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f85038p0.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f85044z.getLayoutParams();
            if (mVarA == nb1.m.LANDSCAPE_SENSOR || mVarA == nb1.m.LANDSCAPE_LOCKED || mVarA == nb1.m.LANDSCAPE_LEFT || mVarA == nb1.m.LANDSCAPE_RIGHT) {
                if (this.B.getVisibility() == 0) {
                    layoutParams3.bottomMargin = is4.a.f(getContext(), R.dimen.f36873mv);
                    layoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36877mz);
                    this.B.setLayoutParams(layoutParams);
                } else {
                    layoutParams3.bottomMargin = is4.a.f(getContext(), R.dimen.f36874mw);
                }
                layoutParams2.width = is4.a.f(getContext(), R.dimen.f36866mo);
                layoutParams2.bottomMargin = is4.a.f(getContext(), R.dimen.f36865mn);
            } else {
                if (this.B.getVisibility() == 0) {
                    layoutParams3.bottomMargin = is4.a.f(getContext(), R.dimen.f36874mw);
                    layoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36879n1);
                    this.B.setLayoutParams(layoutParams);
                } else {
                    layoutParams3.bottomMargin = is4.a.f(getContext(), R.dimen.f36874mw);
                }
                layoutParams2.width = is4.a.f(getContext(), R.dimen.f36868mq);
                layoutParams2.bottomMargin = is4.a.f(getContext(), R.dimen.f36867mp);
            }
            this.f85038p0.setLayoutParams(layoutParams2);
            this.f85044z.setLayoutParams(layoutParams3);
            boolean zB = nb1.m.b(mVarA);
            cb1.d3.c(this.I, this.G.getContext(), zB);
            cb1.d3.b(this.G, zB);
            requestLayout();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y4
    public void r(int i16) {
        com.tencent.mm.sdk.platformtools.x3.h(new r4(this, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setProgress(int i16) {
        if (!this.P) {
            if (i16 < 100) {
                this.H.setProgress(i16 / 2);
                return;
            } else {
                if (this.f85041x0) {
                    return;
                }
                this.f85041x0 = true;
                new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new u4(this, null), true).c(0L, 50L);
                return;
            }
        }
        if (!this.Q && this.T) {
            if (i16 < 100) {
                this.H.setProgress(i16 / 2);
                return;
            } else {
                if (this.f85041x0) {
                    return;
                }
                this.f85041x0 = true;
                new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new u4(this, null), true).c(0L, 100L);
                return;
            }
        }
        if (i16 < 100) {
            if (this.V.getVisibility() == 0) {
                this.f85038p0.setProgress(i16 / 2.0f);
            }
        } else {
            if (this.f85043y0) {
                return;
            }
            this.f85043y0 = true;
            new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new t4(this, null), true).c(0L, 1000 / this.U);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
        this.f85039p1 = true;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandGameUILoadingSplash", "animateHide", null);
        post(new q4(this, aVar));
    }
}
