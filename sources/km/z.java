package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ah5;
import wq4.bh5;
import wq4.gh5;

/* loaded from: classes5.dex */
public class z extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291464d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291465e;

    public z(String str, int i16, gh5 gh5Var) {
        Object[] objArr = new Object[3];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = j0.f(gh5Var);
        m2.j("MicroMsg.roomTodo.NetSceneRoomToolsAlterTodo", "NetSceneRoomToolsAlterTodo chatRoomName:%s op:%s roomToolsTodo%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/roomtoolsaltertodo";
        lVar.f66577d = 3618;
        lVar.f66574a = new ah5();
        lVar.f66575b = new bh5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291465e = oVarA;
        ah5 ah5Var = (ah5) oVarA.f66620a.f66594a;
        ah5Var.f394795d = str == null ? "" : str;
        ah5Var.f394796e = i16;
        ah5Var.f394797f = gh5Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291464d = u0Var;
        return dispatch(sVar, this.f291465e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3618;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f291464d.onSceneEnd(i17, i18, str, this);
    }
}
