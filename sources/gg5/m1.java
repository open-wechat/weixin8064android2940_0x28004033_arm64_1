package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class m1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("enable_check_storage", false);
        com.tencent.xweb.t0.f204586a.g(booleanQueryParameter);
        if (booleanQueryParameter) {
            d1.b(context);
        }
        return wf5.a.b();
    }
}
