package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class c2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("show_fps", uri.getBooleanQueryParameter("enable_show_fps", false));
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        x3.f().edit().putBoolean("bShowFps", booleanQueryParameter).commit();
        if (lVar != null) {
            lVar.g();
        }
        return wf5.a.b();
    }
}
