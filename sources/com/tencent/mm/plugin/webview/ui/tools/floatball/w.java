package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.x2;
import java.util.HashSet;
import java.util.Set;
import rg0.j1;

/* loaded from: classes6.dex */
public class w extends m4 {

    /* renamed from: y */
    public static final Set f174177y;

    /* renamed from: v */
    public final WebViewUI f174178v;

    /* renamed from: w */
    public boolean f174179w;

    /* renamed from: x */
    public boolean f174180x;

    static {
        HashSet hashSet = new HashSet();
        f174177y = hashSet;
        hashSet.add(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        hashSet.add("webpageTitle");
        hashSet.add("hide_option_menu");
        hashSet.add("translate_webview");
        hashSet.add("srcUsername");
        hashSet.add("srcDisplayname");
        hashSet.add("mode");
        hashSet.add("KTemplateId");
        hashSet.add("KPublisherId");
        hashSet.add("KOpenArticleSceneFromScene");
        hashSet.add(x2.f199138g);
        hashSet.add("pay_channel");
        hashSet.add("key_download_restrict");
        hashSet.add("key_wallet_region");
        hashSet.add("key_function_id");
        hashSet.add(x2.f199141j);
        hashSet.add("geta8key_scene");
        hashSet.add("ad_ux_info_for_jsapi_pay");
        hashSet.add("key_menu_hide_expose");
        hashSet.add("webviewCurrentProcess");
        hashSet.add("float_ball_key");
    }

    public w(wh1.w wVar, WebViewUI webViewUI) {
        super(wVar);
        this.f174180x = false;
        this.f174178v = webViewUI;
        m2.j("MicroMsg.WebViewFloatBallHelper", "createFloatBallHelper, WebViewUI:%s", Integer.valueOf(webViewUI.hashCode()));
    }

    public static void w2(BallInfo ballInfo) {
        Bundle bundle;
        if (ballInfo == null || (bundle = ballInfo.G) == null) {
            return;
        }
        int i16 = bundle.getInt(x2.f199141j, -1);
        String string = ballInfo.G.getString("rawUrl");
        if (i16 <= -1 || x8.K0(string)) {
            return;
        }
        ballInfo.G.getString("srcDisplayname");
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).d(string, i16, ballInfo.G.getInt("KOpenArticleSceneFromScene"), new Object[0]);
    }

