package ox0;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.GetChatRoomInfoDetailEvent;
import com.tencent.mm.sdk.platformtools.m2;
import r53.i3;
import wq4.ao4;
import wq4.ia3;
import wq4.ja3;

/* loaded from: classes7.dex */
public class u extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322966d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322967e;

    /* renamed from: f, reason: collision with root package name */
    public final String f322968f;

    public u(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ia3();
        lVar.f66575b = new ja3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenimchatroomcontact";
        lVar.f66577d = 407;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322967e = oVarA;
        this.f322968f = str;
        ((ia3) oVarA.f66620a.f66594a).f401424d = str;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatRoomContact", "get roomname:%s", str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322966d = u0Var;
        return dispatch(sVar, this.f322967e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 407;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws Resources.NotFoundException {
        ao4 ao4Var;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatRoomContact", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, roomname:%s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322968f);
        if (i17 == 0 && i18 == 0 && (ao4Var = ((ja3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f402198d) != null) {
            int i19 = ao4Var.f394941e;
            vx0.c.c(ao4Var, i19, i19);
            try {
                boolean z16 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p(ao4Var.f394940d) != null;
                ao1.e eVar = (ao1.e) bv4.n0.c(ao1.e.class);
                String str2 = ao4Var.f394940d;
                ((nt0.t1) eVar).getClass();
                boolean zA = nt0.s1.A(str2);
                m2.j("OpenIMChatRoomContactLogic", "updateChatroomContactByGetRoomContact chatroom:%s isExistConversation:%s isNeedUpdateChatRoomInfo:%s", ao4Var.f394940d, Boolean.valueOf(z16), Boolean.valueOf(zA));
                if (z16 && zA) {
                    GetChatRoomInfoDetailEvent getChatRoomInfoDetailEvent = new GetChatRoomInfoDetailEvent();
                    getChatRoomInfoDetailEvent.f51728g.f213277a = ao4Var.f394940d;
                    getChatRoomInfoDetailEvent.e();
                }
            } catch (Exception e16) {
                m2.e("OpenIMChatRoomContactLogic", "updateChatroomContactByGetRoomContact chatroom:%s, exception:%s %s", ao4Var.f394940d, e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f322966d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
