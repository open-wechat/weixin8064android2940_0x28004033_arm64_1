package qb2;

import android.telephony.PhoneStateListener;

/* loaded from: classes3.dex */
public final class vb extends PhoneStateListener {
    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i16, String incomingNumber) {
        kotlin.jvm.internal.o.g(incomingNumber, "incomingNumber");
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            k0Var.onCallStateChanged(i16, incomingNumber);
        }
    }
}
