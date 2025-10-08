package km;

import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import r53.i3;
import wq4.an3;
import wq4.oh5;
import wq4.r3;
import wq4.r94;
import wq4.s3;
import wq4.s94;
import yy0.j1;

/* loaded from: classes4.dex */
public class m extends n1 implements com.tencent.mm.network.l0, ls4.a {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291392d;

    /* renamed from: f, reason: collision with root package name */
    public final List f291394f;

    /* renamed from: g, reason: collision with root package name */
    public final List f291395g;

    /* renamed from: h, reason: collision with root package name */
    public final List f291396h;

    /* renamed from: i, reason: collision with root package name */
    public final List f291397i;

    /* renamed from: m, reason: collision with root package name */
    public final List f291398m;

    /* renamed from: n, reason: collision with root package name */
    public final List f291399n;

    /* renamed from: o, reason: collision with root package name */
    public final List f291400o;

    /* renamed from: q, reason: collision with root package name */
    public final String f291402q;

    /* renamed from: e, reason: collision with root package name */
    public u0 f291393e = null;

    /* renamed from: p, reason: collision with root package name */
    public int f291401p = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f291403r = "";

    public m(String str, List list, String str2, Object obj) {
        this.f291402q = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new r3();
        lVar.f66575b = new s3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addchatroommember";
        lVar.f66577d = 120;
        lVar.f66578e = 36;
        lVar.f66579f = 1000000036;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291392d = oVarA;
        r3 r3Var = (r3) oVarA.f66620a.f66594a;
        r3Var.f408680f = j1.i(str);
        this.f291402q = str;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            r94 r94Var = new r94();
            r94Var.f408894d = j1.i(str3);
            linkedList.add(r94Var);
        }
        r3Var.f408679e = linkedList;
        r3Var.f408678d = linkedList.size();
        this.f291394f = new ArrayList();
        this.f291395g = new LinkedList();
        this.f291396h = new LinkedList();
        this.f291397i = new LinkedList();
        this.f291398m = new LinkedList();
        this.f291399n = new ArrayList();
        this.f291400o = new ArrayList();
        r3Var.f408682h = str2;
        if (obj instanceof ChatroomInfoUI.LocalHistoryInfo) {
            m2.j("MicroMsg.NetSceneAddChatRoomMember", "localHistoryInfo:%s", obj.toString());
            an3 an3Var = new an3();
            r3Var.f408683i = an3Var;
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
        this.f291393e = u0Var;
        return dispatch(sVar, this.f291392d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 120;
    }

    @Override // ls4.a
    public ns4.b n(ns4.b bVar) {
        if (!(bVar instanceof ns4.d)) {
            return bVar;
        }
        ns4.d dVar = (ns4.d) bVar;
        dVar.f314064i = this.f291402q;
        dVar.f314057b = this.f291395g;
        dVar.f314063h = this.f291401p;
        dVar.f314058c = this.f291396h;
        dVar.f314056a = this.f291394f;
        dVar.f314059d = this.f291397i;
        dVar.f314061f = this.f291399n;
        dVar.f314060e = this.f291398m;
        dVar.f314062g = this.f291400o;
        dVar.f314066k = this.f291403r;
        return dVar;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        com.tencent.mm.modelbase.o oVar = this.f291392d;
        r3 r3Var = (r3) oVar.f66620a.f66594a;
        s3 s3Var = (s3) oVar.f66621b.f66604a;
        this.f291401p = s3Var.f409553d;
        this.f291403r = s3Var.f409555f;
        LinkedList linkedList = s3Var.f409554e;
        for (int i19 = 0; i19 < linkedList.size(); i19++) {
            int i26 = ((s94) linkedList.get(i19)).f409717e;
            if (i26 == 0) {
                ((ArrayList) this.f291394f).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 3) {
                oh5 oh5Var = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291396h).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 1) {
                oh5 oh5Var2 = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291397i).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 2) {
                oh5 oh5Var3 = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291395g).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 4) {
                oh5 oh5Var4 = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291398m).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 != 5) {
                if (i26 == 6) {
                    ((ArrayList) this.f291399n).add(j1.g(((s94) linkedList.get(i19)).f409716d));
                } else if (i26 == 10) {
                    oh5 oh5Var5 = ((s94) linkedList.get(i19)).f409716d;
                    ((ArrayList) this.f291400o).add(j1.g(((s94) linkedList.get(i19)).f409716d));
                } else {
                    m2.s("MicroMsg.NetSceneAddChatRoomMember", "unknown member status : status = " + i26, null);
                }
            }
        }
        m2.j("MicroMsg.NetSceneAddChatRoomMember", "onSceneEnd: errType = " + i17 + " errCode = " + i18 + " errMsg = " + str + " memberCount = " + this.f291401p + " tips = " + this.f291403r, null);
        this.f291393e.onSceneEnd(i17, i18, str, this);
        if (i17 == 0 && i18 == 0) {
            String strG = j1.g(r3Var.f408680f);
            if (!s1.B(strG) || s3Var.f409553d == 0) {
                m2.e("MicroMsg.ChatroomMembersLogic", "AddChatroomMember: room:[" + strG + "] listCnt:" + s3Var.f409553d, null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            o3 o3VarFa = ((u1) ((i3) rg0.j1.s(i3.class))).fa();
            for (int i27 = 0; i27 < s3Var.f409553d; i27++) {
                String strG2 = j1.g(((s94) linkedList.get(i27)).f409716d);
                if (((s94) linkedList.get(i27)).f409717e == 0) {
                    if (x8.K0(strG2)) {
                        m2.e("MicroMsg.ChatroomMembersLogic", "this member name is null! chatRoomName : %s", strG);
                    } else {
                        d3 d3VarN = o3VarFa.n(strG2, true);
                        if (((int) d3VarN.f61774x2) != 0) {
                            d3VarN.J2();
                            o3VarFa.o0(d3VarN.h1(), d3VarN);
                        } else {
                            s1.G(d3VarN, (s94) linkedList.get(i27));
                            o3VarFa.h0(d3VarN);
                        }
                        arrayList.add(d3VarN.h1());
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            s1.t(strG, arrayList, null);
        }
    }
}
