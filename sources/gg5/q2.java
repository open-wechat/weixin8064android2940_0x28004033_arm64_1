package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class q2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        try {
            return !v3.a(context, context.getExternalCacheDir(), lVar != null) ? wf5.a.a() : wf5.a.b();
        } catch (Throwable th6) {
            w3.g("XWebCommandHandler", "handleCommand, loadCachePackage error:" + th6.getMessage());
            return wf5.a.a();
        }
    }
}
