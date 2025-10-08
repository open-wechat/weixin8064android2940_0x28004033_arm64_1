package gg5;

import android.content.Context;
import android.net.Uri;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class s2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        eg5.k kVar = XWalkEnvironment.f321767a;
        com.tencent.xweb.z2.v(uri.getBooleanQueryParameter("enable_forbid_download_code", false));
        return wf5.a.b();
    }
}
