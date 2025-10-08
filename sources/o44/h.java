package o44;

import android.provider.Settings;
import com.tencent.mm.app.q2;
import com.tencent.mm.sdk.platformtools.a3;
import l44.a0;
import rg0.j1;

/* loaded from: classes9.dex */
public final class h extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a()) {
            if (a0.getService().isTeenMode()) {
                g.f316479a.tryReport();
            }
            if (a0.getService().A2()) {
                f.f316473a.tryReport();
            }
            e eVar = e.f316467a;
            if (eVar.isFreezeNow()) {
                return;
            }
            if (Settings.Secure.getInt(a3.f181960a.getContentResolver(), "minors_mode", 0) == 1) {
                eVar.tryReport();
            }
        }
    }
}
