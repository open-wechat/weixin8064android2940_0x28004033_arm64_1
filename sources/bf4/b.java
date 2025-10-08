package bf4;

import af4.r;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.g50;
import wq4.h50;

/* loaded from: classes8.dex */
public final class b extends i {
    public b(com.tencent.mm.protobuf.g ctxBuff, com.tencent.mm.protobuf.g signBuff) {
        o.g(ctxBuff, "ctxBuff");
        o.g(signBuff, "signBuff");
        g50 g50Var = new g50();
        g50Var.f399627e = signBuff;
        g50Var.f399626d = ctxBuff;
        g50Var.f399628f = r.f2940c;
        p(g50Var, new h50(), 5994, "/cgi-bin/micromsg-bin/consumewecoin");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiConsumeWecoinRequest: ctxBuff: " + ctxBuff + ", sign: " + signBuff, null);
    }
}
