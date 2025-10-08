package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.o3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import nt0.s1;
import r53.i3;
import rg0.j1;
import wq4.gk3;
import wq4.n20;
import wq4.o20;

/* loaded from: classes4.dex */
public class n extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291404d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291405e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f291406f;

    public n(LinkedList linkedList) {
        this.f291406f = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n20();
        lVar.f66575b = new o20();
        lVar.f66576c = "/cgi-bin/micromsg-bin/collectchatroom";
        lVar.f66577d = 181;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291405e = oVarA;
        n20 n20Var = (n20) oVarA.f66620a.f66594a;
        n20Var.f405324e = linkedList;
        n20Var.f405323d = linkedList.size();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291404d = u0Var;
        return dispatch(sVar, this.f291405e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 181;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        if (v0Var.getRespObj().getRetCode() != 0) {
            this.f291404d.onSceneEnd(i17, i18, str, this);
            return;
        }
        LinkedList linkedList = this.f291406f;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str2 = ((gk3) it.next()).f400000d;
                Map map = s1.f314448a;
                if (str2.toLowerCase().endsWith("@groupcard")) {
                    o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
                    if (o3VarFa.j0(str2)) {
                        o3VarFa.k(str2);
                    } else {
                        m2.e("MicroMsg.ChatroomMembersLogic", "deleteWholeGroupcard RoomName not exist:[" + str2 + "]", null);
                    }
                    ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().x0(str2);
                } else {
                    m2.e("MicroMsg.ChatroomMembersLogic", "deleteWholeGroupcard: room:[" + str2 + "]", null);
                }
            }
        }
        this.f291404d.onSceneEnd(i17, i18, str, this);
    }
}
