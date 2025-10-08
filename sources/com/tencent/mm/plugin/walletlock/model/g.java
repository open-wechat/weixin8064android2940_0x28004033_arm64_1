package com.tencent.mm.plugin.walletlock.model;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.autogen.events.StartWalletLockUIEvent;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ox;
import dl.px;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        StartWalletLockUIEvent startWalletLockUIEvent = (StartWalletLockUIEvent) iEvent;
        if (startWalletLockUIEvent != null) {
            ox oxVar = startWalletLockUIEvent.f52200g;
            Intent intent = oxVar.f213795b;
            int intExtra = intent.getIntExtra("key_wallet_lock_type", -1);
            Activity activity = oxVar.f213794a;
            px pxVar = startWalletLockUIEvent.f52201h;
            if (activity != null) {
                m2.j("MicroMsg.StartWalletLockUIListener", "startWalletLockUI type: %d", Integer.valueOf(intExtra));
                if (intExtra == 2) {
                    intent.setClass(oxVar.f213794a, FingerprintWalletLockUI.class);
                } else if (intExtra == 1) {
                    intent.setClass(oxVar.f213794a, GestureGuardLogicUI.class);
                }
                Activity activity2 = oxVar.f213794a;
                int i16 = oxVar.f213796c;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(activity2, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/model/StartWalletLockUIListener", "callback", "(Lcom/tencent/mm/autogen/events/StartWalletLockUIEvent;)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                pxVar.f213881a = true;
            } else {
                pxVar.f213881a = false;
            }
            m2.j("MicroMsg.StartWalletLockUIListener", "isSuccess: %b", Boolean.valueOf(pxVar.f213881a));
        }
        return false;
    }
}
