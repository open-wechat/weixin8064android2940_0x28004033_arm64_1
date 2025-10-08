package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.b13;
import wq4.c13;

/* loaded from: classes4.dex */
public class r extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f291421d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f291422e;

    /* renamed from: f */
    public c13 f291423f;

    public r(String str) {
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        m2.j("MicroMsg.NetSceneGetAssociateChatRoomManageInfo", "NetSceneGetAssociateChatRoomManageInfo roomname:%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getassociatechatroommanageinfo";
        lVar.f66577d = 3553;
        lVar.f66574a = new b13();
        lVar.f66575b = new c13();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291422e = oVarA;
        b13 b13Var = (b13) oVarA.f66620a.f66594a;
        b13Var.f395244d = str == null ? "" : str;
        b13Var.f395246f = 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291421d = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f291422e;
        this.f291423f = (c13) oVar.f66621b.f66604a;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3553;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f291421d.onSceneEnd(i17, i18, str, this);
    }

    public r(String str, boolean z16) {
        Object[] objArr = new Object[1];
        boolean z17 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        m2.j("MicroMsg.NetSceneGetAssociateChatRoomManageInfo", "NetSceneGetAssociateChatRoomManageInfo ticket:%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getassociatechatroommanageinfo";
        lVar.f66577d = 3553;
        lVar.f66574a = new b13();
        lVar.f66575b = new c13();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291422e = oVarA;
        b13 b13Var = (b13) oVarA.f66620a.f66594a;
        b13Var.f395245e = str == null ? "" : str;
        b13Var.f395246f = 1;
    }
}
