package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class z {
    public static boolean a(r6 r6Var, Map map) {
        r6[] r6VarArrE;
        if (map == null) {
            map = new HashMap();
        }
        if (r6Var == null || !r6Var.w() || (r6VarArrE = r6Var.E()) == null || r6VarArrE.length == 0) {
            return false;
        }
        for (r6 r6Var2 : r6VarArrE) {
            r6[] r6VarArrE2 = r6Var2.E();
            if (r6VarArrE2 != null && r6VarArrE2.length != 0) {
                ArrayList arrayList = new ArrayList();
                for (r6 r6Var3 : r6VarArrE2) {
                    y yVar = new y(null);
                    yVar.f178263a = r6Var3.getName();
                    String str = r6Var3.o() + "/package";
                    if (w6.k(str)) {
                        yVar.f178264b = str;
                    }
                    r6 r6Var4 = new r6(r6Var3.o() + "/preload_files");
                    if (r6Var4.w()) {
                        r6[] r6VarArrE3 = r6Var4.E();
                        if (r6VarArrE3 == null || r6VarArrE3.length == 0) {
                            arrayList.add(yVar);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            for (r6 r6Var5 : r6VarArrE3) {
                                arrayList2.add(r6Var5.getName());
                            }
                            yVar.f178265c = arrayList2;
                            arrayList.add(yVar);
                        }
                    } else {
                        arrayList.add(yVar);
                    }
                }
                map.put(r6Var2.getName(), arrayList);
            }
        }
        return true;
    }

    public static void b(ec0.f fVar) {
        String strC = l.c();
        r6 r6Var = new r6(strC);
        if ((!r6Var.m() || !r6Var.w()) && fVar != null) {
            fVar.a(null);
        }
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 1001;
        wepkgCrossProcessTask.f178134r = new u(wepkgCrossProcessTask, strC, r6Var, fVar);
        wepkgCrossProcessTask.d();
    }

    public static o c(String str, String str2, String str3, String str4, int i16) throws Throwable {
        if (x8.K0(str) || x8.K0(str3) || x8.K0(str4)) {
            m2.j("MicroMsg.Wepkg.WepkgManager", "pkgid or pkgPath or md5 is null, pkg invalid", null);
            return null;
        }
        r6 r6Var = new r6(z7.a(str3));
        if (!r6Var.m()) {
            m2.j("MicroMsg.Wepkg.WepkgManager", "readCacheWepkg, pkgPath:%s, file dont exist", str3);
            f(str);
            com.tencent.mm.plugin.wepkg.utils.a.c("PkgModified", null, str, str2, 1L, 0L, null);
            return null;
        }
        if (r6Var.z() != i16) {
            m2.j("MicroMsg.Wepkg.WepkgManager", "readCacheWepkg, [server_pkgSize:%d] != [local_pkgSize:%d]", Integer.valueOf(i16), Long.valueOf(r6Var.z()));
            r6Var.l();
            f(str);
            com.tencent.mm.plugin.wepkg.utils.a.c("PkgModified", null, str, str2, 2L, 0L, null);
            return null;
        }
        if (r6Var.z() <= 5242880) {
            String strQ = w6.q(r6Var.t());
            if (!str4.equalsIgnoreCase(strQ)) {
                m2.j("MicroMsg.Wepkg.WepkgManager", "readCacheBigPackage, [server_md5:%s] != [local_md5:%s]", str4, strQ);
                r6Var.l();
                f(str);
                com.tencent.mm.plugin.wepkg.utils.a.c("PkgModified", null, str, str2, 3L, 0L, null);
                return null;
            }
        } else {
            m2.j("MicroMsg.Wepkg.WepkgManager", "readCacheBigPackage fileLength(%d) > checkSize(%d). dont check md5", Long.valueOf(r6Var.z()), 5242880L);
        }
        m2.j("MicroMsg.Wepkg.WepkgManager", "this is big package. localPath: %s", str3);
        o oVar = new o(r6Var);
        if (oVar.f178231b && oVar.f178234e != null) {
            return oVar;
        }
        i.c().g(str, 2, 4);
        return null;
    }

    public static Map d(String str, boolean z16) {
        if (x8.K0(str)) {
            return null;
        }
        HashMap map = new HashMap();
        List<WepkgPreloadFile> listC = o0.c(str);
        if (x8.L0(listC)) {
            return map;
        }
        boolean z17 = false;
        for (WepkgPreloadFile wepkgPreloadFile : listC) {
            if (wepkgPreloadFile != null) {
                if (x8.K0(wepkgPreloadFile.f178149g)) {
                    m2.j("MicroMsg.Wepkg.WepkgManager", "readCachePreloadFiles, pkgPath is null, isAtomic:%s", Boolean.valueOf(z16));
                    if (z16) {
                        e(wepkgPreloadFile.f178147e, wepkgPreloadFile.f178150h);
                        z17 = true;
                    } else {
                        o0.g(str, wepkgPreloadFile.f178150h, "", false, null);
                    }
                } else {
                    r6 r6Var = new r6(wepkgPreloadFile.f178149g);
                    if (r6Var.m()) {
                        long jZ = r6Var.z();
                        int i16 = wepkgPreloadFile.f178154o;
                        if (jZ != i16) {
                            m2.j("MicroMsg.Wepkg.WepkgManager", "readCachePreloadFiles, [server_pkgSize:%d] != [local_pkgSize:%d], isAtomic:%s", Integer.valueOf(i16), Long.valueOf(r6Var.z()), Boolean.valueOf(z16));
                            if (z16) {
                                e(wepkgPreloadFile.f178147e, wepkgPreloadFile.f178150h);
                                r6Var.l();
                                z17 = true;
                            } else {
                                o0.g(str, wepkgPreloadFile.f178150h, "", false, null);
                            }
                        } else {
                            map.put(wepkgPreloadFile.f178150h, wepkgPreloadFile);
                        }
                    } else {
                        m2.j("MicroMsg.Wepkg.WepkgManager", "readCachePreloadFiles, pkgPath:%s, file dont exist, isAtomic:%s", wepkgPreloadFile.f178149g, Boolean.valueOf(z16));
                        if (z16) {
                            e(wepkgPreloadFile.f178147e, wepkgPreloadFile.f178150h);
                            z17 = true;
                        } else {
                            o0.g(str, wepkgPreloadFile.f178150h, "", false, null);
                        }
                    }
                }
            }
        }
        if (z17) {
            return null;
        }
        return map;
    }

    public static void e(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        o0.g(str, str2, "", false, new x(str, new w()));
    }

    public static void f(String str) {
        if (x8.K0(str)) {
            return;
        }
        o0.h(str, "", false, new v());
    }
}
