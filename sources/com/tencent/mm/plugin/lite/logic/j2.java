package com.tencent.mm.plugin.lite.logic;

import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.z14;

/* loaded from: classes11.dex */
final class j2 implements com.tencent.mm.ipcinvoker.j {
    private j2() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("appId");
        long j16 = bundle.getLong("timeout");
        if (j16 <= 0) {
            j16 = 20000;
        }
        long j17 = j16;
        int i16 = bundle.getInt("from");
        boolean z16 = bundle.getBoolean("syncCheckUpdate");
        z0.r().p();
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(string, null);
        if (!z0.r().F(wxaLiteAppInfoX)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "no need check pay liteapp, info: %s", wxaLiteAppInfoX.toString());
            rVar.a(new IPCBoolean(true));
            return;
        }
        z0.r().m(string, wxaLiteAppInfoX, z16, i16, j17, null, new h2(this, rVar));
        c2 c2Var = (c2) ((ConcurrentHashMap) z0.r().f135458e).get(string);
        LinkedList linkedList = new LinkedList();
        if (wxaLiteAppInfoX != null) {
            z14 z14Var = new z14();
            z14Var.f415685d = FlattProperty.PROC_MM;
            z14Var.f415686e = wxaLiteAppInfoX.iLinkVersion;
            linkedList.add(z14Var);
        }
        ((k40.e) ((l40.h) bv4.n0.c(l40.h.class))).da(string, null, linkedList, new i2(this, string, null, wxaLiteAppInfoX, c2Var));
    }
}
