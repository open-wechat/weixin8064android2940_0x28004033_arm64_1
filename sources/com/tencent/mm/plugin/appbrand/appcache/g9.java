package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.R;
import java.util.Map;

/* loaded from: classes8.dex */
public final class g9 implements h9 {
    static {
        com.tencent.mm.sdk.platformtools.w9.a(R.string.fya);
    }

    public g9(c9 c9Var) {
    }

    public final boolean a(String str, Map map) {
        h21.b5 b5VarV1;
        if (map.get(str) == null) {
            return false;
        }
        String str2 = (String) map.get(str + ".AppID");
        String str3 = (String) map.get(str + ".UserName");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str + ".WithoutToast"), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str + ".Type"), 1);
        String str4 = (String) map.get(str + ".URL");
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) map.get(str + ".StartTime"), com.tencent.mm.sdk.platformtools.x8.i1());
        long jU2 = com.tencent.mm.sdk.platformtools.x8.U((String) map.get(str + ".EndTime"), jU + 7200);
        String str5 = (String) map.get(str + ".MD5");
        if (999 == iO2) {
            b5.da().fa("xml", str4, str5, jU, jU2, iO);
            return true;
        }
        boolean zK = com.tencent.mm.plugin.appbrand.app.h9.ga().k(str2, iO2, str4, str5, jU, jU2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "handle debug notify, appId = %s, username = %s, debugType = %d, url = %s, start = %d, end = %d, md5 = %s, updated = %b", str2, str3, Integer.valueOf(iO2), str4, Long.valueOf(jU), Long.valueOf(jU2), str5, Boolean.valueOf(zK));
        if (zK) {
            com.tencent.mm.plugin.appbrand.config.p.o(str3);
            String str6 = null;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && (b5VarV1 = com.tencent.mm.plugin.appbrand.app.h9.Pa().v1(str2, "nickname")) != null) {
                str6 = b5VarV1.field_nickname;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new f9(this, str2, iO2, str6));
            com.tencent.mm.plugin.appbrand.app.h9.Na().q0(str3, iO2, 2, false, false, 0, 0, null);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.h9
    public void b(String str, Map map) {
        a(".sysmsg.AppBrandNotify.DebugInfoList.DebugInfo", map);
        int i16 = 0;
        do {
            i16++;
        } while (a(".sysmsg.AppBrandNotify.DebugInfoList.DebugInfo" + i16, map));
    }
}
