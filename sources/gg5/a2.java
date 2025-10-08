package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class a2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("inspector", uri.getBooleanQueryParameter("enable_remote_debug", false));
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        x3.f().edit().putBoolean("bEnableRemoteDebug", booleanQueryParameter).commit();
        return !com.tencent.xweb.z2.t(booleanQueryParameter) ? wf5.a.a() : wf5.a.b();
    }
}
