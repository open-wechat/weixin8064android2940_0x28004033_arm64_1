package ty1;

import android.os.Build;
import bv4.n0;
import com.tencent.mm.booter.o;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;

/* loaded from: classes6.dex */
public class f implements c {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ty1.c
    public void a() {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_target26_start_service_switch, -1);
        boolean z16 = true;
        boolean z17 = false;
        if ((iSa == 0) == true) {
            o.h(false);
        } else {
            if ((iSa == 2) == true) {
                String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_target26_start_service_manu_exclusive, "", true);
                Object[] objArr = new Object[1];
                objArr[0] = strFa != null ? strFa : "null";
                m2.j("MicroMsg.TargetStartServiceSingleton", "manufacturers:%s", objArr);
                if (x8.K0(strFa)) {
                    o.h(true);
                } else {
                    String[] strArrSplit = strFa.split(",");
                    int i16 = 0;
                    while (true) {
                        if (i16 >= strArrSplit.length) {
                            break;
                        }
                        if (("" + strArrSplit[i16]).equalsIgnoreCase(Build.MANUFACTURER)) {
                            o.h(false);
                            z17 = true;
                            break;
                        }
                        i16++;
                    }
                    if (!z17) {
                        o.h(true);
                    }
                }
            } else {
                if ((iSa == 1) != false) {
                    String strFa2 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_target26_start_service_manufacturer, "", true);
                    Object[] objArr2 = new Object[1];
                    objArr2[0] = strFa2 != null ? strFa2 : "null";
                    m2.j("MicroMsg.TargetStartServiceSingleton", "manufacturers:%s", objArr2);
                    if (x8.K0(strFa2)) {
                        o.h(false);
                    } else {
                        String[] strArrSplit2 = strFa2.split(",");
                        int i17 = 0;
                        while (true) {
                            if (i17 >= strArrSplit2.length) {
                                z16 = false;
                                break;
                            }
                            if (("" + strArrSplit2[i17]).equalsIgnoreCase(Build.MANUFACTURER)) {
                                o.h(true);
                                break;
                            }
                            i17++;
                        }
                        if (!z16) {
                            o.h(false);
                        }
                    }
                }
            }
        }
        boolean zC = o.c();
        a3.f181960a.getSharedPreferences("service_launch_way", 4).edit().putInt("huawei_switch", zC ? 1 : 0).commit();
        m2.j("MicroMsg.CoreServiceUtil", "setTarget26StartServiceHuawei() enable: %s", Integer.valueOf(zC ? 1 : 0));
    }
}
