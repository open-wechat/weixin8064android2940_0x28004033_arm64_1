package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class y implements y20.q {
    @Override // y20.q
    public void a(y20.l lVar) {
    }

    @Override // y20.q
    public void b(String str, List list) {
    }

    @Override // y20.q
    public void c(String str, List list) throws JSONException {
        if (str.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = z0.r().s(null);
            int i16 = wxaLiteAppBaselibInfoS != null ? wxaLiteAppBaselibInfoS.iLinkVersion : 0;
            if (list == null || list.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "onReceiveCheckResource resources.count = 0, projectId: ".concat(str), null);
                z0.r().h(null);
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                y20.p pVar = (y20.p) it.next();
                if (pVar.f428778a.equals(FlattProperty.PROC_MM)) {
                    Integer numValueOf = Integer.valueOf(i16);
                    int i17 = pVar.f428779b;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "onReceiveCheckResource projectId: %s, ilinkVersion: %d, resourceVersion: %d", str, numValueOf, Integer.valueOf(i17));
                    if (i16 < i17) {
                        z0.r().h(null);
                    }
                }
            }
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
        int i18 = wxaLiteAppInfoX != null ? wxaLiteAppInfoX.iLinkVersion : 0;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "onReceiveCheckResource resources.count = 0, projectId: ".concat(str), null);
            z0.r().l(str, false, 3, 0L, null, null);
            return;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            y20.p pVar2 = (y20.p) it5.next();
            if (pVar2.f428778a.equals(FlattProperty.PROC_MM)) {
                Integer numValueOf2 = Integer.valueOf(i18);
                int i19 = pVar2.f428779b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "onReceiveCheckResource projectId: %s, ilinkVersion: %d, resourceVersion: %d", str, numValueOf2, Integer.valueOf(i19));
                if (i18 < i19) {
                    z0.r().l(str, false, 3, 0L, null, null);
                }
            }
        }
    }

    @Override // y20.q
    public void d(String str, String str2, int i16, String str3) {
    }
}
