package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class u1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("mm_webview_mode");
        a0 a0VarE = b0.e(queryParameter);
        if (!a0VarE.f246893a) {
            w3.g("XWebCommandHandler", "handleCommand, set mm webview mode error, config:" + queryParameter);
            return wf5.a.a();
        }
        int iB = a0VarE.b();
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        if (iB < 0 || iB >= com.tencent.xweb.y2.values().length) {
            w3.g("WebDebugCfg", "setWebViewModeForMM, clear mm webview mode");
            x3.f().edit().remove("WebViewModeForMM").commit();
        } else {
            com.tencent.xweb.y2 y2Var = com.tencent.xweb.y2.values()[iB];
            w3.g("WebDebugCfg", "setWebViewModeForMM, set mm webview mode:" + y2Var);
            if (y2Var != null) {
                x3.f().edit().putInt("WebViewModeForMM", y2Var.ordinal()).commit();
            }
        }
        return new wf5.a(true, true);
    }
}
