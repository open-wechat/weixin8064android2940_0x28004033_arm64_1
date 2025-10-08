package bf4;

import af4.r;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.ig0;
import wq4.jg0;

/* loaded from: classes8.dex */
public final class c extends i {
    public c(String token, com.tencent.mm.protobuf.g ctxBuff, com.tencent.mm.protobuf.g sign, String str, int i16) {
        o.g(token, "token");
        o.g(ctxBuff, "ctxBuff");
        o.g(sign, "sign");
        ig0 ig0Var = new ig0();
        ig0Var.f401559d = ctxBuff;
        ig0Var.f401560e = sign;
        ig0Var.f401561f = token;
        ig0Var.f401562g = str;
        ig0Var.f401563h = i16;
        ig0Var.f401564i = r.f2940c;
        p(ig0Var, new jg0(), 5991, "/cgi-bin/micromsg-bin/encashincome");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiEncashIncomeRequest: ctx_buff: " + ctxBuff + ", sign: " + sign, null);
    }
}
