package com.tencent.mm.plugin.appbrand;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public class hf implements ia1.p0 {
    @Override // ia1.p0
    public boolean a(String str) {
        boolean zContains;
        Set set = ma1.g.f303673a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            zContains = true;
        } else {
            zContains = ((HashSet) ma1.g.f303673a).contains(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
        }
        if (!zContains) {
            return nf.a(1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcWssSwitchLogic", "isWcWssOpen : true for hardcode case", null);
        return true;
    }

    @Override // ia1.p0
    public boolean b(String str) {
        return nf.b(1);
    }
}
