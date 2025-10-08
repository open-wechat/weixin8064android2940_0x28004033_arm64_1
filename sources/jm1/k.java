package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.t90;
import wq4.u90;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class k extends s {
    public k(String marchantId) {
        kotlin.jvm.internal.o.g(marchantId, "marchantId");
        t90 t90Var = new t90();
        yf5 u90Var = new u90();
        t90Var.f410591d = marchantId;
        p(t90Var, u90Var, 1768, "/cgi-bin/mmpay-bin/mktdeletemchinlist");
        m2.j("MicroMsg.CgiDeleteMchInList", "delete mch: %s", marchantId);
    }
}
