package ix;

import android.os.Handler;
import bv4.n0;
import com.tencent.mm.app.r2;
import rg0.j1;

/* loaded from: classes9.dex */
public class f implements r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            ((hs1.g) ((com.tencent.mm.plugin.downloader.api.g) n0.c(com.tencent.mm.plugin.downloader.api.g.class))).da(false);
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            ((hs1.g) ((com.tencent.mm.plugin.downloader.api.g) n0.c(com.tencent.mm.plugin.downloader.api.g.class))).da(true);
        }
    }
}
