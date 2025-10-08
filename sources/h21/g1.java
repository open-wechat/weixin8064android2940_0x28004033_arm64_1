package h21;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.rl6;
import wq4.s03;
import wq4.t03;
import wq4.u03;

/* loaded from: classes4.dex */
public abstract class g1 {
    public static String a(String str, int i16, int i17, f1 f1Var, boolean z16) {
        if (h9.ya() == null) {
            return "";
        }
        boolean z17 = false;
        int iO = h9.ya() == null ? 0 : x8.O(h9.ya().G0(String.format("%s_%s_local_version", str, Integer.valueOf(i16)), "0"), 0);
        int iO2 = h9.ya() == null ? 0 : x8.O(h9.ya().G0(String.format("%s_%s_server_version", str, Integer.valueOf(i16)), "0"), 0);
        String strB = d1.b(str, i16);
        if (iO2 != 0 && (x8.K0(strB) || iO2 > iO)) {
            z17 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonConfigManager", "getConfig the server_version is %d ,the local_version is %d", Integer.valueOf(iO2), Integer.valueOf(iO));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonConfigManager", "the config is \n %s \n isShouldSyncFromServer:%b", strB, Boolean.valueOf(z17));
        if (z17) {
            if (z16) {
                b1 b1Var = new b1(f1Var, str);
                LinkedList linkedList = new LinkedList();
                s03 s03Var = new s03();
                s03Var.f409486d = str;
                s03Var.f409487e = i16;
                s03Var.f409488f = iO2;
                s03Var.f409489g = i17;
                linkedList.add(s03Var);
                c(linkedList, b1Var);
            }
        } else if (f1Var != null) {
            f1Var.a(strB);
        }
        return strB;
    }

    public static void b(String str, LinkedList linkedList, boolean z16) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonConfigManager", "setVersion, app_id is null", null);
            return;
        }
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonConfigManager", "setVersion, versionItems is empty", null);
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            rl6 rl6Var = (rl6) it.next();
            int i16 = rl6Var.f409170e;
            int iO = h9.ya() != null ? x8.O(h9.ya().G0(String.format("%s_%s_local_version", str, Integer.valueOf(rl6Var.f409169d)), "0"), 0) : 0;
            int i17 = rl6Var.f409170e;
            d1.d(str, rl6Var.f409169d, i17);
            if (i17 != 0) {
                if (i17 > iO) {
                    int i18 = rl6Var.f409169d;
                    int i19 = rl6Var.f409170e;
                    s03 s03Var = new s03();
                    s03Var.f409486d = str;
                    s03Var.f409487e = i18;
                    s03Var.f409488f = i19;
                    linkedList2.add(s03Var);
                } else if (i17 != iO) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonConfigManager", "local_version:%d, server_version:%d", Integer.valueOf(iO), Integer.valueOf(i17));
                    if (x8.K0(d1.b(str, rl6Var.f409169d))) {
                        int i26 = rl6Var.f409169d;
                        int i27 = rl6Var.f409170e;
                        s03 s03Var2 = new s03();
                        s03Var2.f409486d = str;
                        s03Var2.f409487e = i26;
                        s03Var2.f409488f = i27;
                        linkedList2.add(s03Var2);
                    }
                } else if (x8.K0(d1.b(str, rl6Var.f409169d))) {
                    int i28 = rl6Var.f409169d;
                    int i29 = rl6Var.f409170e;
                    s03 s03Var3 = new s03();
                    s03Var3.f409486d = str;
                    s03Var3.f409487e = i28;
                    s03Var3.f409488f = i29;
                    linkedList2.add(s03Var3);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonConfigManager", "setVersion appid:%s,versionItems.size:%d,getAppConfigItems.size:%d", str, Integer.valueOf(linkedList.size()), Integer.valueOf(linkedList2.size()));
        if (!z16 || linkedList2.size() == 0) {
            return;
        }
        c(linkedList2, new a1(str));
    }

    public static void c(LinkedList linkedList, e1 e1Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.lbs.w.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/getappconfig";
        lVar.f66575b = new u03();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        t03 t03Var = new t03();
        t03Var.f410360d = linkedList;
        lVar.f66574a = t03Var;
        com.tencent.mm.modelbase.c3.d(lVar.a(), new c1(e1Var), true);
    }
}
