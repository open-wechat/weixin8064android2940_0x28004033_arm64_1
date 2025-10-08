package u00;

import android.os.Handler;
import com.tencent.mm.app.r2;
import qb2.sd;
import qb2.td;
import rd5.t0;
import rg0.j1;

/* loaded from: classes6.dex */
public final class s implements r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (j1.a()) {
            ((t0) t0.f344539d).h(sd.f334923d, "Finder.LiveExceptionMonitor");
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a()) {
            ((t0) t0.f344539d).h(td.f334963d, "Finder.LiveExceptionMonitor");
        }
    }
}
