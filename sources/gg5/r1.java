package gg5;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class r1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("set_mm_config");
        if (!TextUtils.isEmpty(queryParameter)) {
            com.tencent.xweb.t0.f204586a.k("mm", com.tencent.xweb.f1.valueOf(queryParameter));
            return new wf5.a(true, true);
        }
        w3.g("XWebCommandHandler", "handleCommand, set mm config error, config:" + queryParameter);
        return wf5.a.a();
    }
}
