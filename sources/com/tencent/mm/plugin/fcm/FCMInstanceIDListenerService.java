package com.tencent.mm.plugin.fcm;

import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdService;
import com.tencent.mm.sdk.platformtools.m2;
import e12.b;
import e12.f;
import oh5.g;
import rd5.t0;
import rg0.j1;

/* loaded from: classes10.dex */
public class FCMInstanceIDListenerService extends FirebaseInstanceIdService {
    @Override // com.google.firebase.iid.FirebaseInstanceIdService
    public void e() {
        String strC = FirebaseInstanceId.b().c();
        m2.j("MicroMsg.FCM.FCMInstanceIDListenerService", "Refreshed token: " + strC, null);
        if (!j1.b().n()) {
            m2.s("MicroMsg.FCM.FCMInstanceIDListenerService", "User is not logined, not reg token", null);
            return;
        }
        b bVarB = b.b();
        if (bVarB == null) {
            m2.s("MicroMsg.FCM.FCMInstanceIDListenerService", "fcmRegister null, not reg token", null);
            return;
        }
        g gVar = f.f217695a;
        ((t0) t0.f344539d).A("MicroMsg.FCM.FcmTokenManager");
        bVarB.c(strC);
    }
}
