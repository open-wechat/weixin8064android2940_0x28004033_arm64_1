package com.tencent.mm.plugin.auto.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.q3;
import nt0.n8;
import ql3.f;
import rg0.j1;
import vf1.a;

/* loaded from: classes7.dex */
public class MMAutoMessageHeardReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String strL = c2.l(intent, "key_username");
        if (strL == null) {
            return;
        }
        m2.j("MicroMsg.auto.MMAutoMessageHeardReceiver", "username %s heard", strL);
        if (!j1.i().f345523k || !j1.b().m()) {
            m2.e("MicroMsg.auto.MMAutoMessageHeardReceiver", "kernel or account not ready.", null);
            return;
        }
        if (a.l()) {
            if (!a.n()) {
                m2.j("MicroMsg.auto.MMAutoMessageHeardReceiver", "not open car mode", null);
            } else if (!a.f()) {
                m2.j("MicroMsg.auto.MMAutoMessageHeardReceiver", "not install auto app", null);
            } else {
                f.INSTANCE.idkeyStat(1496L, 2L, 1L, false);
                ((q3) n8.b().s()).d0(strL);
            }
        }
    }
}