    public static void x2(BallInfo ballInfo) {
        Bundle bundle;
        String str;
        if (ballInfo == null || (bundle = ballInfo.G) == null) {
            return;
        }
        String str2 = ballInfo.f87637g;
        String string = bundle.getString("rawUrl");
        m2.j("MicroMsg.WebViewFloatBallHelper", "handleBallInfoClicked, url:%s", string);
        int i16 = ballInfo.G.getInt("minimize_secene", 0);
        int i17 = ballInfo.G.getInt(x2.f199141j, -1);
        Intent intent = new Intent();
        ji1.m.b(intent, ballInfo.G, f174177y);
        intent.putExtra("rawUrl", string);
        intent.putExtra("minimize_secene", i16);
        intent.putExtra("float_ball_key", str2);
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        intent.putExtra("webpageTitle", ballInfo.f87651x);
        intent.putExtra("key_enter_float_ball_type", ballInfo.f87634d);
        xh1.m.b(a3.f181960a, intent, true);
        if (i16 == 1) {
            m2.j("MicroMsg.WebViewFloatBallHelper", "openWebPage, go to jd url", null);
            intent.putExtra("useJs", true);
            intent.putExtra("vertical_scroll", true);
            intent.putExtra("minimize_secene", 1);
            intent.putExtra("KPublisherId", "jd_store");
            mq4.f0.f306261a = 9;
        } else {
            if (i16 == 2) {
                m2.j("MicroMsg.WebViewFloatBallHelper", "openWebPage, go to game url", null);
                str = ".ui.tools.game.GameWebViewUI";
                Context context = a3.f181960a;
                oq4.l.j(context, "webview", str, intent, xh1.m.f(context));
            }
            if (i17 > -1) {
                boolean z16 = i17 == 5;
                int i18 = ballInfo.G.getInt("KOpenArticleSceneFromScene");
                int i19 = ballInfo.G.getInt(x2.f199138g);
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
                if (p1.e(i18)) {
                    if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).M(a3.f181960a, string, i17, z16, i18, i19, intent)) {
                        m2.j("MicroMsg.WebViewFloatBallHelper", "openWebPage, use fast Load", null);
                        return;
                    }
                }
            }
        }
        str = ".ui.tools.WebViewUI";
        Context context2 = a3.f181960a;
        oq4.l.j(context2, "webview", str, intent, xh1.m.f(context2));
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return this.f174178v.Y7() && this.f87776n.t() && this.f87724h.U();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        m2.j("MicroMsg.WebViewFloatBallHelper", "onEnterPage, WebViewUI:%s, isEntered: %b", Integer.valueOf(this.f174178v.hashCode()), Boolean.valueOf(this.f174180x));
        if (this.f174180x) {
            return;
        }
        this.f174180x = true;
        super.E1();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        m2.j("MicroMsg.WebViewFloatBallHelper", "onExitPage, WebViewUI:%s", Integer.valueOf(this.f174178v.hashCode()));
        super.F1();
        this.f174180x = false;
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void G0() {
        zh1.x xVar;
        if (!this.f174179w || (xVar = this.f87724h) == null) {
            return;
        }
        xVar.Q(this.f87720d);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j("MicroMsg.WebViewFloatBallHelper", "onReceivedBallInfoRemovedEvent, WebViewUI:%s", Integer.valueOf(this.f174178v.hashCode()));
        q2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
        m2.j("MicroMsg.WebViewFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, WebViewUI:%s", Integer.valueOf(this.f174178v.hashCode()));
        this.f87776n.q(false);
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void a0() {
        zh1.x xVar;
        if (!this.f174179w || (xVar = this.f87724h) == null) {
            return;
        }
        xVar.P(this.f87720d);
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void b2(String str) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo == null || x8.K0(ballInfo.f87651x) || this.f87720d.f87651x.startsWith("http://") || this.f87720d.f87651x.startsWith("https://") || x8.K0(str) || !(str.startsWith("http://") || str.startsWith("https://"))) {
            super.b2(str);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void c1() {
        zh1.x xVar;
        if (!this.f174179w || (xVar = this.f87724h) == null) {
            return;
        }
        xVar.v(this.f87720d);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean m2() {
        int intExtra = this.f87776n.getIntent().getIntExtra("key_enter_float_ball_type", -1);
        return intExtra == 2 || intExtra == 50;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        m2.j("MicroMsg.WebViewFloatBallHelper", "onDestroy, WebViewUI:%s", Integer.valueOf(this.f174178v.hashCode()));
        super.r2();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return this.f174178v.Y7();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean u1() {
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        this.f174179w = true;
        m2.j("MicroMsg.WebViewFloatBallHelper", "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        U1(1);
        A1().f87673f = 3;
        BallReportInfo ballReportInfoA1 = A1();
        WebViewUI webViewUI = this.f174178v;
        ballReportInfoA1.f87672e = webViewUI.C1.R();
        if (y2(webViewUI.t7())) {
            A1().f87676i = webViewUI.getIntent().getStringExtra("srcUsername");
        }
        int i17 = A1().f87672e;
        G0();
        wh1.w wVar = this.f87776n;
        if (wVar.getIntent() == null || this.f87720d.G == null) {
            return;
        }
        ji1.m.c(wVar.getIntent(), this.f87720d.G, f174177y);
        if (x8.K0(this.f87720d.G.getString("float_ball_key"))) {
            BallInfo ballInfo = this.f87720d;
            ballInfo.G.putString("float_ball_key", ballInfo.f87637g);
        }
        G0();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public BallInfo y1() {
        return z1();
    }

    public boolean y2(String str) {
        if (x8.K0(str)) {
            return false;
        }
        if (!str.startsWith("https://" + w9.a(R.string.fy9) + "/")) {
            if (!str.startsWith("http://" + w9.a(R.string.fy9) + "/")) {
                return false;
            }
        }
        return true;
    }
}
