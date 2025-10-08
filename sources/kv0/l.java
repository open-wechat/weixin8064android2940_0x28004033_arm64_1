package kv0;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.i8;
import java.util.Map;
import nt0.g9;
import nt0.w1;
import r53.a4;
import rg0.j1;
import wq4.b4;

/* loaded from: classes7.dex */
public class l implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        e2 e2VarG0;
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).equals("NewXmlUpgradeAssociateChatRoom")) {
            if (map != null) {
                if (map.containsKey(".sysmsg.NewXmlUpgradeAssociateChatRoom.text")) {
                    String str2 = (String) map.get(".sysmsg.NewXmlUpgradeAssociateChatRoom.text");
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = (String) map.get(".sysmsg.NewXmlUpgradeAssociateChatRoom.roomname");
                    String str4 = str3 != null ? str3 : "";
                    if (x8.K0(str2) || x8.K0(str4)) {
                        m2.j("MicroMsg.UpgradeAssociateChatRoomNewXmlMsg", "chatroom:%s text:%s ", str4, x8.G1(str2));
                    } else {
                        i8 i8Var = new i8();
                        i8Var.p1(0);
                        i8Var.G1(str4);
                        i8Var.C1(3);
                        i8Var.g1(str2);
                        i8Var.h1(g9.m(str4, System.currentTimeMillis() / 1000));
                        i8Var.setType(10000);
                        i8Var.i1(i8Var.F0() | 8);
                        m2.j("MicroMsg.UpgradeAssociateChatRoomNewXmlMsg", "chatroom:%s text:%s msgId:%s", str4, x8.G1(str2), Long.valueOf(g9.x(i8Var)));
                    }
                } else {
                    m2.j("MicroMsg.UpgradeAssociateChatRoomNewXmlMsg", "no contains text", null);
                }
            }
        } else if ("mmchatroombarannouncememt".equals(str)) {
            f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
            String strG = yy0.j1.g(p0Var.f66635a.f395284e);
            b4 b4Var = p0Var.f66635a;
            String strG2 = yy0.j1.g(b4Var.f395285f);
            if (w1.s().equals(strG)) {
                e2VarG0 = f2VarA.G0(strG2);
                if (e2VarG0 == null) {
                    e2VarG0 = new e2();
                    e2VarG0.field_chatroomname = strG2;
                }
                e2VarG0.field_chatroomnoticeEditor = strG;
            } else {
                e2 e2VarG02 = f2VarA.G0(strG);
                if (e2VarG02 == null) {
                    e2VarG02 = new e2();
                    e2VarG02.field_chatroomname = strG;
                }
                e2VarG0 = e2VarG02;
                e2VarG0.field_chatroomnoticeEditor = g9.s(b4Var.f395287h.f406577d);
            }
            e2VarG0.field_chatroomnoticePublishTime = b4Var.f395291o;
            String str5 = (String) map.get(".sysmsg.mmchatroombarannouncememt.content");
            if (!x8.K0(str5) && !str5.equals(e2VarG0.field_chatroomnotice)) {
                e2VarG0.field_chatroomNoticeNew = 1;
            } else if (x8.K0(str5)) {
                e2VarG0.field_chatroomNoticeNew = 0;
            }
            e2VarG0.field_chatroomnotice = str5;
            f2VarA.replace(e2VarG0);
        }
        return null;
    }
}
