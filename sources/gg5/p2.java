package gg5;

import android.content.Context;
import android.net.Uri;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class p2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("set_apk_version");
        if (uri.toString().contains("set_apkver")) {
            queryParameter = uri.getQueryParameter("set_apkver");
        }
        try {
            int i16 = Integer.parseInt(queryParameter);
            String str = "1.0." + queryParameter;
            String strB = a.b();
            eg5.k kVar = XWalkEnvironment.f321767a;
            o3.e(i16, str, strB);
            w3.f("XWebCommandHandler", "handleCommand, setApkVersion, version:" + i16);
            return wf5.a.b();
        } catch (Throwable th6) {
            w3.g("XWebCommandHandler", "handleCommand, setApkVersion error:" + th6.getMessage());
            return wf5.a.a();
        }
    }
}
