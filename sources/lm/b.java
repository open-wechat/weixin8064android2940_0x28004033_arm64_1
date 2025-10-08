package lm;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import gl.o9;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import lt4.d0;
import lt4.i0;
import lt4.u;
import nt0.ac;
import nt0.g9;
import nt0.kc;
import r53.i3;
import rg0.j1;
import wq4.b4;
import xu4.a0;

/* loaded from: classes7.dex */
public class b implements ac {
    public b() {
        o9.createTable(j1.u().f345459f);
    }

    @Override // nt0.ac
    public void D0(p0 p0Var) {
        String str;
        Object objValueOf;
        b4 b4Var = p0Var.f66635a;
        int i16 = b4Var.f395286g;
        if (i16 != 10002) {
            m2.j("MicroMsg.ChatroomAccessVerifySysCmdMsgListener", "not new xml type:%d ", Integer.valueOf(i16));
            return;
        }
        String strG = yy0.j1.g(b4Var.f395287h);
        if (x8.K0(strG)) {
            m2.s("MicroMsg.ChatroomAccessVerifySysCmdMsgListener", "msg content is null", null);
            return;
        }
        String strG2 = yy0.j1.g(b4Var.f395284e);
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null || !(((String) mapC.get(".sysmsg.$type")).equals("NewXmlChatRoomAccessVerifyApplication") || ((String) mapC.get(".sysmsg.$type")).equals("NewXmlOpenIMChatRoomAddChatRoomMemberApplication"))) {
            i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(strG2, b4Var.f395294r);
            boolean z16 = i8VarH2.getMsgId() > 0;
            i8VarH2.v1(b4Var.f395294r);
            i8VarH2.h1(g9.m(strG2, b4Var.f395291o));
            i8VarH2.setType(10002);
            i8VarH2.g1(strG);
            i8VarH2.p1(0);
            i8VarH2.G1(strG2);
            i8VarH2.r3(b4Var.f395292p);
            i8VarH2.t1(i8VarH2.F & (-129));
            g9.n(i8VarH2, p0Var);
            if (z16) {
                ((u1) ((i3) j1.s(i3.class))).Ka().Db(b4Var.f395294r, i8VarH2);
                return;
            } else {
                g9.x(i8VarH2);
                return;
            }
        }
        String str2 = ((String) mapC.get(".sysmsg.$type")).equals("NewXmlChatRoomAccessVerifyApplication") ? ".sysmsg.NewXmlChatRoomAccessVerifyApplication" : ".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication";
        String str3 = (String) mapC.get(str2.concat(".RoomName"));
        String str4 = (String) mapC.get(str2.concat(".link.inviterusername"));
        if (x8.K0(str4)) {
            str4 = (String) mapC.get(str2.concat(".link.inviter.username"));
        }
        String str5 = (String) mapC.get(str2.concat(".link.scene"));
        String str6 = (String) mapC.get(str2.concat(".link.ticket"));
        String str7 = (String) mapC.get(str2.concat(".link.invitationreason"));
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        LinkedList linkedList4 = new LinkedList();
        LinkedList linkedList5 = new LinkedList();
        LinkedList linkedList6 = new LinkedList();
        int iO = x8.O((String) mapC.get(str2.concat(".link.memberlist.memberlistsize")), 0);
        int i17 = 0;
        while (i17 < iO) {
            int i18 = iO;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str2);
            String str8 = str6;
            sb6.append(".link.memberlist.member");
            if (i17 == 0) {
                str = str5;
                objValueOf = "";
            } else {
                str = str5;
                objValueOf = Integer.valueOf(i17);
            }
            sb6.append(objValueOf);
            sb6.append(".username");
            String str9 = (String) mapC.get(sb6.toString());
            if (str9 == null) {
                str9 = "";
            }
            linkedList.add(str9);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str2);
            sb7.append(".link.memberlist.member");
            sb7.append(i17 == 0 ? "" : Integer.valueOf(i17));
            sb7.append(".nickname");
            String str10 = (String) mapC.get(sb7.toString());
            if (str10 == null) {
                str10 = "";
            }
            linkedList2.add(str10);
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str2);
            sb8.append(".link.memberlist.member");
            sb8.append(i17 == 0 ? "" : Integer.valueOf(i17));
            sb8.append(".headimgurl");
            String str11 = (String) mapC.get(sb8.toString());
            if (str11 == null) {
                str11 = "";
            }
            linkedList3.add(str11);
            StringBuilder sb9 = new StringBuilder();
            sb9.append(str2);
            sb9.append(".link.memberlist.member");
            sb9.append(i17 == 0 ? "" : Integer.valueOf(i17));
            sb9.append(".quitchatroominfo");
            String str12 = (String) mapC.get(sb9.toString());
            if (str12 == null) {
                str12 = "";
            }
            linkedList4.add(str12);
            StringBuilder sb10 = new StringBuilder();
            sb10.append(str2);
            sb10.append(".link.memberlist.member");
            sb10.append(i17 == 0 ? "" : Integer.valueOf(i17));
            sb10.append(".appid");
            String str13 = (String) mapC.get(sb10.toString());
            if (str13 == null) {
                str13 = "";
            }
            linkedList5.add(str13);
            StringBuilder sb11 = new StringBuilder();
            sb11.append(str2);
            sb11.append(".link.memberlist.member");
            sb11.append(i17 == 0 ? "" : Integer.valueOf(i17));
            sb11.append(".descid");
            String str14 = (String) mapC.get(sb11.toString());
            if (str14 == null) {
                str14 = "";
            }
            linkedList6.add(str14);
            i17++;
            iO = i18;
            str6 = str8;
            str5 = str;
        }
        String str15 = str5;
        String str16 = str6;
        i0 i0Var = o9.f251533o;
        LinkedList linkedList7 = new LinkedList();
        LinkedList linkedList8 = new LinkedList();
        LinkedList linkedList9 = new LinkedList();
        LinkedList linkedList10 = linkedList6;
        u uVar = new u(o9.f251535q.j(str3));
        uVar.f(o9.f251534p.j(b(str4, linkedList)));
        LinkedList linkedList11 = linkedList5;
        uVar.f(o9.f251537s.i(0));
        d0 d0VarG = o9.f251533o.g(linkedList7);
        d0VarG.f300465d = uVar;
        d0VarG.f300467f = linkedList8;
        d0VarG.f300468g = linkedList9;
        o9 o9Var = (o9) d0VarG.a().o(j1.u().f345459f, o9.class);
        try {
            im.b bVar = new im.b();
            if (o9Var == null) {
                o9Var = new o9();
                o9Var.field_chatRoomName = strG2;
                o9Var.field_hashKey = b(str4, linkedList);
                o9Var.field_primaryKey = b(str4, linkedList) + "_" + System.currentTimeMillis();
                im.c cVar = new im.c();
                cVar.f270834d = str4;
                cVar.f270838h = (String) mapC.get(str2 + ".link.inviter.appid");
                cVar.f270839i = (String) mapC.get(str2 + ".link.inviter.descid");
                bVar.f270831d = cVar;
                int i19 = 0;
                while (i19 < linkedList.size()) {
                    LinkedList linkedList12 = bVar.f270832e;
                    im.c cVar2 = new im.c();
                    cVar2.f270834d = (String) linkedList.get(i19);
                    cVar2.f270835e = (String) linkedList2.get(i19);
                    cVar2.f270836f = (String) linkedList3.get(i19);
                    cVar2.f270837g = (String) linkedList4.get(i19);
                    LinkedList linkedList13 = linkedList11;
                    cVar2.f270838h = (String) linkedList13.get(i19);
                    LinkedList linkedList14 = linkedList10;
                    cVar2.f270839i = (String) linkedList14.get(i19);
                    linkedList12.add(cVar2);
                    i19++;
                    linkedList11 = linkedList13;
                    linkedList10 = linkedList14;
                }
            } else {
                bVar.parseFrom(o9Var.field_data);
            }
            LinkedList linkedList15 = bVar.f270833f;
            im.a aVar = new im.a();
            aVar.f270827d = str15;
            aVar.f270828e = str16;
            aVar.f270829f = str7;
            aVar.f270830g = b4Var.f395294r;
            linkedList15.add(aVar);
            o9Var.field_msgId = b4Var.f395294r;
            o9Var.field_state = 0;
            o9Var.field_read = 0;
            o9Var.field_data = bVar.toByteArray();
            o9Var.field_updateTime = kc.a();
            a0 a0Var = j1.u().f345459f;
            kt4.c cVar3 = new kt4.c(kt4.b.f294021d, String.valueOf(o9Var.field_primaryKey), "MicroMsg.SDK.BaseRoomVerifyApplicationStg");
            cVar3.f294028d = o9Var;
            new it4.d(o9Var, cVar3, o9.G, "MicroMsg.SDK.BaseRoomVerifyApplicationStg").a(a0Var);
            ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().doNotify(str3);
            LinkedList linkedList16 = new LinkedList();
            LinkedList linkedList17 = new LinkedList();
            LinkedList linkedList18 = new LinkedList();
            u uVar2 = new u(o9.f251535q.j(str3));
            uVar2.f(o9.f251538t.i(0).d(o9.f251537s.i(0)));
            linkedList17.add(o9.f251539u.u());
            d0 d0VarG2 = o9.f251533o.g(linkedList16);
            d0VarG2.f300465d = uVar2;
            d0VarG2.f300467f = linkedList17;
            d0VarG2.f300468g = linkedList18;
            List listK = d0VarG2.a().k(j1.u().f345459f, o9.class);
            p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(str3);
            if (p3VarP != null) {
                p3VarP.c2(((ArrayList) listK).size());
                ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, str3);
                ((u1) ((i3) j1.s(i3.class))).ga().T(p3VarP);
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.ChatroomAccessVerifySysCmdMsgListener", e16, null, new Object[0]);
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }

    public final String b(String str, List list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList, new a(this));
        return rj.k.g((str + ":" + linkedList.toString()).getBytes());
    }
}
