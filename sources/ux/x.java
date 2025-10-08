package ux;

import com.tencent.mm.storage.i8;
import gf5.p60;
import gf5.y40;
import r53.i3;

/* loaded from: classes7.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f376671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f376672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y40 f376673f;

    public x(o0 o0Var, i8 i8Var, y40 y40Var) {
        this.f376671d = o0Var;
        this.f376672e = i8Var;
        this.f376673f = y40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0 o0Var = this.f376671d;
        o0Var.getClass();
        qn4.c cVar = new qn4.c();
        i8 i8Var = this.f376672e;
        String strJ = i8Var.j();
        if (strJ == null) {
            strJ = "";
        }
        cVar.fromXml(strJ);
        bn4.b bVarM = cVar.m();
        cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "handleGetPresentOrderResponse, ecsGiftAppMsgInfo is null", null);
            return;
        }
        y40 y40Var = this.f376673f;
        if (!o0Var.Pa(y40Var)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "isPresentOrderRespValid, present order resp invalid", null);
            return;
        }
        p60 p60Var = (p60) y40Var.b().b().c().f243591d.get(0);
        int i16 = p60Var.f243278m;
        int i17 = p60Var.N;
        boolean[] zArr = p60Var.f243277l1;
        String str = zArr[32] ? p60Var.L : "";
        int i18 = p60Var.M;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, cgi return success, gift status:" + i16 + ", version:" + i17 + ", wording:" + str + ", style:" + i18, null);
        if (aVar.u().size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "gift app msg gift list size is empty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, msgContent:" + i8Var.j(), null);
        ((cn4.b) aVar.u().get(0)).z((long) i16);
        ((cn4.b) aVar.u().get(0)).B((long) i17);
        ((cn4.b) aVar.u().get(0)).A(i18);
        cn4.b bVar = (cn4.b) aVar.u().get(0);
        kotlin.jvm.internal.o.d(str);
        bVar.C(str);
        cn4.b bVar2 = (cn4.b) aVar.u().get(0);
        String str2 = zArr[38] ? p60Var.S : "";
        kotlin.jvm.internal.o.f(str2, "getDetailstatuswording(...)");
        bVar2.y(str2);
        String strIa = o0Var.Ia(i8Var, cVar.toXml(false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, giftMsgId:" + aVar.w(), null);
        i8Var.g1(strIa);
        i8 i8VarK = sn0.g0.U0.k(i8Var.V0(), i8Var.getMsgId());
        if (i8VarK == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, oldMsg is null", null);
        }
        kotlin.jvm.internal.o.d(i8VarK);
        if (!o0Var.fa(i8VarK, i8Var)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, update failed", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, update msg by id: " + ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true), null);
    }
}
