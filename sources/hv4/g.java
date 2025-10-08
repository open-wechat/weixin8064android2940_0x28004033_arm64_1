package hv4;

import android.telephony.PhoneStateListener;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class g extends PhoneStateListener {
    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i16, String incomingNumber) {
        o.g(incomingNumber, "incomingNumber");
        super.onCallStateChanged(i16, incomingNumber);
        k.f265352d.getClass();
        ha0.f fVar = k.f265361p;
        if (fVar != null) {
            fVar.a(i16);
        }
    }
}
