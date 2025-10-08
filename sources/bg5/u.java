package bg5;

import android.webkit.WebResourceResponse;
import com.tencent.xweb.y0;
import gg5.w3;

/* loaded from: classes6.dex */
public abstract class u {
    public static WebResourceResponse a(y0 y0Var) {
        String str;
        if (y0Var == null) {
            return null;
        }
        if (y0Var.f204629g) {
            try {
                return new WebResourceResponse(y0Var.f204623a, y0Var.f204624b, y0Var.f204625c, y0Var.f204626d, y0Var.f204627e, y0Var.f204628f);
            } catch (Throwable th6) {
                w3.c("PinusWebDataTrans", "create webkit WebResourceResponse error:" + th6 + ", statusCode:" + y0Var.f204625c);
            }
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(y0Var.f204623a, y0Var.f204624b, y0Var.f204628f);
        if (y0Var.f204625c > 100 && (str = y0Var.f204626d) != null && !str.isEmpty()) {
            webResourceResponse.setStatusCodeAndReasonPhrase(y0Var.f204625c, y0Var.f204626d);
        }
        webResourceResponse.setResponseHeaders(y0Var.f204627e);
        return webResourceResponse;
    }
}
