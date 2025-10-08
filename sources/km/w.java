package km;

import android.util.Pair;
import bv4.n0;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelavatar.r0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.o3;
import io.flutter.embedding.android.KeyboardMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import nt0.w1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import wq4.b43;
import wq4.c43;
import wq4.ew;
import wq4.f04;
import wq4.fw;
import wq4.oh5;

/* loaded from: classes7.dex */
public class w extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291452d;

    /* renamed from: f, reason: collision with root package name */
    public final String f291454f;

    /* renamed from: g, reason: collision with root package name */
    public final int f291455g;

    /* renamed from: i, reason: collision with root package name */
    public int f291457i;

    /* renamed from: e, reason: collision with root package name */
    public u0 f291453e = null;

    /* renamed from: h, reason: collision with root package name */
    public int f291456h = 0;

    public w(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new b43();
        lVar.f66575b = new c43();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getchatroommemberdetail";
        lVar.f66577d = 551;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291452d = oVarA;
        this.f291454f = str;
        this.f291455g = i16;
        int iK0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().g1(str).K0();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        ((b43) fVar).f395300d = str;
        ((b43) fVar).f395301e = iK0 < i16 ? i16 : iK0;
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom chatroomName:%s, oldVer:%d, localVer:%d, stack[%s]", str, Integer.valueOf(i16), Integer.valueOf(iK0), new c4());
    }

    public static void K(w wVar, e2 e2Var, int i16, String str, int i17, List list, f04 f04Var, List list2, List list3) {
        int i18 = (~i16) & wVar.f291456h;
        wVar.f291456h = i18;
        if (i18 == 0) {
            if (f04Var == null) {
                e2Var.getClass();
                e2Var.field_localChatRoomWatchMembers = new f04();
            } else {
                e2Var.field_localChatRoomWatchMembers = f04Var;
            }
            e2Var.c1(i17);
            e2Var.W0(w1.s(), list, list2, list3);
            s1.L(e2Var);
            s1.r(str, e2Var.field_roomowner, e2Var.field_memberCount, e2Var.field_chatroomStatus);
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcUpdateChatroomEnable(), wVar.f291457i);
            wVar.f291457i = 0;
            m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "updateDone(%s)", str);
        }
    }

    public final List L(LinkedList linkedList) {
        if (linkedList == null) {
            return null;
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(((oh5) it.next()).f406577d);
        }
        return linkedList2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291453e = u0Var;
        return dispatch(sVar, this.f291452d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 551;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        int iStartPerformance;
        long j16;
        o3 o3Var;
        LinkedList linkedList;
        Class cls;
        f04 f04Var;
        String str2;
        LinkedList linkedList2;
        r0 r0Var;
        Iterator it;
        boolean z16;
        q0 q0Var;
        String str3 = this.f291454f;
        int i19 = this.f291455g;
        HashMap map = (HashMap) s1.f314448a;
        if (x8.N(map.get(str3), -1) == i19) {
            map.remove(str3);
            m2.j("MicroMsg.ChatroomMembersLogic", "clearRunningGetChatroomDetailReqItem:(%s, %d)", str3, Integer.valueOf(i19));
        }
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetChatroomMemberDetail", "onGYNetEnd errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
            this.f291453e.onSceneEnd(i17, i18, str, this);
            return;
        }
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "onGYNetEnd errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        c43 c43Var = (c43) this.f291452d.f66621b.f66604a;
        e2 e2VarG1 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().g1(this.f291454f);
        if (!x8.K0(c43Var.f396145g)) {
            e2VarG1.field_roomowner = c43Var.f396145g;
        }
        LinkedList linkedList3 = c43Var.f396147i;
        String str4 = "";
        if (linkedList3 != null && linkedList3.size() > 0) {
            List listL = L(c43Var.f396147i);
            e2VarG1.Z0(listL);
            LinkedList linkedList4 = (LinkedList) listL;
            e2VarG1.field_memberCount = linkedList4.size();
            if ((e2VarG1.field_chatroomStatus & 2) != 2) {
                e2VarG1.field_displayname = s1.i(linkedList4, -1, "");
            } else if (x8.K0(e2VarG1.I0(e2VarG1.field_chatroomname))) {
                e2VarG1.field_selfDisplayName = s1.k();
            }
        }
        long jK0 = e2VarG1.K0();
        int i26 = c43Var.f396143e;
        long j17 = i26 & KeyboardMap.kValueMask;
        Object[] objArr = new Object[4];
        objArr[0] = this.f291454f;
        objArr[1] = Integer.valueOf(i26);
        ew ewVar = c43Var.f396144f;
        objArr[2] = Integer.valueOf(ewVar == null ? 0 : ewVar.f398549d);
        objArr[3] = Long.valueOf(jK0);
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom chatroomName:%s svrVer:%d, modCnt:%d\uff0c localVer:%d", objArr);
        if (jK0 >= j17) {
            m2.e("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom localVer[%d] serverVer[%d] is new and return", Long.valueOf(jK0), Long.valueOf(j17));
            this.f291453e.onSceneEnd(i17, i18, str, this);
            return;
        }
        ew ewVar2 = c43Var.f396144f;
        List list = ewVar2 == null ? null : ewVar2.f398550e;
        int size = list == null ? -1 : list.size();
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom memInfoList size[%d]", Integer.valueOf(size));
        f04 f04Var2 = new f04();
        ew ewVar3 = c43Var.f396144f;
        if (ewVar3 != null) {
            f04Var2.f398685d = ewVar3.f398553h;
            f04Var2.f398686e = ewVar3.f398554i;
        }
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        r0 r0VarMa = b1.ma();
        LinkedList linkedList5 = new LinkedList();
        LinkedList linkedList6 = new LinkedList();
        if (size > WXHardCoderJNI.getInstance().getHcUpdateChatroomMemberCount()) {
            iStartPerformance = 0;
        } else {
            iStartPerformance = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcUpdateChatroomEnable(), WXHardCoderJNI.getInstance().getHcUpdateChatroomDelay(), WXHardCoderJNI.getInstance().getHcUpdateChatroomCPU(), WXHardCoderJNI.getInstance().getHcUpdateChatroomIO(), WXHardCoderJNI.getInstance().getHcUpdateChatroomThr() ? j1.e().c() : 0, WXHardCoderJNI.getInstance().getHcUpdateChatroomTimeout(), 401, WXHardCoderJNI.getInstance().getHcUpdateChatroomAction(), "MicroMsg.NetSceneGetChatroomMemberDetail");
        }
        this.f291457i = iStartPerformance;
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            fw fwVar = (fw) it5.next();
            String str5 = str4;
            if (x8.K0(fwVar.f399438h) || x8.K0(fwVar.f399434d)) {
                r0Var = r0VarMa;
                it = it5;
                z16 = true;
            } else {
                q0 q0VarQ0 = r0VarMa.q0(fwVar.f399434d);
                if (q0VarQ0 == null) {
                    q0Var = new q0();
                    r0Var = r0VarMa;
                    q0Var.f66410a = fwVar.f399434d;
                } else {
                    r0Var = r0VarMa;
                    q0VarQ0.d().equals(fwVar.f399438h);
                    q0Var = q0VarQ0;
                }
                String str6 = fwVar.f399437g;
                q0Var.f66414e = str6;
                it = it5;
                q0Var.f66413d = fwVar.f399438h;
                q0Var.f66411b = 3;
                z16 = true;
                q0Var.f66415f = !x8.K0(str6) ? 1 : 0;
                linkedList6.add(q0Var);
            }
            d3 d3VarN = o3VarFa.n(fwVar.f399434d, z16);
            o3 o3Var2 = o3VarFa;
            if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                m2.e("MicroMsg.NetSceneGetChatroomMemberDetail", "NetSceneGetChatroomMemberDetail memberlist username is null", null);
                d3 d3Var = new d3();
                d3Var.c2(fwVar.f399434d);
                String str7 = fwVar.f399435e;
                if (str7 != null) {
                    d3Var.U1(str7);
                }
                d3Var.V1(fwVar.f399443p);
                d3Var.L1(fwVar.f399444q);
                d3Var.J2();
                linkedList5.add(new Pair(fwVar.f399434d, d3Var));
            } else if (d3VarN.t2()) {
                d3VarN.U1(fwVar.f399435e);
                linkedList5.add(new Pair(fwVar.f399434d, d3VarN));
                Object[] objArr2 = new Object[3];
                String str8 = fwVar.f399434d;
                if (str8 == null) {
                    str8 = str5;
                }
                objArr2[0] = str8;
                objArr2[1] = x8.G1(fwVar.f399435e);
                objArr2[2] = Integer.valueOf(d3VarN.getType());
                m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "NetSceneGetChatroomMemberDetail username:%s nickname:%s type:%s", objArr2);
            } else {
                Object[] objArr3 = new Object[3];
                String str9 = fwVar.f399434d;
                if (str9 == null) {
                    str9 = str5;
                }
                objArr3[0] = str9;
                String str10 = fwVar.f399435e;
                if (str10 == null) {
                    str10 = str5;
                }
                objArr3[1] = str10;
                objArr3[2] = Integer.valueOf(d3VarN.getType());
                m2.s("MicroMsg.NetSceneGetChatroomMemberDetail", "NetSceneGetChatroomMemberDetail isChatRoomContact == false, username %s nickname %s type:%s", objArr3);
            }
            o3VarFa = o3Var2;
            str4 = str5;
            r0VarMa = r0Var;
            it5 = it;
        }
        r0 r0Var2 = r0VarMa;
        o3 o3Var3 = o3VarFa;
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom update newImgFlagList size:%d, updateList size:%d", Integer.valueOf(linkedList6.size()), Integer.valueOf(linkedList5.size()));
        if (linkedList6.isEmpty()) {
            j16 = 100;
            o3Var = o3Var3;
            linkedList = linkedList5;
            cls = ao1.f.class;
            f04Var = f04Var2;
            str2 = "chatroom_member_detail";
            linkedList2 = linkedList6;
        } else {
            this.f291456h |= 1;
            j16 = 100;
            o3Var = o3Var3;
            cls = ao1.f.class;
            f04Var = f04Var2;
            str2 = "chatroom_member_detail";
            linkedList = linkedList5;
            linkedList2 = linkedList6;
            ((t0) t0.f344539d).k(new u(this, linkedList6, r0Var2, e2VarG1, c43Var, list, f04Var), 100L, str2);
        }
        if (!linkedList.isEmpty()) {
            this.f291456h |= 2;
            ((t0) t0.f344539d).k(new v(this, linkedList, o3Var, e2VarG1, c43Var, list, f04Var), j16, str2);
        }
        if (linkedList2.isEmpty() && linkedList.isEmpty()) {
            int i27 = c43Var.f396143e;
            List listL2 = L(c43Var.f396147i);
            List listL3 = L(c43Var.f396149n);
            e2VarG1.field_localChatRoomWatchMembers = f04Var;
            e2VarG1.c1(i27);
            e2VarG1.W0(w1.s(), list, listL2, listL3);
            ((zn1.a) ((ao1.f) j1.s(cls))).a().replace(e2VarG1);
        }
        this.f291453e.onSceneEnd(i17, i18, str, this);
    }
}
