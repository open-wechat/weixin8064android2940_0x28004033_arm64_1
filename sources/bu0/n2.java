package bu0;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import nt0.g9;
import nt0.s9;
import r53.i3;
import wq4.b10;
import wq4.c10;
import wq4.g66;
import wq4.lz6;
import wq4.tq5;
import wq4.yo5;

/* loaded from: classes7.dex */
public class n2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f17903d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f17904e;

    public n2(String str, int i16, String str2, LinkedList linkedList, String str3) {
        this(str, i16, str2, linkedList, str3, 0, null, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17903d = u0Var;
        return dispatch(sVar, this.f17904e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 359;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        g66 g66Var;
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f17904e;
            b10 b10Var = (b10) oVar.f66620a.f66594a;
            c10 c10Var = (c10) oVar.f66621b.f66604a;
            if (b10Var.f395226d == 10 && b10Var.f395228f != null && ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p(b10Var.f395228f) != null) {
                LinkedList linkedList = c10Var.f396065f;
                int i19 = 10002;
                int i26 = 2;
                if (linkedList == null || linkedList.size() <= 0) {
                    lz6 lz6Var = c10Var.f396063d;
                    if (lz6Var != null) {
                        String str2 = b10Var.f395228f;
                        if (lz6Var == null || x8.K0(lz6Var.f404540f) || x8.K0(lz6Var.f404539e)) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneBizClickCommand", "insertReportLocationMsg tips is null", null);
                        } else {
                            int i27 = lz6Var.f404538d;
                            if (i27 != 1) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneBizClickCommand", "insertReportLocationMsg %d", Integer.valueOf(i27));
                            } else {
                                String str3 = lz6Var.f404539e;
                                String str4 = lz6Var.f404540f;
                                StringBuffer stringBuffer = new StringBuffer("<sysmsg type=\"biz_services_mute\"><biz_services_mute><text><![CDATA[");
                                stringBuffer.append(str3);
                                stringBuffer.append("]]></text><link><scene>biz_services_mute</scene><text><![CDATA[");
                                stringBuffer.append(str4);
                                stringBuffer.append("]]></text></link></biz_services_mute></sysmsg>");
                                i8 i8Var = new i8();
                                i8Var.G1(str2);
                                i8Var.p1(2);
                                i8Var.setType(10002);
                                i8Var.h1(g9.p());
                                i8Var.g1(stringBuffer.toString());
                                g9.x(i8Var);
                            }
                        }
                    }
                } else {
                    if (c10Var.f396064e != null) {
                        r4.G().D("key_cookie_" + b10Var.f395228f, c10Var.f396064e.f181696a);
                    }
                    LinkedList linkedList2 = c10Var.f396065f;
                    String str5 = b10Var.f395228f;
                    if (linkedList2 != null && linkedList2.size() != 0) {
                        StringBuilder sb6 = new StringBuilder();
                        int i28 = 0;
                        while (i28 < linkedList2.size() && (g66Var = (g66) linkedList2.get(i28)) != null && !x8.K0(g66Var.f399663e) && !x8.K0(g66Var.f399664f)) {
                            StringBuffer stringBuffer2 = new StringBuffer("<sysmsg type=\"biz_sys_msg_tips\"><biz_sys_msg_tips><text><![CDATA[");
                            stringBuffer2.append(g66Var.f399663e);
                            stringBuffer2.append("]]></text><link><scene>biz_sys_msg_tips</scene><text><![CDATA[");
                            stringBuffer2.append(g66Var.f399664f);
                            stringBuffer2.append("]]></text><action_type>");
                            stringBuffer2.append(g66Var.f399662d);
                            stringBuffer2.append("</action_type></link></biz_sys_msg_tips></sysmsg>");
                            i8 i8Var2 = new i8();
                            i8Var2.G1(str5);
                            i8Var2.p1(i26);
                            i8Var2.setType(i19);
                            i8Var2.h1(g9.p());
                            i8Var2.g1(stringBuffer2.toString());
                            g9.x(i8Var2);
                            if (i28 != 0) {
                                sb6.append(";");
                            }
                            sb6.append(g66Var.f399663e + g66Var.f399664f);
                            i28++;
                            i19 = 10002;
                            i26 = 2;
                        }
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30451, str5, sb6, 0, 1);
                    }
                }
            }
            lz6 lz6Var2 = c10Var.f396063d;
        }
        this.f17903d.onSceneEnd(i17, i18, str, this);
    }

    public n2(String str, int i16, String str2, LinkedList linkedList, String str3, int i17, yo5 yo5Var, tq5 tq5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new b10();
        lVar.f66575b = new c10();
        lVar.f66576c = "/cgi-bin/micromsg-bin/clickcommand";
        lVar.f66577d = 359;
        lVar.f66578e = 176;
        lVar.f66579f = 1000000176;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17904e = oVarA;
        b10 b10Var = (b10) oVarA.f66620a.f66594a;
        b10Var.f395226d = i16;
        b10Var.f395227e = str2;
        b10Var.f395228f = str;
        b10Var.f395229g = s9.n();
        b10Var.f395231i = i17;
        b10Var.f395232m = com.tencent.mm.storage.i1.f183472b;
        b10Var.f395235p = str3;
        if (linkedList != null) {
            b10Var.f395230h = linkedList;
        }
        if (yo5Var != null) {
            b10Var.f395233n = yo5Var;
        }
        if (tq5Var != null) {
            b10Var.f395234o = tq5Var;
        }
        if (i16 == 14) {
            r4.G().R("key_cookie_" + str);
        } else if (i16 == 10) {
            byte[] bArrJ = r4.G().j("key_cookie_" + str);
            if (bArrJ != null) {
                b10Var.f395236q = new com.tencent.mm.protobuf.g(bArrJ, 0, bArrJ.length);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBizClickCommand", "click command : %s, type: %s, info: %s, MsgSource : %s, MsgReport size %d, scene %d", str, Integer.valueOf(i16), str2, b10Var.f395229g, Integer.valueOf(b10Var.f395230h.size()), Integer.valueOf(i17));
    }
}
