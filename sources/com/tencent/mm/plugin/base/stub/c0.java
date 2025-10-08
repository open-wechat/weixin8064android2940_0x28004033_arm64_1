package com.tencent.mm.plugin.base.stub;

import android.os.SystemClock;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes9.dex */
public class c0 extends k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("MicroMsg.WXBizLogic", "turn onAppBackground", null);
        e0.f88318g = false;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        e0.f88318g = true;
        e0.f88319h = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.WXBizLogic", "turn onAppForeground", null);
        if (e0.f88313b == null || !j1.a()) {
            return;
        }
        m2.j("MicroMsg.WXBizLogic", "Safe Launch WXBizEntry onAppForeground, enterId:%d", Long.valueOf(c2.i(e0.f88313b, "__BIZ_ENTRY_ENTER_ID", 0L)));
        e0.d();
    }
}
