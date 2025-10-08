package c00;

import bv4.n0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class l extends com.tencent.mm.sdk.event.n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        b00.f fVar = (b00.f) n0.c(b00.f.class);
        boolean zFa = fVar.fa();
        m2.j("MicroMsg.FCM.FCMFeatureService", "fcmUnRegisterEventListener callback loadFCM=" + zFa, null);
        if (!zFa) {
            return false;
        }
        fVar.da();
        return false;
    }
}
