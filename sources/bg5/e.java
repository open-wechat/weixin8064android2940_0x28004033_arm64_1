package bg5;

import com.tencent.xweb.WebView;
import com.tencent.xweb.q0;
import gg5.w3;
import java.net.URISyntaxException;

/* loaded from: classes6.dex */
public class e implements zf5.b {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.xweb.pinus.sdk.c f15746a;

    public e() {
        w3.c("PinusCookieManagerWrapper", "PinusCookieManagerWrapper, Default.");
        if (!"Default".equals(com.tencent.xweb.pinus.sdk.a.f204362b)) {
            synchronized (com.tencent.xweb.pinus.sdk.b.class) {
                com.tencent.xweb.pinus.sdk.a.f204361a = new com.tencent.xweb.pinus.sdk.b();
                com.tencent.xweb.pinus.sdk.a.f204362b = "Default";
            }
        }
        this.f15746a = com.tencent.xweb.pinus.sdk.a.f204361a;
    }

    @Override // zf5.b
    public String a(String str) {
        try {
            return this.f15746a.a(new q0(str).toString());
        } catch (URISyntaxException e16) {
            w3.d("PinusCookieManagerWrapper", "getCookie, Unable to get cookies due to error parsing URL: " + str, e16);
            return null;
        }
    }

    @Override // zf5.b
    public void b(String str, String str2) {
        try {
            this.f15746a.b(new q0(str).toString(), str2);
        } catch (URISyntaxException e16) {
            w3.d("PinusCookieManagerWrapper", "setCookie, Not setting cookie due to error parsing URL: " + str, e16);
        }
    }

    @Override // zf5.b
    public void c() {
        this.f15746a.c();
    }

    @Override // zf5.b
    public void d(boolean z16) {
        w3.f("PinusCookieManagerWrapper", "setAcceptCookie:" + z16);
        this.f15746a.d(z16);
    }

    @Override // zf5.b
    public void e() {
        w3.f("PinusCookieManagerWrapper", "removeAllCookie");
        this.f15746a.e();
    }

    @Override // zf5.b
    public void f(WebView webView, boolean z16) {
        w3.f("PinusCookieManagerWrapper", "setAcceptThirdPartyCookies:" + z16);
    }

    @Override // zf5.b
    public void flush() {
        this.f15746a.flush();
    }

    public e(com.tencent.xweb.pinus.sdk.c cVar) {
        this.f15746a = cVar;
    }
}
