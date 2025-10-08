package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f79810a = new j();

    public final h21.r a(f fVar) {
        String strB;
        String strB2 = fVar.b("/app-config.json");
        boolean z16 = true;
        if (strB2 == null || strB2.length() == 0) {
            List listA = fVar.a();
            if (listA == null) {
                listA = ph5.p0.f327427d;
            }
            Iterator it = listA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strB = null;
                    break;
                }
                ModulePkgInfo modulePkgInfo = (ModulePkgInfo) it.next();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(modulePkgInfo.name);
                String str = modulePkgInfo.name;
                if (str == null) {
                    str = "";
                }
                sb6.append(wk5.i0.l(str, "/", false) ? "" : "/");
                sb6.append("app-config.json");
                String strB3 = fVar.b(sb6.toString());
                if (strB3 == null || strB3.length() == 0) {
                    strB2 = strB3;
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(modulePkgInfo.name);
                    String str2 = modulePkgInfo.name;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb7.append(wk5.i0.l(str2, "/", false) ? "" : "/");
                    sb7.append("app-config-darkmode.json");
                    strB = fVar.b(sb7.toString());
                    strB2 = strB3;
                }
            }
        } else {
            strB = fVar.b("/app-config-darkmode.json");
        }
        if (strB2 == null || strB2.length() == 0) {
            if (strB != null && strB.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return null;
            }
        }
        String appId = fVar.getAppId();
        if (strB2 == null) {
            strB2 = "{}";
        }
        if (strB == null) {
            strB = "{}";
        }
        return h21.r.h(appId, strB2, strB, fVar.k(), fVar.c());
    }
}
