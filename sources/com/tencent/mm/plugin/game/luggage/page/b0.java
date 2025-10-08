package com.tencent.mm.plugin.game.luggage.page;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.WebView;
import java.net.URLEncoder;
import java.util.Map;

/* loaded from: classes6.dex */
public class b0 extends nj4.n {

    /* renamed from: q1 */
    public static final Object f131455q1 = new Object();
    public final cm4.x N;
    public boolean P;
    public String Q;
    public String R;
    public Map S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: l1 */
    public boolean f131456l1;

    /* renamed from: p0 */
    public boolean f131457p0;

    /* renamed from: p1 */
    public final Runnable f131458p1;

    /* renamed from: x0 */
    public boolean f131459x0;

    /* renamed from: y0 */
    public GameWebPerformanceInfo f131460y0;

    public b0(Context context) {
        super(context);
        this.P = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.f131457p0 = false;
        this.f131459x0 = false;
        this.f131456l1 = false;
        this.f131458p1 = new v(this);
        getSettings().A(1);
        this.N = new cm4.x();
        m2.j("MicroMsg.GameWebCoreImpl", "create, hashCode: %d", Integer.valueOf(hashCode()));
    }

    @Override // nj4.n, we.b
    public void N(we.a aVar) {
        super.N(aVar);
        runOnUiThread(new w(this));
    }

    @Override // nj4.n
    public void X0() {
        super.X0();
        getWebCore().f443432o.a(new com.tencent.mm.plugin.game.luggage.c0(this));
    }

    public void Y0(WebView webView, String str) {
        m2.j("MicroMsg.GameWebCoreImpl", "onPageFinished, blockImg: %b", Boolean.valueOf(this.V));
        GameWebPerformanceInfo gameWebPerformanceInfo = this.f131460y0;
        if (gameWebPerformanceInfo.F == 0) {
            gameWebPerformanceInfo.F = System.currentTimeMillis();
            m2.j("MicroMsg.GameWebCoreImpl", "onPageFinished, url: %s, time: %d", str, Long.valueOf(this.f131460y0.F));
        }
        if (kk4.d0.b(this.T).f291028e == 0) {
            kk4.d0.b(this.T).f291028e = System.currentTimeMillis();
        }
        synchronized (f131455q1) {
            getSettings().q(this.V);
        }
        this.U = true;
        GameWebPerformanceInfo gameWebPerformanceInfo2 = this.f131460y0;
        if (gameWebPerformanceInfo2.C != 0) {
            return;
        }
        gameWebPerformanceInfo2.C = System.currentTimeMillis();
    }

    public void Z0(WebView webView, String str, Bitmap bitmap) {
        this.W = true;
        if (this.f131457p0) {
            postDelayed(this.f131458p1, 3000L);
        }
        GameWebPerformanceInfo gameWebPerformanceInfo = this.f131460y0;
        if (gameWebPerformanceInfo.E == 0) {
            gameWebPerformanceInfo.E = System.currentTimeMillis();
            m2.j("MicroMsg.GameWebCoreImpl", "onPageStarted, url: %s, time: %d", str, Long.valueOf(this.f131460y0.E));
        }
        if (kk4.d0.b(this.T).f291027d == 0) {
            kk4.d0.b(this.T).f291027d = System.currentTimeMillis();
        }
    }

    @Override // nj4.n, com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void destroy() {
        this.N.g(this.f131459x0);
        super.destroy();
    }

    @Override // nj4.n, com.tencent.xweb.WebView, zf5.f
    public String getTitle() {
        return this.Q;
    }

    public cm4.x getWePkgPlugin() {
        return this.N;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.f131460y0 == null) {
            GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(str);
            this.f131460y0 = gameWebPerformanceInfoB;
            gameWebPerformanceInfoB.D = System.currentTimeMillis();
        }
        if (!this.P) {
            this.N.e(str, true, true);
            this.P = true;
        }
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // nj4.n, com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void loadUrl(String str) {
        m2.j("MicroMsg.GameWebCoreImpl", "loadUrl, __Time__, time : %d, hashCode: %d", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(hashCode()));
        if (this.f131460y0 == null) {
            GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(this.T);
            this.f131460y0 = gameWebPerformanceInfoB;
            gameWebPerformanceInfoB.D = System.currentTimeMillis();
        }
        boolean z16 = this.P;
        cm4.x xVar = this.N;
        if (!z16) {
            xVar.e(str, true, false);
            this.P = true;
        }
        if (!xVar.f25348d) {
            xVar.f25361q = null;
        }
        String str2 = xVar.f25361q;
        m2.j("MicroMsg.GameWebCoreImpl", "loadUrl:%s", str);
        if (x8.K0(str2)) {
            try {
                td0.a.a().b(5, URLEncoder.encode(str), "0", 0L);
            } catch (Exception unused) {
            }
            super.loadUrl(str);
        } else {
            try {
                td0.a.a().b(5, URLEncoder.encode(str), "1", 0L);
            } catch (Exception unused2) {
            }
            super.loadDataWithBaseURL(str, str2, "text/html", ProtocolPackage.ServerEncoding, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("MicroMsg.GameWebCoreImpl", "onAttachedToWindow, hashCode: %d", Integer.valueOf(hashCode()));
        this.f131457p0 = true;
        if (this.W) {
            postDelayed(this.f131458p1, 3000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("MicroMsg.GameWebCoreImpl", "onDetachedFromWindow, hashCode: %d", Integer.valueOf(hashCode()));
        removeCallbacks(this.f131458p1);
    }

    public void setBlockNetworkImage(boolean z16) {
        m2.j("MicroMsg.GameWebCoreImpl", "setBlockNetworkImage, blockImg: %b", Boolean.valueOf(z16));
        this.V = z16;
        if (this.U) {
            synchronized (f131455q1) {
                getSettings().q(z16);
            }
        }
    }

    public void setRawUrl(String str) {
        this.T = str;
    }

    public void setShouldCleanPkgWhenDestroy(boolean z16) {
        this.f131459x0 = z16;
    }

    @Override // nj4.n, com.tencent.xweb.WebView, zf5.f
    public void loadUrl(String str, Map map) {
        m2.j("MicroMsg.GameWebCoreImpl", "loadUrl, __Time__, time: %d\uff0c HEADER", Long.valueOf(System.currentTimeMillis()));
        if (this.f131460y0 == null) {
            GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(this.T);
            this.f131460y0 = gameWebPerformanceInfoB;
            gameWebPerformanceInfoB.D = System.currentTimeMillis();
        }
        boolean z16 = this.P;
        cm4.x xVar = this.N;
        if (!z16) {
            xVar.e(str, true, false);
            this.P = true;
        }
        if (!xVar.f25348d) {
            xVar.f25361q = null;
        }
        String str2 = xVar.f25361q;
        m2.j("MicroMsg.GameWebCoreImpl", "loadUrl:%s", str);
        if (x8.K0(str2)) {
            td0.a.a().b(5, URLEncoder.encode(str), "0", 0L);
            super.loadUrl(str, map);
        } else {
            td0.a.a().b(5, URLEncoder.encode(str), "1", 0L);
            super.loadDataWithBaseURL(str, str2, "text/html", ProtocolPackage.ServerEncoding, null);
        }
    }
}
