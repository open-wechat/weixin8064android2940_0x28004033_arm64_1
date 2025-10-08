package com.tencent.mm.plugin.appbrand.app;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final /* synthetic */ class h9$$f implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ic1.n nVar = (ic1.n) h9.Ma(ic1.n.class);
        if (nVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TipsMsgStorage", "[delete] clean expire message.", null);
            Cursor all = nVar.getAll();
            while (all.moveToNext()) {
                try {
                    TipsMsgInfo tipsMsgInfo = new TipsMsgInfo();
                    tipsMsgInfo.convertFrom(all);
                    if (tipsMsgInfo.field_expireTime < com.tencent.mm.sdk.platformtools.x8.i1()) {
                        ic1.m.b(tipsMsgInfo, 4);
                        ic1.m.a(tipsMsgInfo);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TipsMsgStorage", "[delete] clean expire message. info = " + tipsMsgInfo, null);
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        ai5.b.a(all, th6);
                        throw th7;
                    }
                }
            }
            ai5.b.a(all, null);
        }
    }
}
