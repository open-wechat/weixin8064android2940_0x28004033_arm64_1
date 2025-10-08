package com.tencent.mm.matrix;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes11.dex */
public class a0 implements uh.g {
    public a0(b0 b0Var) {
    }

    public void a(List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a() && m2.g() <= 1) {
            m2.j("MicroMsg.MatrixOpenGLLeakResultUI", "leak detected, start ui", null);
            new u15.l().e(list);
        }
        int iB = 0;
        int iB2 = 0;
        int iB3 = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            vh.e eVar = (vh.e) list.get(i16);
            vh.b bVar = eVar == null ? null : eVar.f381627f;
            if (bVar != null) {
                if (eVar.c()) {
                    iB2 = (int) (iB2 + bVar.b());
                    if (!eVar.d()) {
                        iB3 = (int) (iB3 + bVar.b());
                    }
                } else {
                    iB = (int) (iB + bVar.b());
                }
            }
        }
        if (iB == 0 && iB2 == 0) {
            return;
        }
        String strValueOf = String.valueOf(iB3);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25641, Integer.valueOf(iB2), Integer.valueOf(iB), strValueOf, String.valueOf(false), "", "", "");
    }
}
