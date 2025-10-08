package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import wq4.eo4;
import wq4.g4;
import wq4.h4;

/* loaded from: classes4.dex */
public class n extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, ls4.a {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322925d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322926e;

    /* renamed from: f, reason: collision with root package name */
    public final String f322927f;

    public n(String str, LinkedList linkedList, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new g4();
        lVar.f66575b = new h4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addopenimchatroommember";
        lVar.f66577d = c61.u.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322926e = oVarA;
        this.f322927f = str;
        g4 g4Var = (g4) oVarA.f66620a.f66594a;
        g4Var.f399604d = str;
        g4Var.f399605e = linkedList;
        g4Var.f399606f = str2;
        m2.j("MicroMsg.Openim.NetSceneAddOpenIMChatRoomMember", "roomname: %s, size:%s, desc:%s", str, Integer.valueOf(linkedList.size()), str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322925d = u0Var;
        return dispatch(sVar, this.f322926e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return c61.u.CTRL_INDEX;
    }

    @Override // ls4.a
    public ns4.b n(ns4.b bVar) {
        h4 h4Var;
        if (bVar == null || !(bVar instanceof ns4.d) || (h4Var = (h4) this.f322926e.f66621b.f66604a) == null) {
            return bVar;
        }
        vx0.e eVar = new vx0.e();
        eVar.a(h4Var.f400508d);
        ns4.d dVar = (ns4.d) bVar;
        dVar.f314064i = this.f322927f;
        List list = eVar.f387062a;
        dVar.f314063h = ((ArrayList) list).size();
        dVar.f314056a = list;
        dVar.f314057b = eVar.f387063b;
        dVar.f314058c = eVar.f387064c;
        dVar.f314059d = eVar.f387065d;
        dVar.f314061f = eVar.f387067f;
        dVar.f314060e = eVar.f387066e;
        dVar.f314062g = eVar.f387068g;
        dVar.f314065j = h4Var.f400509e;
        return dVar;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        String str2 = this.f322927f;
        m2.j("MicroMsg.Openim.NetSceneAddOpenIMChatRoomMember", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, roomname = %s", numValueOf, numValueOf2, str, str2);
        if (v0Var.getRespObj().getRetCode() == 0) {
            h4 h4Var = (h4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            if (!str2.toLowerCase().endsWith("@im.chatroom") || h4Var.f400508d.isEmpty()) {
                m2.e("MicroMsg.Openim.NetSceneAddOpenIMChatRoomMember", "AddChatroomMember: bad room:[" + str2 + "] listCnt:" + h4Var.f400508d.size(), null);
            } else {
                ArrayList arrayList = new ArrayList();
                o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa();
                Iterator it = h4Var.f400508d.iterator();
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
                if (!arrayList.isEmpty()) {
                    ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).getClass();
                    nt0.s1.t(str2, arrayList, null);
                }
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f322925d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
