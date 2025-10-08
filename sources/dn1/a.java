package dn1;

import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import l00.e;
import wq4.xk1;
import wq4.yk1;
import wq4.z02;

/* loaded from: classes.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f215081d;

    /* renamed from: e */
    public yk1 f215082e;

    /* renamed from: f */
    public u0 f215083f;

    public a(String ticket) {
        kotlin.jvm.internal.o.g(ticket, "ticket");
        l lVar = new l();
        lVar.f66574a = new xk1();
        lVar.f66575b = new yk1();
        lVar.f66577d = 4261;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetauthorization";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f215081d = oVarA;
        f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveGetAuthorizationRequest");
        xk1 xk1Var = (xk1) fVar;
        xk1Var.set(6, 3);
        xk1Var.set(2, ((k00.f) ((e) n0.c(e.class))).sa(a3.f181960a));
        xk1Var.set(4, ticket);
        setHasCallbackToQueue(true);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.NetSceneGetScreenCastAuthorization", "doScene", null);
        this.f215083f = u0Var;
        return dispatch(sVar, this.f215081d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4261;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        z02 z02Var;
        m2.j("MicroMsg.NetSceneGetScreenCastAuthorization", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
        f fVar = ((o) v0Var).f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveGetAuthorizationResponse");
        this.f215082e = (yk1) fVar;
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetScreenCastAuthorization", "onGYNetEnd error", null);
            m2.j("MicroMsg.CastReportHelper", "markScreenCastFailedNetSceneCallbackFailedReport", null);
            g0.INSTANCE.B(1634L, 2L, 1L);
        }
        yk1 yk1Var = this.f215082e;
        if (yk1Var == null || (z02Var = (z02) yk1Var.getCustom(2)) == null) {
            return;
        }
        u0 u0Var = this.f215083f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        m2.j("MicroMsg.NetSceneGetScreenCastAuthorization", "response is " + z02Var.getString(0) + " and " + z02Var.getString(1) + " and " + z02Var.getString(2), null);
        m2.j("MicroMsg.CastReportHelper", "markScreenCastNetSceneCallbackSuccReport", null);
        g0.INSTANCE.B(1634L, 3L, 1L);
    }
}
