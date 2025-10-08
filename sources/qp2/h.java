package qp2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import tq4.pg;
import wq4.hu;

/* loaded from: classes2.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final hu a(com.tencent.mm.modelbase.f fVar) {
        v0 reqResp;
        pg respObj;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        n1 n1Var = fVar.f66524e;
        if (n1Var == null || (reqResp = n1Var.getReqResp()) == null || (respObj = reqResp.getRespObj()) == null) {
            return null;
        }
        return respObj.getProfile();
    }

    public final long b(int i16) {
        Long l16 = (Long) j.f338749s.get(i16);
        if (l16 == null) {
            return 0L;
        }
        return l16.longValue();
    }
}
