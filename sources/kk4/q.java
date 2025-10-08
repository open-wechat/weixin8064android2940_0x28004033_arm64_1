package kk4;

import android.R;
import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.widget.MMWebViewWithJsApi;
import com.tencent.mm.plugin.webview.ui.tools.widget.o4;
import com.tencent.mm.plugin.webview.ui.tools.widget.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class q {

    /* renamed from: a */
    public final Context f291079a;

    /* renamed from: b */
    public final GameWebViewUI f291080b;

    /* renamed from: c */
    public final MMWebView f291081c;

    /* renamed from: d */
    public final ViewGroup f291082d;

    /* renamed from: e */
    public final s0 f291083e;

    /* renamed from: f */
    public v0 f291084f;

    /* renamed from: g */
    public gj4.m f291085g;

    /* renamed from: h */
    public final ec0.h f291086h;

    /* renamed from: i */
    public p f291087i;

    /* renamed from: j */
    public String f291088j;

    /* renamed from: k */
    public final GameWebPerformanceInfo f291089k;

    /* renamed from: l */
    public final d0 f291090l;

    /* renamed from: m */
    public long f291091m;

    /* renamed from: n */
    public boolean f291092n;

    /* renamed from: o */
    public final v f291093o = new g(this);

    /* renamed from: p */
    public final w3 f291094p = new n(this);

    public q(GameWebViewUI gameWebViewUI, ViewGroup viewGroup, String str) {
        GameWebPerformanceInfo gameWebPerformanceInfoA = GameWebPerformanceInfo.a(str);
        this.f291089k = gameWebPerformanceInfoA;
        gameWebPerformanceInfoA.f64176d = str;
        gameWebPerformanceInfoA.f64177e = (gameWebViewUI.hashCode() & Integer.MAX_VALUE) + "_" + (str.hashCode() & Integer.MAX_VALUE);
        long jCurrentTimeMillis = System.currentTimeMillis();
        gameWebPerformanceInfoA.f64187r = gameWebViewUI.getIntent().getLongExtra("start_time", jCurrentTimeMillis);
        gameWebPerformanceInfoA.f64189t = gameWebViewUI.getIntent().getLongExtra("start_activity_time", jCurrentTimeMillis);
        gameWebPerformanceInfoA.f64194y = jCurrentTimeMillis;
        gameWebPerformanceInfoA.A = jCurrentTimeMillis;
        d0 d0VarA = d0.a(str);
        this.f291090l = d0VarA;
        d0VarA.f291025b = System.currentTimeMillis();
        this.f291079a = gameWebViewUI;
        this.f291080b = gameWebViewUI;
        this.f291082d = viewGroup;
        MMWebViewWithJsApi mMWebViewWithJsApiA = o4.a(gameWebViewUI);
        mMWebViewWithJsApiA.setBackgroundResource(R.color.transparent);
        mMWebViewWithJsApiA.setBackgroundColor(0);
        mMWebViewWithJsApiA.setVisibility(4);
        p pVar = new p(this, mMWebViewWithJsApiA);
        this.f291087i = pVar;
        mMWebViewWithJsApiA.setWebViewClient(pVar);
        mMWebViewWithJsApiA.setWebChromeClient(new o(this, mMWebViewWithJsApiA));
        m2.j("MicroMsg.GameFloatWebView", "createFloatWebView, webview: %d, floatWebViewClient: %d", Integer.valueOf(mMWebViewWithJsApiA.hashCode()), Integer.valueOf(this.f291087i.hashCode()));
        mMWebViewWithJsApiA.getSettings().E(true);
        mMWebViewWithJsApiA.getSettings().z(true);
        mMWebViewWithJsApiA.getSettings().r(false);
        mMWebViewWithJsApiA.getSettings().P(true);
        mMWebViewWithJsApiA.getSettings().G(true);
        mMWebViewWithJsApiA.getSettings().M(false);
        mMWebViewWithJsApiA.getSettings().L(false);
        mMWebViewWithJsApiA.getSettings().C(true);
        mMWebViewWithJsApiA.getSettings().D(true);
        mMWebViewWithJsApiA.getSettings().J(0);
        mMWebViewWithJsApiA.getSettings().l(10485760L);
        mMWebViewWithJsApiA.getSettings().m(gameWebViewUI.getDir("webviewcache", 0).getAbsolutePath());
        mMWebViewWithJsApiA.getSettings().k(true);
        mMWebViewWithJsApiA.getSettings().t(true);
        mMWebViewWithJsApiA.getSettings().u(vj0.b.Y() + "databases/");
        com.tencent.xweb.d.g().d(true);
        com.tencent.xweb.d.g().f(mMWebViewWithJsApiA, true);
        this.f291081c = mMWebViewWithJsApiA;
        this.f291083e = new s0(gameWebViewUI.getIntent());
        ((dc0.v) ((ec0.g) bv4.n0.c(ec0.g.class))).getClass();
        cm4.x xVar = new cm4.x();
        this.f291086h = xVar;
        xVar.f25356l = new h(this);
        gameWebPerformanceInfoA.B = System.currentTimeMillis();
        d0VarA.f291026c = System.currentTimeMillis();
    }

    public void a() {
        if (this.f291092n) {
            return;
        }
        m2.j("MicroMsg.GameFloatWebView", "onDestroy", null);
        this.f291092n = true;
        this.f291093o.f291108f.a();
        ((cm4.x) this.f291086h).g(true);
        MMWebView mMWebView = this.f291081c;
        if (mMWebView != null) {
            mMWebView.setWebViewClient(null);
            mMWebView.setWebChromeClient(null);
        }
        GameWebPerformanceInfo gameWebPerformanceInfo = this.f291089k;
        gameWebPerformanceInfo.I += System.currentTimeMillis() - this.f291091m;
        gameWebPerformanceInfo.f64175J = System.currentTimeMillis();
        td0.a.a().e(gameWebPerformanceInfo);
    }
}
