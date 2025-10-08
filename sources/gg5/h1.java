package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class h1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("set_config_url");
        if (y3.f(queryParameter) || com.tencent.xweb.t0.f204586a.a()) {
            y3.g(queryParameter);
            return wf5.a.b();
        }
        w3.g("XWebCommandHandler", "handleCommand, set config url error, config url:" + queryParameter);
        return wf5.a.a();
    }
}
