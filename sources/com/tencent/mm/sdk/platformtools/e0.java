package com.tencent.mm.sdk.platformtools;

import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;

/* loaded from: classes11.dex */
public final class e0 extends PhoneStateListener {

    /* renamed from: a, reason: collision with root package name */
    public d0 f182039a;

    @Override // android.telephony.PhoneStateListener
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
        kotlin.jvm.internal.o.g(signalStrength, "signalStrength");
        super.onSignalStrengthsChanged(signalStrength);
        d0 d0Var = this.f182039a;
        if (d0Var != null) {
            ((g0) d0Var).a(signalStrength);
        }
    }
}
