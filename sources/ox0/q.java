package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import wq4.eo4;
import wq4.p60;
import wq4.q60;

/* loaded from: classes4.dex */
public class q extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, ls4.a {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322946d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322947e;

    public q(LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new p60();
        lVar.f66575b = new q60();
        lVar.f66576c = "/cgi-bin/micromsg-bin/createopenimchatroom";
        lVar.f66577d = 371;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322947e = oVarA;
        ((p60) oVarA.f66620a.f66594a).f407137d = linkedList;
        m2.j("MicroMsg.Openim.NetSceneCreateOpenIMChatRoom", "create size:%d", Integer.valueOf(linkedList.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322946d = u0Var;
        return dispatch(sVar, this.f322947e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 371;
    }

    @Override // ls4.a
    public ns4.b n(ns4.b bVar) {
        q60 q60Var;
        if (bVar == null || !(bVar instanceof ns4.d) || (q60Var = (q60) this.f322947e.f66621b.f66604a) == null) {
            return bVar;
        }
        vx0.e eVar = new vx0.e();
        eVar.a(q60Var.f408053e);
        ns4.d dVar = (ns4.d) bVar;
        dVar.f314064i = q60Var.f408052d;
        List list = eVar.f387062a;
        dVar.f314063h = ((ArrayList) list).size();
        dVar.f314056a = list;
        dVar.f314057b = eVar.f387063b;
        dVar.f314058c = eVar.f387064c;
        dVar.f314059d = eVar.f387065d;
        dVar.f314061f = eVar.f387067f;
        dVar.f314062g = eVar.f387068g;
        dVar.f314060e = eVar.f387066e;
        return dVar;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Openim.NetSceneCreateOpenIMChatRoom", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (v0Var.getRespObj().getRetCode() == 0) {
            q60 q60Var = (q60) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            if (!x8.K0(q60Var.f408052d)) {
                if (q60Var.f408052d.toLowerCase().endsWith("@im.chatroom")) {
                    d3 d3Var = new d3();
                    d3Var.c2(q60Var.f408052d);
                    o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa();
                    if (!o3VarFa.j0(d3Var.h1())) {
                        o3VarFa.h0(d3Var);
                    }
                    if (!x8.K0(d3Var.h1()) && !x8.K0(q60Var.f408055g)) {
                        com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
                        q0Var.f66410a = d3Var.h1();
                        q0Var.f66414e = q60Var.f408054f;
                        q0Var.f66413d = q60Var.f408055g;
                        q0Var.f66411b = 3;
                        q0Var.f66415f = 0;
                        q0Var.f66418i = -1;
                        com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = q60Var.f408053e.iterator();
                    while (it.hasNext()) {
                        eo4 eo4Var = (eo4) it.next();
                        if (eo4Var.f398347e == 0) {
                            d3 d3VarN = o3VarFa.n(eo4Var.f398346d, true);
                            if (((int) d3VarN.f61774x2) != 0) {
                                d3VarN.J2();
                                o3VarFa.o0(d3VarN.h1(), d3VarN);
                            } else {
                                d3VarN.c2(eo4Var.f398346d);
                                d3VarN.U1(eo4Var.f398348f);
                                o3VarFa.h0(d3VarN);
                            }
                            arrayList.add(d3VarN.h1());
                        }
                    }
                    if (!arrayList.contains(nt0.w1.s())) {
                        arrayList.add(nt0.w1.s());
                        arrayList.contains(nt0.w1.s());
                    }
                    ao1.e eVar = (ao1.e) bv4.n0.c(ao1.e.class);
                    String strH1 = d3Var.h1();
                    String strS = nt0.w1.s();
                    ((nt0.t1) eVar).getClass();
                    nt0.s1.t(strH1, arrayList, strS);
                } else {
                    m2.e("MicroMsg.Openim.NetSceneCreateOpenIMChatRoom", "createChatroom: bad room:[" + q60Var.f408052d + "]", null);
                }
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f322946d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
