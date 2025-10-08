package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.eh5;
import wq4.fh5;
import wq4.gh5;

/* loaded from: classes5.dex */
public class b0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291351d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291352e;

    public b0(String str, String str2, String str3, gh5 gh5Var) {
        Object[] objArr = new Object[4];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        objArr[1] = str2 == null ? "" : str2;
        objArr[2] = str3 == null ? "" : str3;
        objArr[3] = j0.f(gh5Var);
        m2.j("MicroMsg.roomTodo.NetSceneRoomToolsReplyTodo", "NetSceneRoomToolsReplyTodo chatRoomName:%s creator:%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/roomtoolsreplytodo";
        lVar.f66577d = 3854;
        lVar.f66574a = new eh5();
        lVar.f66575b = new fh5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291352e = oVarA;
        eh5 eh5Var = (eh5) oVarA.f66620a.f66594a;
        eh5Var.f398206d = str == null ? "" : str;
        eh5Var.f398207e = str2;
        eh5Var.f398208f = str3;
        eh5Var.f398209g = gh5Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291351d = u0Var;
        return dispatch(sVar, this.f291352e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3854;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f291351d.onSceneEnd(i17, i18, str, this);
    }
}
