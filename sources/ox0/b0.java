package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.qq3;
import wq4.rq3;

/* loaded from: classes2.dex */
public class b0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322826d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322827e;

    /* renamed from: f, reason: collision with root package name */
    public final String f322828f;

    public b0(String str, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qq3();
        lVar.f66575b = new rq3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/inviteopenimchatroommember";
        lVar.f66577d = 887;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322827e = oVarA;
        this.f322828f = str;
        qq3 qq3Var = (qq3) oVarA.f66620a.f66594a;
        qq3Var.f408438d = str;
        qq3Var.f408439e = linkedList;
        m2.j("MicroMsg.Openim.NetSceneInviteOpenIMChatRoomMember", "roomname: %s, size:%d", str, Integer.valueOf(linkedList.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322826d = u0Var;
        return dispatch(sVar, this.f322827e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 887;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Openim.NetSceneInviteOpenIMChatRoomMember", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, roomname = %s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322828f);
        com.tencent.mm.modelbase.u0 u0Var = this.f322826d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
