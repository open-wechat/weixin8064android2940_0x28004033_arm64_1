package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class w1 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("multi_profile_mode");
        a0 a0VarE = b0.e(queryParameter);
        if (!a0VarE.f246893a) {
            w3.g("XWebCommandHandler", "handleCommand, set multi profile mode error, config:" + queryParameter);
            return wf5.a.a();
        }
        int iB = a0VarE.b();
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        if (iB == 0 || iB == 1) {
            x3.f().edit().putInt("multiProfileMode", iB).commit();
        }
        return wf5.a.b();
    }
}
