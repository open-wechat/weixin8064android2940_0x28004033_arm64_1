package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class o2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        try {
            w3.f("XWebCommandHandler", "handleCommand, revertToApkVer, version:" + eg5.g.a(context, Integer.parseInt(uri.getQueryParameter("revert_to_apk"))));
            return wf5.a.b();
        } catch (Throwable th6) {
            w3.g("XWebCommandHandler", "handleCommand, revertToApkVer error:" + th6.getMessage());
            return wf5.a.a();
        }
    }
}
