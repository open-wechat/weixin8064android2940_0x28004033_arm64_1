package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class f1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        return !wf5.u.b(context, uri.getQueryParameter("check_plugin_update"), "1", lVar != null) ? wf5.a.a() : wf5.a.b();
    }
}
