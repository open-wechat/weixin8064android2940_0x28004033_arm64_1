package gg5;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class s1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("set_tools_config");
        if (uri.toString().contains("set_web_config")) {
            queryParameter = uri.getQueryParameter("set_web_config");
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            com.tencent.xweb.t0.f204586a.k("tools", com.tencent.xweb.f1.valueOf(queryParameter));
            return wf5.a.b();
        }
        w3.g("XWebCommandHandler", "handleCommand, set tools config error, config:" + queryParameter);
        return wf5.a.a();
    }
}
