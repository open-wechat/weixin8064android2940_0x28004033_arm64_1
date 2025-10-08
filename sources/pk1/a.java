package pk1;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a extends jh4.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b context) {
        super("WxGameJsCoreNative", context);
        o.g(context, "context");
    }

    @JavascriptInterface
    public final void error(String str) {
        ((e) ((b) this.f280076b)).getClass();
        if (str == null) {
            return;
        }
        m2.e("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "[game-web-prefetch] js console error: %s", str);
    }

    @JavascriptInterface
    public final void log(String str) {
        ((e) ((b) this.f280076b)).getClass();
        if (str == null) {
            return;
        }
        m2.g();
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        ((e) ((b) this.f280076b)).getClass();
        m2.j("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "[game-web-prefetch] postMessage ignore msg: %s", str);
    }
}
