package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class g2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        try {
            com.tencent.xweb.b bVarM = com.tencent.xweb.b.m();
            synchronized (bVarM) {
                synchronized (bVarM) {
                    bVarM.b(null, "0", false);
                }
                eg5.h0.d("cfg_update", 0, 0);
                return wf5.a.b();
            }
            eg5.h0.d("cfg_update", 0, 0);
            return wf5.a.b();
        } catch (Exception e16) {
            w3.g("XWebCommandHandler", "handleCommand, clear config commands error:" + e16.getMessage());
            return wf5.a.a();
        }
    }
}
