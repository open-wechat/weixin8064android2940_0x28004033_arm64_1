package rj4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f346635d;

    /* renamed from: e */
    public final /* synthetic */ String f346636e;

    public n(q qVar, String str) {
        this.f346635d = qVar;
        this.f346636e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f346635d.f346640c.evaluateJavascript("javascript:WeixinPrefecherJSBridge._handleMessageFromWeixin(" + this.f346636e + ')', new m());
        } catch (Exception e16) {
            m2.n("MicroMsg.WebPrefetcherJsApiHandler", e16, "doCallback exception", new Object[0]);
        }
    }
}
