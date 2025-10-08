package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import r53.a4;

/* loaded from: classes6.dex */
public class m2 implements a4 {
    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) throws NumberFormatException, UnsupportedEncodingException {
        if (!rg0.j1.a()) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppNewXmlConsumer", "liteapp consumeNewXml subtype: %s values: %s", str, map.toString());
        if (!map.containsKey(".sysmsg.mmlite.pkg_cdn_url") || !map.containsKey(".sysmsg.mmlite.app_id") || !map.containsKey(".sysmsg.mmlite.pkg_ecsda_pubkey") || !map.containsKey(".sysmsg.mmlite.pkg_md5")) {
            return null;
        }
        if (((String) map.get(".sysmsg.mmlite.app_id")).equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
            hj1.q qVar = new hj1.q();
            qVar.f262088a = (String) map.get(".sysmsg.mmlite.app_id");
            qVar.f262091d = (String) map.get(".sysmsg.mmlite.pkg_cdn_url");
            qVar.f262092e = (String) map.get(".sysmsg.mmlite.pkg_md5");
            qVar.f262094g = (String) map.get(".sysmsg.mmlite.pkg_ecsda_pubkey");
            y0.INSTANCE.c(qVar, "debug", null, null, new l2(this));
        } else {
            hj1.q qVar2 = new hj1.q();
            qVar2.f262088a = (String) map.get(".sysmsg.mmlite.app_id");
            qVar2.f262091d = (String) map.get(".sysmsg.mmlite.pkg_cdn_url");
            qVar2.f262092e = (String) map.get(".sysmsg.mmlite.pkg_md5");
            qVar2.f262094g = (String) map.get(".sysmsg.mmlite.pkg_ecsda_pubkey");
            String[] strArrC = new String[2];
            int i16 = 0;
            if (map.containsKey(".sysmsg.mmlite.entry") && !((String) map.get(".sysmsg.mmlite.entry")).isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppNewXmlConsumer", "liteapp consumeNewXml entry:" + ((String) map.get(".sysmsg.mmlite.entry")), null);
                strArrC = s03.w.c((String) map.get(".sysmsg.mmlite.entry"), false);
            }
            String[] strArr = strArrC;
            if (map.containsKey(".sysmsg.mmlite.is_half_screen") && !((String) map.get(".sysmsg.mmlite.is_half_screen")).isEmpty()) {
                i16 = Integer.parseInt((String) map.get(".sysmsg.mmlite.is_half_screen"));
            }
            int i17 = i16;
            y0.INSTANCE.b(qVar2, "debug", null, null, new k2(this, strArr, i17, (1 == i17 && map.containsKey(".sysmsg.mmlite.height_percent") && !((String) map.get(".sysmsg.mmlite.height_percent")).isEmpty()) ? Integer.parseInt((String) map.get(".sysmsg.mmlite.height_percent")) / 100.0f : 0.0d));
        }
        return null;
    }
}
