package s5;

import android.net.Uri;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.reflect.Proxy;

/* loaded from: classes15.dex */
public abstract class n {
    public static void a(WebMessagePort webMessagePort) {
        webMessagePort.close();
    }

    public static WebMessage b(r5.h hVar) throws IllegalArgumentException {
        String str = hVar.f342043b;
        r5.j[] jVarArr = hVar.f342042a;
        WebMessagePort[] webMessagePortArr = null;
        if (jVarArr != null) {
            int length = jVarArr.length;
            WebMessagePort[] webMessagePortArr2 = new WebMessagePort[length];
            for (int i16 = 0; i16 < length; i16++) {
                a0 a0Var = (a0) jVarArr[i16];
                if (a0Var.f351873a == null) {
                    k0 k0Var = f0.f351884a;
                    a0Var.f351873a = (WebMessagePort) k0Var.f351890a.convertWebMessagePort(Proxy.getInvocationHandler(null));
                }
                webMessagePortArr2[i16] = a0Var.f351873a;
            }
            webMessagePortArr = webMessagePortArr2;
        }
        return new WebMessage(str, webMessagePortArr);
    }

    public static WebMessagePort[] c(WebView webView) {
        return webView.createWebMessageChannel();
    }

    public static r5.h d(WebMessage webMessage) {
        r5.j[] jVarArr;
        String data = webMessage.getData();
        WebMessagePort[] ports = webMessage.getPorts();
        if (ports == null) {
            jVarArr = null;
        } else {
            r5.j[] jVarArr2 = new r5.j[ports.length];
            for (int i16 = 0; i16 < ports.length; i16++) {
                jVarArr2[i16] = new a0(ports[i16]);
            }
            jVarArr = jVarArr2;
        }
        return new r5.h(data, jVarArr);
    }

    public static CharSequence e(WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    public static int f(WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    public static boolean g(WebSettings webSettings) {
        return webSettings.getOffscreenPreRaster();
    }

    public static void h(WebMessagePort webMessagePort, WebMessage webMessage) {
        webMessagePort.postMessage(webMessage);
    }

    public static void i(WebView webView, long j16, r5.l lVar) {
        webView.postVisualStateCallback(j16, new m(lVar));
    }

    public static void j(WebView webView, WebMessage webMessage, Uri uri) {
        webView.postWebMessage(webMessage, uri);
    }

    public static void k(WebSettings webSettings, boolean z16) {
        webSettings.setOffscreenPreRaster(z16);
    }

    public static void l(WebMessagePort webMessagePort, r5.i iVar) {
        webMessagePort.setWebMessageCallback(new k(iVar));
    }

    public static void m(WebMessagePort webMessagePort, r5.i iVar, Handler handler) {
        webMessagePort.setWebMessageCallback(new l(iVar), handler);
    }
}
