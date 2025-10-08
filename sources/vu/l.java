package vu;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.Map;
import ph5.q0;

/* loaded from: classes12.dex */
public final class l {

    /* renamed from: a */
    public static final l f386164a = new l();

    public com.tencent.wechat.mm.brand_service.h a(i8 info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        Map mapC = da.c(info.j(), "msg", null);
        if (mapC == null) {
            mapC = q0.f327432d;
        }
        com.tencent.wechat.mm.brand_service.h hVar = new com.tencent.wechat.mm.brand_service.h();
        hVar.f203814u = info.getType();
        hVar.f203802f = info.V0();
        hVar.f203803g = info.P0();
        hVar.F = info.getMsgId();
        hVar.f203804h = info.getCreateTime();
        hVar.f203805i = info.S0() == 4 ? 1 : 0;
        hVar.f203806m = -1;
        hVar.G = info.getType() == -1879048173 ? 2 : 1;
        hVar.f203813t = info.j();
        hVar.f203816w = info.G;
        hVar.f203806m = -1;
        hVar.G = info.getType() == -1879048173 ? 2 : 1;
        String str = (String) mapC.get(".msg.appmsg.template_id");
        if (str == null) {
            str = "";
        }
        hVar.H = str;
        hVar.A = i16;
        return hVar;
    }

    public i8 b(com.tencent.wechat.mm.brand_service.h bizMsgInfo) {
        kotlin.jvm.internal.o.g(bizMsgInfo, "bizMsgInfo");
        i8 i8Var = new i8();
        i8Var.f183485b2 = bizMsgInfo.f203800d;
        i8Var.setMsgId(bizMsgInfo.F);
        i8Var.v1(bizMsgInfo.f203803g);
        int i16 = bizMsgInfo.G;
        if (i16 > 0) {
            i8Var.setType(i16 != 1 ? -1879048173 : 318767153);
        } else {
            i8Var.setType(bizMsgInfo.f203814u == 2 ? -1879048173 : 318767153);
            m2.j("MicroMsg.BrandEcsNoticeMsgRepository", "convertNoticeBizMsgInfoToMsgInfo compatible logic", null);
        }
        i8Var.C1((bizMsgInfo.f203805i & 1) == 1 ? 4 : 3);
        i8Var.p1(0);
        i8Var.h1(bizMsgInfo.f203804h);
        i8Var.G1(bizMsgInfo.f203802f);
        i8Var.g1(bizMsgInfo.f203813t);
        return i8Var;
    }
}
