package com.tencent.mm.console;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.v9;
import nt0.id;
import nt0.jd;

/* loaded from: classes6.dex */
public class p3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) throws NumberFormatException {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "extras is null", null);
            return;
        }
        int i16 = Integer.parseInt(String.valueOf(extras.get("set_xid")));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "#BRANDS_XID, set_xid = " + i16, null);
        if (i16 >= 0) {
            com.tencent.mm.sdk.platformtools.r4 r4VarS = jd.s("xagreement_test_configs");
            if (r4VarS != null) {
                r4VarS.putInt("test_xagreement_id", i16);
            }
            id.a();
        }
    }
}
