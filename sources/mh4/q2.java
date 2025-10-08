package mh4;

import android.content.Context;
import android.net.Uri;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import xb0.f4;
import yb0.l3;

/* loaded from: classes6.dex */
public class q2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f305276d;

    /* renamed from: e */
    public final /* synthetic */ x2 f305277e;

    public q2(x2 x2Var, String str) {
        this.f305277e = x2Var;
        this.f305276d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue;
        x2 x2Var = this.f305277e;
        int i16 = x2Var.f305324b;
        Object[] objArr = {Integer.valueOf(i16)};
        String str = x2Var.f305323a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "real start preloadWebView cached webview preloadBiz %d", objArr);
        x2Var.f305327e = System.currentTimeMillis();
        MMWebView mMWebViewA = y45.d2.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        com.tencent.mm.sdk.platformtools.m2.j(str, "Create MMWebView %s", mMWebViewA.getCurrentInstanceWebCoreType());
        mMWebViewA.setPreload(true);
        mMWebViewA.setRandomStr(x8.X(16));
        mMWebViewA.getSettings().E(true);
        mMWebViewA.getSettings().z(true);
        mMWebViewA.getSettings().r(false);
        mMWebViewA.getSettings().P(true);
        mMWebViewA.getSettings().G(true);
        mMWebViewA.getSettings().M(false);
        mMWebViewA.getSettings().L(false);
        mMWebViewA.getSettings().C(true);
        mMWebViewA.getSettings().D(true);
        mMWebViewA.getSettings().J(0);
        mMWebViewA.getSettings().l(10485760L);
        mMWebViewA.getSettings().m(mMWebViewA.getContext().getDir("webviewcache", 0).getAbsolutePath());
        mMWebViewA.getSettings().k(true);
        mMWebViewA.getSettings().t(true);
        mMWebViewA.getSettings().u(vj0.b.Y() + "databases/");
        com.tencent.xweb.d.g().d(true);
        com.tencent.xweb.d.g().f(mMWebViewA, true);
        l3 l3Var = (l3) bv4.n0.c(l3.class);
        Context context = mMWebViewA.getContext();
        String strG = mMWebViewA.getSettings().g();
        ((f4) l3Var).getClass();
        mMWebViewA.getSettings().Q(z8.b(context, strG));
        gj4.p2 p2Var = new gj4.p2();
        mMWebViewA.addJavascriptInterface(p2Var, "__wx");
        String str2 = this.f305276d;
        mMWebViewA.loadUrl(str2);
        Uri uri = Uri.parse(str2);
        String queryParameter = uri.getQueryParameter("sessionId");
        String queryParameter2 = uri.getQueryParameter("subSessionId");
        try {
            iIntValue = Integer.valueOf(uri.getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)).intValue();
        } catch (Exception unused) {
            iIntValue = 0;
        }
        mMWebViewA.setWebViewClient(new r2(x2Var, mMWebViewA, new y2(mMWebViewA, queryParameter, queryParameter2, p2Var, iIntValue)));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15005, Integer.valueOf(i16), 1, 0);
    }
}
