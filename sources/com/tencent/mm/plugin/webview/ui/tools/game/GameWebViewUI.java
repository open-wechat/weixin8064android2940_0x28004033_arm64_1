package com.tencent.mm.plugin.webview.ui.tools.game;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import bv4.n0;
import cm4.b;
import cm4.x;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.game.commlib.i;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.plugin.webview.ui.tools.a6;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuImageButton;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView;
import com.tencent.mm.plugin.webview.ui.tools.widget.MovingImageButton;
import com.tencent.mm.plugin.webview.ui.tools.widget.WebViewSearchContentInputFooter;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.s0;
import dc0.v;
import ec0.g;
import ec0.h;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import kk4.d0;
import kk4.g0;
import kk4.h0;
import kk4.i0;
import kk4.j0;
import kk4.k0;
import kk4.l0;
import kk4.q;
import kk4.q0;
import kk4.y;
import kk4.z;
import kq1.a;
import lk4.l;
import q7.c;
import rg0.j1;
import u3.f;
import u3.j;
import vj.w6;
import vv2.i5;

/* loaded from: classes6.dex */
public class GameWebViewUI extends GameBaseWebViewUI implements z {
    public static final /* synthetic */ int I3 = 0;
    public long A3;
    public d0 B3;
    public ViewGroup C3;
    public boolean D3;
    public final Object E3;
    public final q0 F3;
    public boolean G3;
    public boolean H3;

    /* renamed from: s3 */
    public h f174724s3;

    /* renamed from: t3 */
    public String f174725t3;

    /* renamed from: u3 */
    public final Map f174726u3;

    /* renamed from: v3 */
    public String f174727v3;

    /* renamed from: w3 */
    public GameMenuImageButton f174728w3;

    /* renamed from: x3 */
    public boolean f174729x3;

    /* renamed from: y3 */
    public boolean f174730y3;

    /* renamed from: z3 */
    public GameWebPerformanceInfo f174731z3;

