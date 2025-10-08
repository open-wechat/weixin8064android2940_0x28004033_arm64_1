package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import wq4.ej3;
import wq4.gh0;

/* loaded from: classes8.dex */
public final class t6 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u6 f72166d;

    public t6(u6 u6Var) {
        this.f72166d = u6Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        p6 p6Var;
        List list;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("WxaDesktopEntranceShowLogic", "CGI[getwxadesktopentrance] errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0 && fVar != null && (fVar instanceof ej3)) {
            u6 u6Var = this.f72166d;
            LinkedList<gh0> entrance_info = ((ej3) fVar).f398236e;
            kotlin.jvm.internal.o.f(entrance_info, "entrance_info");
            synchronized (u6Var.f72175a) {
                for (gh0 gh0Var : entrance_info) {
                    o6 o6Var = p6.f72136d;
                    int i18 = gh0Var.f399899d;
                    o6Var.getClass();
                    p6[] p6VarArrValues = p6.values();
                    int length = p6VarArrValues.length;
                    int i19 = 0;
                    while (true) {
                        if (i19 >= length) {
                            p6Var = null;
                            break;
                        }
                        p6Var = p6VarArrValues[i19];
                        if (i18 == p6Var.ordinal()) {
                            break;
                        }
                        i19++;
                    }
                    if (p6Var != null && (list = (List) ((LinkedHashMap) u6Var.f72175a).get(p6Var)) != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((q6) it.next()).b(gh0Var);
                        }
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("WxaDesktopEntranceShowLogic", "refresh() cgi return errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        }
        return 0;
    }
}
