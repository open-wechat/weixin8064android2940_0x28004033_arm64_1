package com.tencent.mm.modelgetchatroommsg;

import bv4.n0;
import com.tencent.mm.autogen.events.SilenceNotifyEvent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.c0;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.g2;
import com.tencent.mm.storage.h2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.Map;
import nt0.cc;
import ql.a0;
import qp4.m1;
import r53.i3;
import r53.q3;
import rg0.j1;
import rn0.q;
import wq4.c4;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final SilenceNotifyEvent f66806d;

    public h(SilenceNotifyEvent silenceNotifyEvent, g gVar) {
        this.f66806d = silenceNotifyEvent;
    }

    public final void a() {
        String strConcat;
        int i16;
        String str;
        Class cls;
        String str2;
        boolean z16;
        long jS0;
        Map mapC;
        String str3;
        long jS02;
        strConcat = "";
        if (!j1.a()) {
            m2.s("MicroMsg.GetChatroomMsgReceiver", "[UpdateMsgSeqStorageTask$run] accHasReady no!", null);
            return;
        }
        byte[] bArr = this.f66806d.f52127g.f214185a;
        if (bArr == null) {
            m2.e("MicroMsg.GetChatroomMsgReceiver", "[UpdateMsgSeqStorageTask$run] data is null", null);
            return;
        }
        c4 c4Var = new c4();
        try {
            c4Var.parseFrom(bArr);
        } catch (Exception e16) {
            m2.n("MicroMsg.GetChatroomMsgReceiver", e16, "", new Object[0]);
        }
        System.currentTimeMillis();
        String strG = yy0.j1.g(c4Var.f396118d);
        int i17 = c4Var.f396120f;
        long j16 = c4Var.f396121g * 1000;
        h2 h2Var = (h2) ((u1) ((i3) j1.s(i3.class))).aa();
        if (h2Var.n(strG)) {
            m2.j("MicroMsg.GetChatroomMsgReceiver", "[UpdateMsgSeqStorageTask$run#update] chatRoomId:%s updatePushSeqRet[%s]:%s updatePushCreateTimeRet[%s]:%s", strG, Integer.valueOf(i17), Boolean.valueOf(h2Var.q(strG, i17)), Long.valueOf(j16), Boolean.valueOf(h2Var.p(strG, j16)));
            str = "MicroMsg.GetChatroomMsgReceiver";
        } else {
            i8 i8VarA7 = ((u1) ((i3) j1.s(i3.class))).Ka().a7(strG);
            if (i8VarA7 != null && i8VarA7.getMsgId() == 0) {
                m2.s("MicroMsg.GetChatroomMsgReceiver", "[UpdateMsgSeqStorageTask$run] has not any ReceivedMsg!", null);
                i8VarA7 = null;
            }
            if (i8VarA7 != null) {
                i16 = i17;
                m2.s("MicroMsg.GetChatroomMsgReceiver", "[lastFaultMsgInfo] lastFaultMsgInfo:%s timeFormat:%s", x8.G1(i8VarA7.j()), m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, i8VarA7.getCreateTime() / 1000));
            } else {
                i16 = i17;
            }
            g2 g2Var = new g2();
            g2Var.field_username = strG;
            g2Var.field_lastPushSeq = i16;
            g2Var.field_lastLocalSeq = i8VarA7 != null ? i8VarA7.L0() : i16 - 1;
            g2Var.field_lastPushCreateTime = j16;
            g2Var.field_lastLocalCreateTime = i8VarA7 != null ? i8VarA7.getCreateTime() : j16 - 1;
            Object[] objArr = new Object[6];
            objArr[0] = Long.valueOf(h2Var.m(g2Var, false));
            objArr[1] = strG;
            objArr[2] = Integer.valueOf(i16);
            objArr[3] = Long.valueOf(j16);
            objArr[4] = Long.valueOf(i8VarA7 != null ? i8VarA7.L0() : i16 - 1);
            objArr[5] = Long.valueOf(i8VarA7 != null ? i8VarA7.getCreateTime() : j16 - 1);
            str = "MicroMsg.GetChatroomMsgReceiver";
            m2.j(str, "[UpdateMsgSeqStorageTask$run#insert] ret:%s,chatRoomId:%s updatePushSeq:%s updatePushCreateTime:%s field_lastLocalSeq:%s field_lastLocalCreateTime:%s", objArr);
            ql3.f.INSTANCE.idkeyStat(403L, 77L, 1L, true);
        }
        System.currentTimeMillis();
        System.currentTimeMillis();
        String strG2 = yy0.j1.g(c4Var.f396118d);
        int i18 = c4Var.f396120f;
        long j17 = c4Var.f396119e;
        int i19 = c4Var.f396121g;
        int i26 = c4Var.f396124m;
        int i27 = c4Var.f396125n;
        int iG1 = c4Var.f396122h;
        String strG3 = yy0.j1.g(c4Var.f396123i);
        m2.j(str, "summerbadcr updateConv chatRoomId[%s], newMsgId[%d], createTime[%d], isActed[%d], msgseq[%d], msgType[%d], unDeliverCount[%d], content[%s]", strG2, Long.valueOf(j17), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i18), Integer.valueOf(i27), Integer.valueOf(iG1), x8.G1(strG3));
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(strG2);
        if (p3VarP == null) {
            p3VarP = new p3(strG2);
            cls = i3.class;
            p3VarP.u1(i19 * 1000);
            long j18 = i18;
            p3VarP.T1(j18);
            p3VarP.b2(1);
            p3VarP.a2(1);
            f.d().b(strG2);
            b4 b4Var = (b4) ((u1) ((i3) j1.s(cls))).ma();
            if (strG2 == null) {
                b4Var.getClass();
                jS02 = 0;
            } else {
                jS02 = b4Var.s0("SELECT max(lastSeq) FROM DeletedConversationInfo WHERE userName=? OR userName=''", new String[]{strG2});
            }
            m2.j(str, "summerbadcr updateConv new conv lastDeleteSeq(FirstUnDeliverSeq)[%d], msgSeq[%d]", Long.valueOf(jS02), Integer.valueOf(i18));
            if (jS02 > 0) {
                j18 = jS02;
            }
            p3VarP.G1(j18);
            str2 = strG3;
            z16 = true;
        } else {
            cls = i3.class;
            int iV0 = (int) p3VarP.V0();
            if (i18 > iV0) {
                str2 = strG3;
                p3VarP.T1(i18);
                int iF1 = p3VarP.f1();
                p3VarP.a2(iG1);
                p3VarP.u1(i19 * 1000);
                if (iG1 <= p3VarP.g1()) {
                    iG1 = (iG1 - iF1) + p3VarP.g1();
                }
                if (iG1 < 0) {
                    m2.e(str, "why???, unreadCount %d", Integer.valueOf(iG1));
                    iG1 = 0;
                }
                p3VarP.b2(iG1);
                long jL0 = p3VarP.L0();
                m2.j(str, "summerbadcr updateConv  msgSeq[%d], firstSeq[%d], lastseq[%d]", Integer.valueOf(i18), Long.valueOf(jL0), Integer.valueOf(iV0));
                if (jL0 > 0) {
                    i8 i8VarD2 = ((u1) ((i3) j1.s(cls))).Ka().D2(strG2, iV0);
                    if (i8VarD2.getMsgId() > 0) {
                        p3VarP.G1(i8VarD2.L0());
                    }
                } else {
                    b4 b4Var2 = (b4) ((u1) ((i3) j1.s(cls))).ma();
                    if (strG2 == null) {
                        b4Var2.getClass();
                        jS0 = 0;
                    } else {
                        jS0 = b4Var2.s0("SELECT max(lastSeq) FROM DeletedConversationInfo WHERE userName=? OR userName=''", new String[]{strG2});
                    }
                    if (jS0 > 0) {
                        p3VarP.G1(jS0);
                    } else {
                        long jA6 = ((u1) ((i3) j1.s(cls))).Ka().A6(strG2);
                        m2.j(str, "summerbadcr updateConv lastMsgSeq[%s]", Long.valueOf(jA6));
                        if (jA6 > 0) {
                            p3VarP.G1(jA6);
                        }
                    }
                }
            } else {
                str2 = strG3;
                if (i18 == iV0 && iG1 == 0 && p3VarP.g1() > 0) {
                    p3VarP.b2(0);
                }
            }
            z16 = false;
        }
        if (i26 > 0) {
            p3VarP.m1(p3VarP.y0() + i26);
        }
        i8 i8Var = new i8();
        i8Var.p1(0);
        i8Var.G1(strG2);
        i8Var.setType(i27);
        i8Var.g1(str2);
        if (i27 == 49) {
            q qVarU = q.u(c0.l(strG2, "", str2));
            i8Var.setType(t0.p(qVarU));
            i8Var.g1(i8Var.w2() ? qVarU.f347451m : str2);
        } else if (i27 == 10002) {
            ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
            cc.f314154a.getClass();
            if (i8Var.getType() == 10002 && !x8.K0(str2)) {
                if (x8.K0(str2)) {
                    m2.e("MicroMsg.SysCmdMsgExtension", "null msg content", null);
                } else if (str2.startsWith("~SEMI_XML~")) {
                    mapC = r7.a(str2);
                    if (mapC == null) {
                        m2.e("MicroMsg.SysCmdMsgExtension", "SemiXml values is null, msgContent %s", str2);
                    } else {
                        str3 = "brand_service";
                        if (str3 != null && str3.equals("revokemsg")) {
                            m2.j("MicroMsg.SysCmdMsgExtension", "mm hit MM_DATA_SYSCMD_NEWXML_SUBTYPE_REVOKE", null);
                            String str4 = (String) mapC.get(".sysmsg.revokemsg.newmsgid");
                            String str5 = (String) mapC.get(".sysmsg.revokemsg.replacemsg");
                            m2.j("MicroMsg.SysCmdMsgExtension", "ashutest::[oneliang][xml parse] ,msgId:%s,replaceMsg:%s ", str4, str5);
                            i8Var.g1(str5);
                            i8Var.setType(10000);
                        }
                    }
                } else {
                    int iIndexOf = str2.indexOf("<sysmsg");
                    if (iIndexOf == -1) {
                        m2.e("MicroMsg.SysCmdMsgExtension", "msgContent not start with <sysmsg", null);
                    } else {
                        mapC = da.c(str2.substring(iIndexOf), "sysmsg", null);
                        if (mapC == null) {
                            m2.e("MicroMsg.SysCmdMsgExtension", "XmlParser values is null, msgContent %s", str2);
                        } else {
                            str3 = (String) mapC.get(".sysmsg.$type");
                            if (str3 != null) {
                                m2.j("MicroMsg.SysCmdMsgExtension", "mm hit MM_DATA_SYSCMD_NEWXML_SUBTYPE_REVOKE", null);
                                String str42 = (String) mapC.get(".sysmsg.revokemsg.newmsgid");
                                String str52 = (String) mapC.get(".sysmsg.revokemsg.replacemsg");
                                m2.j("MicroMsg.SysCmdMsgExtension", "ashutest::[oneliang][xml parse] ,msgId:%s,replaceMsg:%s ", str42, str52);
                                i8Var.g1(str52);
                                i8Var.setType(10000);
                            }
                        }
                    }
                }
            }
        }
        p3VarP.P1(0);
        p3VarP.t1(i8Var.j());
        p3VarP.V1(Integer.toString(i8Var.getType()));
        if (((u1) ((i3) j1.s(cls))).ga().w() != null) {
            PString pString = new PString();
            PString pString2 = new PString();
            PInt pInt = new PInt();
            a0.d(i8Var, pString, pString2, pInt, false);
            p3VarP.v1(pString.value);
            p3VarP.y1(pString2.value);
            p3VarP.L1(pInt.value);
            if (i8Var.getType() == 49) {
                String str6 = (String) da.c(p3VarP.j(), "msg", null).get(".msg.appmsg.title");
                String strG0 = p3VarP.G0();
                if (strG0 == null) {
                    strG0 = "";
                }
                if (!x8.K0(str6)) {
                    strConcat = " ".concat(str6 != null ? str6 : "");
                }
                p3VarP.v1(strG0.concat(strConcat));
            }
        } else {
            p3VarP.v1(p3VarP.j());
        }
        if (z16) {
            m2.j(str, "summerbadcr updateConv insert username[%s], ret[%d], firstSeq[%d], lastSeq[%d], undeliver[%d]", strG2, Long.valueOf(((u1) ((i3) j1.s(cls))).ga().I(p3VarP)), Long.valueOf(p3VarP.L0()), Long.valueOf(p3VarP.V0()), Integer.valueOf(p3VarP.f1()));
        } else {
            p3VarP.p1(p3VarP.D0() & (-1048577));
            m2.j(str, "summerbadcr updateConv update username[%s], ret[%d], firstSeq[%d], lastSeq[%d], undeliver[%d]", strG2, Long.valueOf(((u1) ((i3) j1.s(cls))).ga().a0(p3VarP, strG2, true, true)), Long.valueOf(p3VarP.L0()), Long.valueOf(p3VarP.V0()), Integer.valueOf(p3VarP.f1()));
        }
        System.currentTimeMillis();
    }

    @Override // java.lang.Runnable
    public void run() {
        System.currentTimeMillis();
        try {
            a();
        } catch (Exception e16) {
            m2.n("MicroMsg.GetChatroomMsgReceiver", e16, "", new Object[0]);
        }
        System.currentTimeMillis();
    }
}
