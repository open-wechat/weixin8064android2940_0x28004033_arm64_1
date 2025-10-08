package rj4;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import lh4.y;
import wk5.n0;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a */
    public final /* synthetic */ String f346611a;

    /* renamed from: b */
    public final /* synthetic */ i f346612b;

    public d(String str, i iVar) {
        this.f346611a = str;
        this.f346612b = iVar;
    }

    @JavascriptInterface
    public final void forceH5(String url) {
        i iVar = this.f346612b;
        iVar.z();
        iVar.c().f171881a0 = true;
        iVar.c().N();
        if (url == null || n0.K(url)) {
            iVar.c().K0();
            return;
        }
        q0 q0VarC = iVar.c();
        kotlin.jvm.internal.o.g(url, "url");
        m2.j(q0VarC.U(), "reload for:".concat(url), null);
        q0VarC.f171880a.loadUrl(url);
        q0VarC.f171881a0 = true;
    }

    @JavascriptInterface
    public final String getLocalData(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        try {
            lh4.k kVar = y.I;
            return y.K.s(this.f346611a + '-' + key, "");
        } catch (Exception e16) {
            m2.n("MicroMsg.WebPrefetcherInterceptor", e16, "getLocalData:".concat(key), new Object[0]);
            return null;
        }
    }

    @JavascriptInterface
    public final void setLocalData(String key, String data) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(data, "data");
        try {
            lh4.k kVar = y.I;
            ((r4) y.K.i()).A(this.f346611a + '-' + key, data);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebPrefetcherInterceptor", e16, "setLocalData:" + key + ", " + data, new Object[0]);
        }
    }
}
