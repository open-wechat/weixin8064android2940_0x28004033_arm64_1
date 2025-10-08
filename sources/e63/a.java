package e63;

import bv4.n0;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import gf5.m6;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ox.x1;
import rg0.j1;
import ux.d1;
import wq4.h44;
import wq4.i44;
import wq4.j44;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes4.dex */
public final class a extends i {
    public a(List reqTypes) {
        o.g(reqTypes, "reqTypes");
        i44 i44Var = new i44();
        i44Var.f401324d.addAll(reqTypes);
        l lVar = new l();
        lVar.f66574a = i44Var;
        j44 j44Var = new j44();
        j44Var.setBaseResponse(new kd());
        j44Var.getBaseResponse().f403045e = new oh5();
        lVar.f66575b = j44Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmecinit";
        lVar.f66577d = 24760;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, f fVar, n1 n1Var) {
        j44 resp = (j44) fVar;
        o.g(resp, "resp");
        m2.j("CgiMMEcInit", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        if (i16 == 0 && i17 == 0) {
            LinkedList<h44> item_list = resp.f402074d;
            o.f(item_list, "item_list");
            for (h44 h44Var : item_list) {
                int i18 = h44Var.f400513d;
                if (i18 == 1) {
                    if (h44Var.f400515f == 0 && h44Var.f400514e != null) {
                        r2 r2VarD = j1.u().d();
                        y2 y2Var = y2.USERINFO_MMEC_NEW_CARD_ENTRANCE_STRING;
                        g gVar = h44Var.f400514e;
                        o.d(gVar);
                        r2VarD.x(y2Var, x8.l(gVar.g()));
                    }
                } else if (i18 == 3) {
                    StringBuilder sb6 = new StringBuilder("hy: got MMECINIT_REQ_TYPE_GET_PRESENT_ENTRANCE_INFO errcode is ");
                    sb6.append(h44Var.f400515f);
                    sb6.append(" and respBuffer is null?? ");
                    sb6.append(h44Var.f400514e == null);
                    m2.j("CgiMMEcInit", sb6.toString(), null);
                    if (h44Var.f400515f == 0 && h44Var.f400514e != null) {
                        x1 x1Var = (x1) n0.c(x1.class);
                        m6 m6Var = new m6();
                        g gVar2 = h44Var.f400514e;
                        o.d(gVar2);
                        m6 from = m6Var.parseFrom(gVar2.g());
                        o.e(from, "null cannot be cast to non-null type com.tencent.wechat.aff.proto.EcsPresentEntrance");
                        ((d1) x1Var).getClass();
                        wx.g gVar3 = wx.g.f417809a;
                        gVar3.getClass();
                        wx.g.f417811c.c(gVar3, wx.g.f417810b[0], from);
                    }
                }
            }
        }
    }
}
