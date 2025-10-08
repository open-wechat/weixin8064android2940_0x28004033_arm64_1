package com.tencent.mm.plugin.scanner;

import com.tencent.mm.storage.d3;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f149383a = new c0();

    public final int a(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        if (z16) {
            return 2;
        }
        return d3.g4(str) ? 9 : 1;
    }

    public final void b(long j16, int i16, ArrayList dataList, ImageQBarDataBean imageQBarDataBean, long j17, int i17, int i18) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[16];
        int i19 = 0;
        objArr[0] = Long.valueOf(j16);
        objArr[1] = Integer.valueOf(dataList.size());
        String string3 = "";
        if (dataList.isEmpty()) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            int i26 = 0;
            for (Object obj : dataList) {
                int i27 = i26 + 1;
                if (i26 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ImageQBarDataBean imageQBarDataBean2 = (ImageQBarDataBean) obj;
                if (i26 != 0) {
                    sb6.append("#");
                }
                sb6.append(imageQBarDataBean2.f149281d);
                i26 = i27;
            }
            string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        objArr[2] = string;
        if (dataList.isEmpty()) {
            string2 = "";
        } else {
            StringBuilder sb7 = new StringBuilder();
            int i28 = 0;
            for (Object obj2 : dataList) {
                int i29 = i28 + 1;
                if (i28 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ImageQBarDataBean imageQBarDataBean3 = (ImageQBarDataBean) obj2;
                if (i28 != 0) {
                    sb7.append("#");
                }
                sb7.append(imageQBarDataBean3.f149290p);
                i28 = i29;
            }
            string2 = sb7.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
        }
        objArr[3] = string2;
        objArr[4] = Integer.valueOf(i16);
        String str = imageQBarDataBean != null ? imageQBarDataBean.f149281d : null;
        if (str == null) {
            str = "";
        }
        objArr[5] = str;
        objArr[6] = Integer.valueOf(imageQBarDataBean != null ? imageQBarDataBean.f149290p : 0);
        objArr[7] = Long.valueOf(j17);
        objArr[8] = "";
        if (!(dataList.isEmpty())) {
            StringBuilder sb8 = new StringBuilder();
            for (Object obj3 : dataList) {
                int i36 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ImageQBarDataBean imageQBarDataBean4 = (ImageQBarDataBean) obj3;
                if (i19 != 0) {
                    sb8.append("#");
                }
                sb8.append(imageQBarDataBean4.f149284g);
                i19 = i36;
            }
            string3 = sb8.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
        }
        objArr[9] = string3;
        objArr[10] = Long.valueOf(System.currentTimeMillis());
        objArr[11] = Integer.valueOf(i17);
        objArr[12] = 0;
        objArr[13] = 0;
        objArr[14] = Integer.valueOf(i18);
        objArr[15] = Long.valueOf(j16);
        g0Var.c(19332, objArr);
    }

    public final void c(long j16, int i16, ArrayList dataList, ImageQBarDataBean imageQBarDataBean, long j17, boolean z16, int i17) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        b(j16, i16, dataList, imageQBarDataBean, j17, z16 ? 2 : 1, i17);
    }

    public final void d(long j16, int i16, int i17, int i18, String url) {
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23040, Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), url);
    }
}
