package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.eo4;
import wq4.x80;
import wq4.y80;

/* loaded from: classes4.dex */
public class r extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322950d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322951e;

    /* renamed from: f, reason: collision with root package name */
    public final String f322952f;

    public r(String str, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x80();
        lVar.f66575b = new y80();
        lVar.f66576c = "/cgi-bin/micromsg-bin/delopenimchatroommember";
        lVar.f66577d = 943;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322951e = oVarA;
        this.f322952f = str;
        x80 x80Var = (x80) oVarA.f66620a.f66594a;
        x80Var.f414090d = str;
        x80Var.f414091e = linkedList;
        m2.j("MicroMsg.Openim.NetSceneDelOpenIMChatRoomMember", "roomname: %s, size:%d", str, Integer.valueOf(linkedList.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322950d = u0Var;
        return dispatch(sVar, this.f322951e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 943;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        String str2 = this.f322952f;
        m2.j("MicroMsg.Openim.NetSceneDelOpenIMChatRoomMember", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, roomname: %s", numValueOf, numValueOf2, str, str2);
        if (v0Var.getRespObj().getRetCode() == 0) {
            y80 y80Var = (y80) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            if (!str2.toLowerCase().endsWith("@im.chatroom") || y80Var.f414989d.isEmpty()) {
                m2.e("MicroMsg.Openim.NetSceneDelOpenIMChatRoomMember", "DelChatroomMember: room:[" + str2 + "] listCnt:" + y80Var.f414989d.size(), null);
            } else {
                com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
                com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str2);
                List listF1 = com.tencent.mm.storage.e2.f1(e2VarG0.field_memberlist);
                LinkedList linkedList = (LinkedList) listF1;
                linkedList.size();
                Iterator it = y80Var.f414989d.iterator();
                while (it.hasNext()) {
                    linkedList.remove(((eo4) it.next()).f398346d);
                }
                linkedList.size();
                ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).getClass();
                String strI = nt0.s1.i(listF1, -1, str2);
                e2VarG0.Z0(listF1);
                e2VarG0.field_displayname = strI;
                f2VarA.replace(e2VarG0);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f322950d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
