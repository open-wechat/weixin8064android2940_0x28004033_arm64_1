package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;

@ve0.a
/* loaded from: classes.dex */
class t4 implements com.tencent.mm.ipcinvoker.j {
    private t4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        boolean zE;
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("appId");
        String string2 = bundle.getString("key");
        String string3 = bundle.getString("value");
        String string4 = bundle.getString("weight");
        String string5 = bundle.getString("expireTime");
        boolean z16 = bundle.getBoolean("autoClean");
        long j16 = bundle.getLong("storeSize");
        Bundle bundle2 = new Bundle();
        if (x8.K0(string3)) {
            boolean zE2 = xi4.c.c().e(string, string2, "", string4, string5, z16, j16, string2);
            bundle2.putBoolean("backIsFile", true);
            bundle2.putString("backFileName", string2);
            zE = zE2;
        } else {
            xi4.c cVarC = xi4.c.c();
            cVarC.getClass();
            zE = cVarC.e(string, string2, string3, string4, string5, z16, string2.getBytes().length + string3.getBytes().length, "");
        }
        bundle2.putBoolean("backRet", zE);
        rVar.a(bundle2);
    }
}
