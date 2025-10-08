package qb2;

import android.content.Intent;
import android.telephony.SignalStrength;

/* loaded from: classes13.dex */
public final class ra implements ha0.f {
    @Override // ha0.f
    public void a(int i16) {
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            k0Var.onCallStateChanged(i16, "0");
        }
    }

    @Override // ha0.f
    public void b(Intent intent) {
    }

    @Override // ha0.f
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
    }
}
