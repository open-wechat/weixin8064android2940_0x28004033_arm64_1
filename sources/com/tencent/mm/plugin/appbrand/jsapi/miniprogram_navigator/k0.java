package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class k0 {
    public static void a(String str, String str2, AppBrandStatObject appBrandStatObject) {
        if (appBrandStatObject == null) {
            return;
        }
        String str3 = appBrandStatObject.f82717m;
        if (x8.K0(str3)) {
            return;
        }
        x0.a(str, new j0(str, str2, str3, System.currentTimeMillis(), appBrandStatObject));
    }

    public static void b(int i16, String str, String str2, String str3, long j16) {
        int i17;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str3);
        sb6.append(",");
        sb6.append(str2);
        sb6.append(",");
        sb6.append(str);
        sb6.append(",");
        sb6.append(jCurrentTimeMillis);
        sb6.append(",");
        sb6.append(j16);
        sb6.append(",");
        sb6.append(i16);
        sb6.append(",");
        switch (w4.i(a3.f181960a)) {
            case -1:
                i17 = 255;
                break;
            case 0:
                i17 = 1;
                break;
            case 1:
            case 6:
            case 8:
                i17 = 3;
                break;
            case 2:
            case 5:
            case 7:
                i17 = 2;
                break;
            case 3:
            case 4:
                i17 = 4;
                break;
            case 9:
            default:
                i17 = 6;
                break;
            case 10:
                i17 = 5;
                break;
        }
        sb6.append(i17);
        sb6.append(",,,,");
        com.tencent.mm.plugin.appbrand.report.model.f.a(16004, sb6.toString(), null);
    }
}
