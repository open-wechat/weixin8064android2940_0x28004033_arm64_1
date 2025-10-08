package com.tencent.mm.plugin.ipcall;

import com.tencent.mm.storage.y2;
import nt0.n8;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class k {
    public static boolean a() {
        if (j1.a()) {
            if (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("WCOEntranceSwitch", 0) > 0) {
                n8.b().q().x(y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN, Boolean.TRUE);
                return true;
            }
            n8.b().q().x(y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN, Boolean.FALSE);
        }
        return false;
    }
}
