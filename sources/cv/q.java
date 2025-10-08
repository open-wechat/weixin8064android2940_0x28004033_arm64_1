package cv;

import com.tencent.wechat.mm.biz.v3;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class q implements com.tencent.wechat.mm.biz.d {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.wechat.mm.biz.c f206304a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f206305b = new LinkedHashMap();

    public final g2 a(v3 v3Var) {
        com.tencent.wechat.mm.biz.j2 j2Var;
        com.tencent.wechat.mm.biz.j2 j2Var2;
        com.tencent.wechat.mm.biz.j2 j2Var3;
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        int iK = uVar != null ? ((rj1.f0) uVar).k() : -1;
        long j16 = v3Var != null ? v3Var.f203589d : 0L;
        Integer numValueOf = v3Var != null ? Integer.valueOf(v3Var.f203590e) : null;
        Integer numValueOf2 = v3Var != null ? Integer.valueOf(v3Var.f203591f) : null;
        Integer numValueOf3 = v3Var != null ? Integer.valueOf(v3Var.f203592g) : null;
        LinkedList linkedList = v3Var != null ? v3Var.f203593h : null;
        Integer numValueOf4 = Integer.valueOf(iK);
        Long lValueOf = (v3Var == null || (j2Var3 = v3Var.f203594i) == null) ? null : Long.valueOf(j2Var3.f203260d);
        Long lValueOf2 = (v3Var == null || (j2Var2 = v3Var.f203594i) == null) ? null : Long.valueOf(j2Var2.f203261e);
        Integer numValueOf5 = (v3Var == null || (j2Var = v3Var.f203594i) == null) ? null : Integer.valueOf(j2Var.f203262f);
        com.tencent.mm.storage.j0 j0Var = com.tencent.mm.storage.j0.f183492a;
        String str = com.tencent.mm.storage.j0.f183497f;
        if (str == null) {
            str = "";
        }
        return new g2(j16, numValueOf, numValueOf2, numValueOf3, linkedList, numValueOf4, lValueOf, lValueOf2, numValueOf5, str);
    }
}
