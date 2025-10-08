package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.ch5;
import wq4.dh5;
import wq4.zg5;

/* loaded from: classes5.dex */
public class a0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291349d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291350e;

    public a0(String str, LinkedList linkedList) {
        Object[] objArr = new Object[2];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        objArr[1] = linkedList != null ? Integer.valueOf(linkedList.size()) : "null";
        m2.j("MicroMsg.roomtools.NetSceneRoomToolsAlterWxApp", "NetSceneRoomToolsAlterWxApp chatRoomName:%s roomToolsWxApps%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/roomtoolsalterwxapp";
        lVar.f66577d = 3546;
        lVar.f66574a = new ch5();
        lVar.f66575b = new dh5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291350e = oVarA;
        ch5 ch5Var = (ch5) oVarA.f66620a.f66594a;
        ch5Var.f396416d = str == null ? "" : str;
        zg5 zg5Var = new zg5();
        ch5Var.f396417e = zg5Var;
        zg5Var.f416012d = linkedList.size();
        ch5Var.f396417e.f416013e = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291349d = u0Var;
        return dispatch(sVar, this.f291350e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3546;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f291349d.onSceneEnd(i17, i18, str, this);
    }
}
