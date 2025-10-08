package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import wq4.h80;
import wq4.i80;
import wq4.s80;
import wq4.t80;
import yy0.j1;

/* loaded from: classes4.dex */
public class p extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291417d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291418e;

    public p(String str, List list, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new h80();
        lVar.f66575b = new i80();
        lVar.f66576c = "/cgi-bin/micromsg-bin/delchatroommember";
        lVar.f66577d = 179;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291418e = oVarA;
        h80 h80Var = (h80) oVarA.f66620a.f66594a;
        h80Var.f400605f = str;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            s80 s80Var = new s80();
            s80Var.f409673d = j1.i(str2);
            linkedList.add(s80Var);
        }
        h80Var.f400604e = linkedList;
        h80Var.f400603d = linkedList.size();
        h80Var.f400606g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291417d = u0Var;
        return dispatch(sVar, this.f291418e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 179;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        com.tencent.mm.modelbase.o oVar = this.f291418e;
        h80 h80Var = (h80) oVar.f66620a.f66594a;
        com.tencent.mm.modelbase.n nVar = oVar.f66621b;
        i80 i80Var = (i80) nVar.f66604a;
        if (nVar.getRetCode() != 0) {
            this.f291417d.onSceneEnd(i17, i18, str, this);
            return;
        }
        String str2 = h80Var.f400605f;
        if (!s1.B(str2) || i80Var.f401400d == 0) {
            m2.e("MicroMsg.ChatroomMembersLogic", "DelChatroomMember: room:[" + str2 + "] listCnt:" + i80Var.f401400d, null);
        } else {
            f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
            e2 e2VarG0 = f2VarA.G0(str2);
            List listF1 = e2.f1(e2VarG0.field_memberlist);
            LinkedList linkedList = (LinkedList) listF1;
            linkedList.size();
            Iterator it = i80Var.f401401e.iterator();
            while (it.hasNext()) {
                linkedList.remove(j1.g(((t80) it.next()).f410551d));
            }
            linkedList.size();
            e2VarG0.Z0(listF1);
            e2VarG0.field_displayname = s1.j(listF1, str2);
            e2VarG0.field_memberCount = linkedList.size();
            f2VarA.replace(e2VarG0);
        }
        this.f291417d.onSceneEnd(i17, i18, str, this);
    }
}
