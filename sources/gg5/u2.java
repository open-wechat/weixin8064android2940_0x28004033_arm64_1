package gg5;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class u2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("delete_origin");
        if (TextUtils.isEmpty(queryParameter)) {
            return wf5.a.a();
        }
        com.tencent.xweb.a1.c().b(queryParameter);
        return wf5.a.b();
    }
}
