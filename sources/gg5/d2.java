package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class d2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("save_page", uri.getBooleanQueryParameter("enable_show_save_page", false));
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        x3.f().edit().putBoolean("bShowSavePage", booleanQueryParameter).commit();
        if (lVar != null) {
            lVar.a();
        }
        return wf5.a.b();
    }
}
