package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class l2 {
    public static Object[] a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return new Object[0];
        }
        Object[] objArr2 = new Object[objArr.length];
        int length = objArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            Object objT = objArr[i16];
            String str = "";
            if (objT == null) {
                objT = "";
            } else if (objT instanceof String) {
                String str2 = (String) objT;
                if (str2.contains(",")) {
                    if (!x8.K0(str2)) {
                        try {
                            String strA = eo.r0.a(str2);
                            if (strA != null) {
                                str = strA;
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ReportUtil", "safeEncode, given %s, e %s", str2, e16);
                        }
                    }
                    objT = str;
                }
                objT = ym5.l.t((String) objT, 0, 1024);
            }
            objArr2[i17] = String.valueOf(objT);
            i16++;
            i17++;
        }
        return objArr2;
    }
}