    public GameWebViewUI() {
        new HashMap();
        this.f174725t3 = null;
        this.f174726u3 = new HashMap();
        this.D3 = false;
        this.E3 = new Object();
        this.F3 = new q0(this, null);
        this.G3 = false;
        this.H3 = false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void F7(Bundle bundle) {
        super.F7(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void J8() {
        a6 a6Var = this.f173764h2;
        if (a6Var.F) {
            a6Var.w();
        }
        GameMenuImageButton gameMenuImageButton = this.f174728w3;
        if (gameMenuImageButton == null || !gameMenuImageButton.f174733e) {
            super.J8();
            return;
        }
        l lVar = new l(getContext());
        h0 h0Var = new h0(this);
        GameMenuView gameMenuView = lVar.f298595h;
        if (gameMenuView != null) {
            gameMenuView.setGameMenuItemSelectedListener(h0Var);
        }
        lVar.f298593f = new i0(this);
        if (this.C) {
            lVar.f298600p = true;
            lVar.f298601q = true;
        } else {
            lVar.f298600p = false;
            lVar.f298601q = false;
        }
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = this.I;
        if (webViewSearchContentInputFooter == null || !webViewSearchContentInputFooter.isShown()) {
            hideVKB();
            x3.i(new k0(this, lVar), 100L);
        } else {
            this.I.a();
            x3.i(new j0(this, lVar), 100L);
        }
    }

    @Override // kk4.z
    public Map K1() {
        HashMap map = new HashMap();
        map.put(21, Z8());
        map.put(22, w4.c(a3.f181960a));
        map.put(23, String.valueOf(c.b(a3.f181960a)));
        String strT7 = t7();
        try {
            boolean z16 = x8.f182599a;
            map.put(24, r0.b(strT7 == null ? "" : strT7, rv.f32703b));
        } catch (UnsupportedEncodingException unused) {
        }
        map.put(25, Boolean.valueOf(((x) this.f174724s3).d(strT7)));
        map.put(26, 0);
        map.put(27, 0);
        WepkgVersion wepkgVersion = ((x) this.f174724s3).f25350f;
        map.put(28, wepkgVersion != null ? wepkgVersion.f178160f : "");
        ((x) this.f174724s3).getClass();
        map.put(29, b.a());
        return map;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public int K8() {
        return super.K8();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void L7() {
        super.L7();
        String stringExtra = getIntent().getStringExtra("game_hv_menu_appid");
        this.f174727v3 = stringExtra;
        if (!this.C || x8.K0(stringExtra)) {
            return;
        }
        MovingImageButton movingImageButton = this.A;
        if (movingImageButton != null) {
            movingImageButton.setVisibility(8);
        }
        this.f174728w3.a(this.f173809y, new l0(this));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void M7(boolean z16) throws InterruptedException {
        super.M7(z16);
        X6(false);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public c3 U6() {
        c3 c3VarU6 = super.U6();
        c3VarU6.F(this.F3);
        return c3VarU6;
    }

    public String Z8() {
        return (hashCode() & Integer.MAX_VALUE) + "_" + (t7().hashCode() & Integer.MAX_VALUE);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean a7() {
        getIntent().putExtra("minimize_secene", 2);
        return true;
    }

    public h a9() {
        return this.f174724s3;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public void addIconOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        if (this.f174729x3) {
            super.addIconOptionMenu(i16, i17, onMenuItemClickListener);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void b8(String str, Map map, boolean z16) {
        GameWebPerformanceInfo gameWebPerformanceInfo = this.f174731z3;
        if (gameWebPerformanceInfo.D == 0) {
            gameWebPerformanceInfo.D = System.currentTimeMillis();
        }
        WepkgVersion wepkgVersion = ((x) this.f174724s3).f25350f;
        if (wepkgVersion == null || !wepkgVersion.f178162h) {
            super.b8(str, map, false);
        } else {
            super.b8(str, map, z16);
        }
    }

    public void b9() {
        this.B3.f291031h = System.currentTimeMillis();
        this.f174731z3.f64184o = 1;
    }

    public void c9() {
        this.B3.f291032i = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        this.f174731z3.A = System.currentTimeMillis();
        return R.layout.d9p;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        Object obj = j.f369215a;
        new ColorDrawable(f.a(this, R.color.bq));
        new ColorDrawable(f.a(this, R.color.bq));
        this.f174731z3.B = System.currentTimeMillis();
        this.B3.f291026c = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void o8() throws InterruptedException {
        i5 i5VarP;
        int i16;
        super.o8();
        this.f174729x3 = true;
        if ((this.Q1 == null && this.P1 == 0) && (i5VarP = i.p()) != null && !x8.K0(i5VarP.f386508d) && !x8.K0(i5VarP.f386510f)) {
            try {
                if (oj.C()) {
                    this.P1 = Color.parseColor(i5VarP.f386510f);
                } else {
                    this.P1 = Color.parseColor(i5VarP.f386508d);
                }
            } catch (IllegalArgumentException e16) {
                m2.e("MicroMsg.Wepkg.GameWebViewUI", "parse color: " + e16.getMessage(), null);
            }
            this.Q1 = i5VarP.f386509e;
            if (!eo.h.c(21) || (i16 = this.P1) == 0) {
                B8(J6());
            } else {
                setActionbarColor(i16);
            }
            M7(true);
        }
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("game_check_float", false)) {
            int intExtra = intent.getIntExtra("game_sourceScene", 0);
            String stringExtra = intent.getStringExtra("game_transparent_float_url");
            this.f174725t3 = stringExtra;
            if (x8.K0(stringExtra)) {
                Intent intent2 = new Intent();
                intent2.putExtra("game_check_float", true);
                intent2.putExtra("game_sourceScene", intExtra);
                oq4.l.j(this, "game", ".ui.GameCenterUI", intent2, null);
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("game_sourceScene", intExtra);
                v0 v0Var = this.B1;
                if (v0Var != null) {
                    v0Var.f1(91, bundle);
                }
                if (this.f174713q3 == null) {
                    this.f174713q3 = new q(this, this.f173813z, this.f174725t3);
                }
                q qVar = this.f174713q3;
                String str = this.f174725t3;
                qVar.f291088j = str;
                ((x) qVar.f291086h).e(str, false, false);
                MMWebView mMWebView = qVar.f291081c;
                if (mMWebView != null && mMWebView.getParent() == null) {
                    qVar.f291082d.addView(mMWebView, new ViewGroup.LayoutParams(-1, -1));
                }
                if (mMWebView != null && qVar.f291087i != null) {
                    mMWebView.post(new kk4.i(qVar, str));
                }
                this.f174725t3 = null;
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("rawUrl");
        if (getIntent().getBooleanExtra("shouldCheckLimitedMode", true) && ((w6) j1.s(w6.class)).isTeenMode()) {
            stringExtra = ((w6) j1.s(w6.class)).c9();
            getIntent().putExtra("rawUrl", stringExtra);
        }
        if (!x8.K0(stringExtra)) {
            String queryParameter = Uri.parse(stringExtra).getQueryParameter("nav_color");
            if (!x8.K0(queryParameter)) {
                try {
                    getIntent().putExtra("customize_status_bar_color", Color.parseColor("#" + queryParameter));
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        m2.j("MicroMsg.Wepkg.GameWebViewUI", "rawUrl rid:%s, pkgId:%s", ec0.i.b(stringExtra), ec0.i.a(stringExtra));
        if (getIntent().getLongExtra("gamecenterui_createtime", 0L) > 0) {
            this.f174731z3 = GameWebPerformanceInfo.b(stringExtra);
        } else {
            this.f174731z3 = GameWebPerformanceInfo.a(stringExtra);
        }
        GameWebPerformanceInfo gameWebPerformanceInfo = this.f174731z3;
        gameWebPerformanceInfo.f64176d = stringExtra;
        gameWebPerformanceInfo.f64177e = Z8();
        this.f174731z3.f64188s = getIntent().getLongExtra("gamecenterui_createtime", 0L);
        this.f174731z3.f64189t = getIntent().getLongExtra("start_activity_time", System.currentTimeMillis());
        this.f174731z3.f64187r = getIntent().getLongExtra("start_time", this.f174731z3.f64189t);
        this.f174731z3.f64194y = System.currentTimeMillis();
        GameWebPerformanceInfo gameWebPerformanceInfo2 = this.f174731z3;
        gameWebPerformanceInfo2.f64181i = 1;
        m2.j("MicroMsg.Wepkg.GameWebViewUI", "onCreate, startTime: %d, gameCenterUICreate: %d, startWebUI: %d,webUICreate: %d", Long.valueOf(gameWebPerformanceInfo2.f64187r), Long.valueOf(this.f174731z3.f64188s), Long.valueOf(this.f174731z3.f64189t), Long.valueOf(this.f174731z3.f64194y));
        d0 d0VarA = d0.a(stringExtra);
        this.B3 = d0VarA;
        d0VarA.f291025b = System.currentTimeMillis();
        this.B3.f291033j = this.f174731z3.f64187r;
        ((v) ((g) n0.c(g.class))).getClass();
        this.f174724s3 = new x();
        super.onCreate(bundle);
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            mMWebView.getSettings().A(1);
        }
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("disable_progress_bar", false)) {
            this.f173776n.f185738m = false;
            ProgressBar progressBar = this.f173784q;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        }
        ((x) this.f174724s3).f25356l = new g0(this, stringExtra);
        boolean booleanExtra = getIntent().getBooleanExtra("open_game_float", false);
        this.f174730y3 = booleanExtra;
        if (((x) this.f174724s3).e(stringExtra, !booleanExtra, false)) {
            m2.j("MicroMsg.Wepkg.GameWebViewUI", "current page use wepkg", null);
            ProgressBar progressBar2 = this.f173784q;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
            }
        }
        this.f174728w3 = new GameMenuImageButton(getContext());
        ((a) ((a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, qq1.c.GameWebViewUI)).sd(this, qq1.a.Game);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        c3 c3Var = this.C1;
        q0 q0Var = this.F3;
        c3Var.N0(q0Var);
        this.C1.L0(q0Var.f291095b);
        super.onDestroy();
        ((x) this.f174724s3).g(this.f174730y3);
        this.f174731z3.f64175J = System.currentTimeMillis();
        td0.a.a().e(this.f174731z3);
        y.b(Z8(), this);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f174731z3.I += System.currentTimeMillis() - this.A3;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f174731z3.f64195z == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.Wepkg.GameWebViewUI", "onResume: " + jCurrentTimeMillis, null);
            this.f174731z3.f64195z = jCurrentTimeMillis;
        }
        this.A3 = System.currentTimeMillis();
    }

    @Override // kk4.z
    public Map s5() {
        HashMap map = new HashMap();
        d0 d0VarC = d0.c(t7());
        if (d0VarC != null) {
            map.put(30, Long.valueOf(d0VarC.f291026c - d0VarC.f291025b));
            map.put(31, Long.valueOf(d0VarC.f291027d - d0VarC.f291025b));
            map.put(32, Long.valueOf(d0VarC.f291028e - d0VarC.f291027d));
            map.put(33, Long.valueOf(d0VarC.f291030g - d0VarC.f291029f));
            map.put(34, Long.valueOf(d0VarC.f291032i - d0VarC.f291031h));
            map.put(45, Long.valueOf(d0VarC.f291033j));
            map.put(70, Long.valueOf(d0VarC.f291025b - d0VarC.f291033j));
        }
        map.put(49, 0);
        return map;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        if (getForceOrientation() != -1) {
            setRequestedOrientation(getForceOrientation());
            return;
        }
        boolean z16 = getSharedPreferences(a3.e(), 4).getBoolean("settings_landscape_mode", false);
        this.landscapeMode = z16;
        if (z16) {
            setRequestedOrientation(2);
        } else {
            setRequestedOrientation(1);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public synchronized s0 y7() {
        if (this.f173788r1 == null) {
            this.f173788r1 = new kk4.n0(this);
        }
        return this.f173788r1;
    }
}
