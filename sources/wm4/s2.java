package wm4;

import java.util.LinkedList;
import wq4.uu6;
import wq4.wu6;

/* loaded from: classes6.dex */
public final class s2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final s2 f393928a = new s2();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        wu6 wu6Var = (wu6) fVar.f66523d;
        String str = v2.f393947e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "CgiWeVisGetDeviceScore: " + i16 + ", " + i17, null);
        if (i16 == 0 && i17 == 0) {
            StringBuilder sb6 = new StringBuilder("loadDeviceScore resp: runScore: ");
            sb6.append(wu6Var.f413759e);
            sb6.append(", size:");
            LinkedList<uu6> linkedList = wu6Var.f413758d;
            sb6.append(linkedList.size());
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            for (uu6 uu6Var : linkedList) {
                com.tencent.mm.sdk.platformtools.m2.j(v2.f393947e, "resp: cpu:" + uu6Var.f411986d + ", gpu:" + uu6Var.f411987e, null);
            }
            v2 v2Var = v2.f393946d;
            com.tencent.mm.sdk.platformtools.r4 r4VarFa = v2Var.fa();
            p3 p3Var = p3.f393888a;
            r4VarFa.C("need_run_score", Boolean.parseBoolean(wu6Var.f413759e));
            v2Var.fa().y("score_cgi_time", System.currentTimeMillis());
            uu6 uu6Var2 = (uu6) ph5.n0.X(linkedList);
            if (uu6Var2 != null) {
                v2Var.fa().w("cpu_score", uu6Var2.f411986d);
                v2Var.fa().w("gpu_score", uu6Var2.f411987e);
            }
        }
        return oh5.f0.f319900a;
    }
}
