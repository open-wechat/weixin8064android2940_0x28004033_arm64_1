package gg5;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class g1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("set_gray_value");
        if (uri.toString().contains("set_grayvalue")) {
            queryParameter = uri.getQueryParameter("set_grayvalue");
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return wf5.a.a();
        }
        try {
            u3.e(Integer.parseInt(queryParameter));
            return wf5.a.b();
        } catch (Exception e16) {
            w3.g("XWebCommandHandler", "handleCommand, set gray value error:" + e16.getMessage());
            return wf5.a.a();
        }
    }
}
