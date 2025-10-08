package com.tencent.mm.sdk.platformtools;

import android.telephony.SignalStrength;

/* loaded from: classes11.dex */
public final class g0 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f182089a;

    public g0(int i16) {
        this.f182089a = i16;
    }

    public void a(SignalStrength signalStrength) {
        kotlin.jvm.internal.o.g(signalStrength, "signalStrength");
        j0 j0Var = v0.f182549e;
        int i16 = this.f182089a;
        j0Var.f182289a = i16;
        if (i16 == 1) {
            j0Var.f182290b = signalStrength.getGsmSignalStrength();
        } else {
            if (i16 != 2) {
                return;
            }
            j0Var.f182291c = signalStrength.getCdmaDbm();
        }
    }
}
