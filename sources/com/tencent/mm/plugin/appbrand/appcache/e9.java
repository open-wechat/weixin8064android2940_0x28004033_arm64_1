package com.tencent.mm.plugin.appbrand.appcache;

import java.util.LinkedList;
import java.util.Map;
import wq4.rl6;

/* loaded from: classes4.dex */
public final class e9 implements h9 {
    public e9(c9 c9Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.h9
    public void b(String str, Map map) {
        if (map.get(".sysmsg.mmbizwxaconfig") == null) {
            return;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.mmbizwxaconfig.command"), -1);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.mmbizwxaconfig.type"), 0);
        String str2 = (String) map.get(".sysmsg.mmbizwxaconfig.appid");
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.mmbizwxaconfig.configversion"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "handle common config, command = %d, type = %d, appid = %s, configversion = %d", Integer.valueOf(iO), Integer.valueOf(iO2), str2, Integer.valueOf(iO3));
        LinkedList linkedList = new LinkedList();
        rl6 rl6Var = new rl6();
        rl6Var.f409170e = iO3;
        rl6Var.f409169d = iO2;
        linkedList.add(rl6Var);
        h21.g1.b(str2, linkedList, false);
        h21.g1.a(str2, iO2, iO, new d9(this, str2, iO2), true);
    }
}
