package c00;

import bv4.n0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes5.dex */
public class i extends com.tencent.mm.sdk.event.n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        b00.f fVar = (b00.f) n0.c(b00.f.class);
        fVar.getClass();
        if (!j1.a()) {
            return false;
        }
        boolean zFa = fVar.fa();
        m2.j("MicroMsg.FCM.FCMFeatureService", "fcmRegisterEventListener callback loadFCM=" + zFa, null);
        if (!zFa) {
            return false;
        }
        fVar.aa();
        return false;
    }
}
