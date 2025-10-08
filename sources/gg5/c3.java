package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class c3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        eg5.h.a(uri.getBooleanQueryParameter("enable_auto_check_update", false));
        return wf5.a.b();
    }
}
