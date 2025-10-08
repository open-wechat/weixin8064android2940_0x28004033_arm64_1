package com.tencent.mm.plugin.ipcall.model;

import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import rg0.j1;
import xu4.a0;

/* loaded from: classes10.dex */
public class h implements Runnable {
    public h(IPCallAddressUpdater$1 iPCallAddressUpdater$1) {
    }

    @Override // java.lang.Runnable
    public void run() {
        IListener iListener = i.f133999a;
        try {
            if (!j1.a()) {
                m2.e("MicroMsg.IPCallAddressUpdater", "updateAddressStorage, acc not ready", null);
                return;
            }
            System.currentTimeMillis();
            ArrayList arrayListG0 = r.aa().G0();
            if (arrayListG0 == null || arrayListG0.size() <= 0) {
                return;
            }
            bz2.b.b();
            HashMap map = bz2.b.f18723b;
            if (map != null && map.size() >= 0) {
                bz2.d dVarAa = r.aa();
                long id6 = Thread.currentThread().getId();
                i0 i0Var = dVarAa.f18728d;
                long jB = i0Var instanceof a0 ? ((a0) i0Var).b(id6) : -1L;
                arrayListG0.size();
                Iterator it = arrayListG0.iterator();
                while (it.hasNext()) {
                    bz2.c cVar = (bz2.c) it.next();
                    if (!map.containsKey(cVar.field_contactId)) {
                        long j16 = cVar.systemRowid;
                        r.aa().delete(j16);
                        i.a(j16);
                    }
                }
                for (bz2.c cVar2 : map.values()) {
                    bz2.c cVarO0 = r.aa().O0(cVar2.field_contactId);
                    if (cVarO0 == null || cVarO0.systemRowid == -1) {
                        r.aa().insert(cVar2);
                    } else if (!(cVarO0.y0(cVarO0.field_contactId, cVar2.field_contactId) && cVarO0.y0(cVarO0.field_systemAddressBookUsername, cVar2.field_systemAddressBookUsername) && cVarO0.y0(cVarO0.field_wechatUsername, cVar2.field_wechatUsername))) {
                        r.aa().update(cVarO0.systemRowid, cVar2);
                    }
                }
                r.aa().x0(jB);
                System.currentTimeMillis();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.IPCallAddressUpdater", "updateAddressStorage error:" + e16.getMessage(), null);
        }
    }
}
