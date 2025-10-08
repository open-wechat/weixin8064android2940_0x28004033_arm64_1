package com.tencent.mm.xwebutil;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
final class f0 implements com.tencent.mm.ipcinvoker.k0 {
    private f0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int i16;
        IPCString iPCString = (IPCString) obj;
        Bundle bundle = new Bundle();
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            if (x8.K0(iPCString.f64406d)) {
                i16 = 0;
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(29724, "6");
                kb5.e eVarA = hb5.l.b().a(iPCString.f64406d);
                String[] strArr = eVarA.f288285f;
                if (strArr != null) {
                    int length = strArr.length;
                    int i17 = 0;
                    i16 = 0;
                    while (i17 < length) {
                        arrayList.add(strArr[i17]);
                        i17++;
                        i16 = 4;
                    }
                } else {
                    i16 = 0;
                }
                String[] strArr2 = eVarA.f288283d;
                if (strArr2 != null) {
                    int length2 = strArr2.length;
                    int i18 = 0;
                    while (i18 < length2) {
                        arrayList.add(strArr2[i18]);
                        i18++;
                        i16 = 4;
                    }
                }
                String[] strArr3 = eVarA.f288284e;
                if (strArr3 != null) {
                    int length3 = strArr3.length;
                    int i19 = 0;
                    while (i19 < length3) {
                        arrayList.add(strArr3[i19]);
                        i19++;
                        i16 = 4;
                    }
                }
            }
            if (arrayList.size() != 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(29724, "7");
            }
            bundle.putStringArrayList("ipList", arrayList);
            bundle.putInt("result", i16);
            m2.j("XWeb.MM.GetHostByNameFromHttpTask", "GetHostByNameFromHttpTask, result:" + i16 + ", ipList:" + arrayList, null);
        } catch (Exception e16) {
            m2.n("XWeb.MM.GetHostByNameFromHttpTask", e16, "GetHostByNameFromHttpTask error", new Object[0]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(29724, "8");
        }
        return bundle;
    }
}
