package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Arrays;

/* loaded from: classes8.dex */
public abstract class aa {
    public static final boolean a(b4 b4Var, s record) {
        boolean zUpdateNotify;
        kotlin.jvm.internal.o.g(b4Var, "<this>");
        kotlin.jvm.internal.o.g(record, "record");
        if (b4Var instanceof z9) {
            return ((z9) b4Var).s((w8) record);
        }
        if (b4Var instanceof t8) {
            t8 t8Var = (t8) b4Var;
            x8 x8Var = (x8) record;
            p8 p8Var = t8.f71568f;
            if (p8.a(p8Var, x8Var)) {
                synchronized (t8Var) {
                    try {
                        ht4.i0 i0Var = t8Var.f71570e;
                        long jB = i0Var.b(Thread.currentThread().getId());
                        if (t8Var.x0(x8Var)) {
                            String[] strArr = x8.f71659J;
                            zUpdateNotify = t8Var.updateNotify(x8Var, true, (String[]) Arrays.copyOf(strArr, strArr.length));
                            if (zUpdateNotify && com.tencent.mm.vfs.w6.k(x8Var.field_pkgPath)) {
                                ((y8) ((w3) bv4.n0.c(w3.class))).aa(x8Var.field_pkgPath);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WxaPkgIndexedWithDescStorage", "updateNotify appid:" + x8Var.field_appId + ",newMd5:" + x8Var.field_NewMd5 + ", versionDesc:" + x8Var.field_versionDesc + ", update ret:" + zUpdateNotify, null);
                        } else {
                            boolean zInsertNotify = t8Var.insertNotify(x8Var, true);
                            if (zInsertNotify && com.tencent.mm.vfs.w6.k(x8Var.field_pkgPath)) {
                                ((y8) ((w3) bv4.n0.c(w3.class))).aa(x8Var.field_pkgPath);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WxaPkgIndexedWithDescStorage", "insertNotify appid:" + x8Var.field_appId + ",newMd5:" + x8Var.field_NewMd5 + ", versionDesc:" + x8Var.field_versionDesc + ", insert ret:" + zInsertNotify, null);
                            zUpdateNotify = zInsertNotify;
                        }
                        i0Var.h(jB);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaPkgIndexedWithDescStorage", "insertOrUpdate(" + p8.b(t8.f71568f, x8Var, false, 1, null) + "), exception:" + e16, null);
                    }
                }
                return zUpdateNotify;
            }
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaPkgIndexedWithDescStorage", "insertOrUpdate(" + p8.b(p8Var, x8Var, false, 1, null) + ") invalid record", null);
        }
        return false;
    }

    public static final boolean b(b4 b4Var, s record) {
        boolean zUpdateNotify;
        kotlin.jvm.internal.o.g(b4Var, "<this>");
        kotlin.jvm.internal.o.g(record, "record");
        if (b4Var instanceof z9) {
            return ((z9) b4Var).E((w8) record);
        }
        if (b4Var instanceof t8) {
            t8 t8Var = (t8) b4Var;
            x8 x8Var = (x8) record;
            p8 p8Var = t8.f71568f;
            if (p8.a(p8Var, x8Var)) {
                synchronized (t8Var) {
                    String[] strArr = x8.f71659J;
                    zUpdateNotify = t8Var.updateNotify(x8Var, true, (String[]) Arrays.copyOf(strArr, strArr.length));
                    if (zUpdateNotify && com.tencent.mm.vfs.w6.k(x8Var.field_pkgPath)) {
                        ((y8) ((w3) bv4.n0.c(w3.class))).aa(x8Var.field_pkgPath);
                    }
                }
                return zUpdateNotify;
            }
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaPkgIndexedWithDescStorage", "update(" + p8.b(p8Var, x8Var, false, 1, null) + ") invalid record", null);
        }
        return false;
    }
}
