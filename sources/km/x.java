package km;

import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.an3;
import wq4.hq3;
import wq4.iq3;
import wq4.r94;
import yy0.j1;

/* loaded from: classes4.dex */
public class x extends n1 implements com.tencent.mm.network.l0, ls4.a {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291458d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291459e;

    /* renamed from: f, reason: collision with root package name */
    public final i8 f291460f;

    /* renamed from: g, reason: collision with root package name */
    public final int f291461g;

    public x(String str, List list, int i16, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hq3();
        lVar.f66575b = new iq3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/invitechatroommember";
        lVar.f66577d = 610;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291459e = oVarA;
        hq3 hq3Var = (hq3) oVarA.f66620a.f66594a;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            r94 r94Var = new r94();
            r94Var.f408894d = j1.i(str2);
            linkedList.add(r94Var);
        }
        hq3Var.f400966e = linkedList;
        hq3Var.f400965d = linkedList.size();
        hq3Var.f400967f = j1.i(str);
        hq3Var.f400968g = i16;
        if (obj instanceof ChatroomInfoUI.LocalHistoryInfo) {
            m2.j("MicroMsg.NetSceneInviteChatRoomMember", "localHistoryInfo:%s", obj.toString());
            an3 an3Var = new an3();
            hq3Var.f400970i = an3Var;
            ChatroomInfoUI.LocalHistoryInfo localHistoryInfo = (ChatroomInfoUI.LocalHistoryInfo) obj;
            an3Var.f394912d = localHistoryInfo.f60790d;
            an3Var.f394913e = localHistoryInfo.f60791e;
            an3Var.f394914f = localHistoryInfo.f60792f;
            an3Var.f394915g = localHistoryInfo.f60793g;
            an3Var.f394916h = localHistoryInfo.f60794h;
            an3Var.f394917i = localHistoryInfo.f60795i;
            an3Var.f394918m = localHistoryInfo.f60796m;
            an3Var.f394919n = localHistoryInfo.f60797n;
            an3Var.f394920o = localHistoryInfo.f60798o;
            an3Var.f394921p = localHistoryInfo.f60799p;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291458d = u0Var;
        return dispatch(sVar, this.f291459e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 610;
    }

    @Override // ls4.a
    public ns4.b n(ns4.b bVar) {
        if (bVar instanceof ns4.a) {
            ns4.a aVar = (ns4.a) bVar;
            ((ns4.e) aVar).f314068b = this.f291461g;
            ((ns4.e) aVar).f314067a = this.f291460f;
        }
        return bVar;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f291458d.onSceneEnd(i17, i18, str, this);
    }

    public x(String str, List list, int i16, String str2, i8 i8Var) {
        this.f291460f = i8Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hq3();
        lVar.f66575b = new iq3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/invitechatroommember";
        lVar.f66577d = 610;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291459e = oVarA;
        hq3 hq3Var = (hq3) oVarA.f66620a.f66594a;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            r94 r94Var = new r94();
            r94Var.f408894d = j1.i(str3);
            linkedList.add(r94Var);
        }
        this.f291461g = linkedList.size();
        hq3Var.f400966e = linkedList;
        hq3Var.f400965d = linkedList.size();
        hq3Var.f400967f = j1.i(str);
        hq3Var.f400968g = i16;
        hq3Var.f400969h = str2;
    }
}
