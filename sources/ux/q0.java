package ux;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import java.util.Map;
import r53.a4;
import r53.i3;

/* loaded from: classes7.dex */
public final class q0 implements a4 {
    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map values, com.tencent.mm.modelbase.p0 p0Var) {
        int iD1;
        boolean zInsert;
        kotlin.jvm.internal.o.g(values, "values");
        if (kotlin.jvm.internal.o.b(str, "mmec_gift_msg")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "consumeNewXml, subType: " + str, null);
            String str2 = (String) values.get(".sysmsg.mmec_gift_msg.subtype");
            boolean z16 = true;
            if (str2 == null || str2.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "giftXmlSubType is null", null);
                iD1 = 0;
            } else {
                iD1 = x8.D1(str2, 0);
            }
            if (iD1 == 1) {
                String str3 = (String) values.get(".sysmsg.mmec_gift_msg.gift_msgid");
                if (str3 == null || str3.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeGiftStatus, giftMsgId is empty", null);
                    return null;
                }
                String str4 = (String) values.get(".sysmsg.mmec_gift_msg.gift_msg_xml");
                if (str4 == null || str4.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeGiftStatus, msgXml is empty", null);
                    return null;
                }
                byte[] bArrDecode = Base64.decode(str4, 0);
                kotlin.jvm.internal.o.d(bArrDecode);
                String str5 = new String(bArrDecode, wk5.c.f393260a);
                wx.e eVarX0 = wx.d.f417803a.a().x0(str3);
                long j16 = eVarX0.field_msgLocalId;
                String str6 = eVarX0.field_talkerUserName;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeGiftStatus, giftMsgId:" + str3 + ", msgId:" + j16 + ", talker:" + str6, null);
                sn0.f0 f0Var = sn0.g0.U0;
                i8 i8VarK = f0Var.k(str6, j16);
                if (i8VarK != null) {
                    i8 i8VarK2 = f0Var.k(str6, j16);
                    String strIa = ((o0) ((ox.r1) bv4.n0.c(ox.r1.class))).Ia(i8VarK, str5);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeGiftStatus, newMsgXml:".concat(strIa), null);
                    i8VarK.g1(strIa);
                    ox.r1 r1Var = (ox.r1) bv4.n0.c(ox.r1.class);
                    kotlin.jvm.internal.o.d(i8VarK2);
                    if (!((o0) r1Var).fa(i8VarK2, i8VarK)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeGiftStatus, do not update msg", null);
                        return null;
                    }
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, i8VarK, true);
                    if (((o0) ((ox.r1) bv4.n0.c(ox.r1.class))).ya()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeGiftStatus, check red digest start", null);
                        ox.r1 r1Var2 = (ox.r1) bv4.n0.c(ox.r1.class);
                        kotlin.jvm.internal.o.d(str6);
                        o0 o0Var = (o0) r1Var2;
                        o0Var.getClass();
                        if (o0Var.ga(str6)) {
                            qn4.c cVar = new qn4.c();
                            String strJ = i8VarK.j();
                            if (strJ == null) {
                                strJ = "";
                            }
                            cVar.fromXml(strJ);
                            bn4.b bVarM = cVar.m();
                            cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
                            if (aVar == null) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, ecsGiftAppMsgInfo is null", null);
                            } else if (aVar.u().size() <= 0) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, gift msg list is empty", null);
                            } else {
                                Object obj = aVar.u().get(0);
                                kotlin.jvm.internal.o.f(obj, "get(...)");
                                cn4.b bVar = (cn4.b) obj;
                                if (bVar.m() == 2 || bVar.m() == 4) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, gift invalid, start check digest", null);
                                    if (aVar.E() != 2 || o0Var.Na(aVar.C())) {
                                        zy.f fVarX0 = ((zy.d) ((ox.p1) bv4.n0.c(ox.p1.class))).aa().x0(str6);
                                        long j17 = fVarX0 != null ? fVarX0.field_lastHandleEcsGiftTimeStampMs : 0L;
                                        long createTime = i8VarK.getCreateTime();
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, orderId:" + aVar.w() + ", last handle:" + j17 + ", msg create time:" + createTime, null);
                                        if (j17 > createTime) {
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, this msg has been read, invalid do nothing", null);
                                        } else {
                                            int i16 = fVarX0 != null ? fVarX0.field_ecsUnhandledGiftCount : 0;
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, talker:" + str6 + ", unhandledCnt:" + i16 + ", ret:" + (i16 <= 0 ? ((zy.d) ((ox.p1) bv4.n0.c(ox.p1.class))).aa().O0(str6, 0) : ((zy.d) ((ox.p1) bv4.n0.c(ox.p1.class))).aa().O0(str6, i16 - 1)), null);
                                            if (i16 <= 1) {
                                                p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p(str6);
                                                p3VarP.h2(4096);
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, update conv ret:" + ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().a0(p3VarP, str6, true, true), null);
                                            }
                                        }
                                    } else {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, is exclusive gift but not exclusive receiver", null);
                                    }
                                }
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, not handle conv", null);
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeGiftStatus, get msg null", null);
                }
            } else if (iD1 == 2) {
                String str7 = (String) values.get(".sysmsg.mmec_gift_msg.to_username");
                if (str7 == null || str7.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeBackupMsg, to username is empty", null);
                    return null;
                }
                String str8 = (String) values.get(".sysmsg.mmec_gift_msg.gift_msg_xml");
                if (str8 != null && str8.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeBackupMsg, msgXml is empty", null);
                    return null;
                }
                byte[] bArrDecode2 = Base64.decode(str8, 0);
                kotlin.jvm.internal.o.d(bArrDecode2);
                String str9 = new String(bArrDecode2, wk5.c.f393260a);
                String str10 = (String) values.get(".sysmsg.mmec_gift_msg.msgsvrid");
                Long lValueOf = str10 != null ? Long.valueOf(d8.b(str10)) : null;
                if (lValueOf != null && lValueOf.longValue() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeBackupMsg, msg svr id is empty", null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeBackupMsg, msgXml: " + str9 + ", toUserName: " + str7, null);
                o0 o0Var2 = (o0) ((ox.r1) bv4.n0.c(ox.r1.class));
                o0Var2.getClass();
                ((rd5.t0) rd5.t0.f344539d).h(new k0(o0Var2, str9, str7, false, lValueOf), "MicroMsg.EcsGiftMsgService");
            } else if (iD1 == 3) {
                if (!((o0) ((ox.r1) bv4.n0.c(ox.r1.class))).ya()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeLotteryDraw, toggle close, not show red digest", null);
                    return null;
                }
                String talker = (String) values.get(".sysmsg.mmec_gift_msg.to_username");
                if (talker == null || talker.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeLotteryDraw, to username is empty", null);
                    return null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftNewXmlConsumer", "SubTypeLotteryDraw, check digest, talker is " + talker, null);
                o0 o0Var3 = (o0) ((ox.r1) bv4.n0.c(ox.r1.class));
                o0Var3.getClass();
                kotlin.jvm.internal.o.g(talker, "talker");
                if (o0Var3.ga(talker)) {
                    zy.g gVarAa = ((zy.d) ((ox.p1) bv4.n0.c(ox.p1.class))).aa();
                    gVarAa.getClass();
                    if (gVarAa.R0(talker)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsConversationRecordStorage", "insertOrUpdateEcsGiftRedLabelType, talker:" + talker + ", red label type:2", null);
                        zInsert = gVarAa.execSQL("EcsConversationRecord", "UPDATE EcsConversationRecord SET ecsGiftRedLabelType=2 WHERE talker='" + talker + '\'');
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsConversationRecordStorage", "updateEcsRedLabelType, talker:" + talker + ", unhandled count:2, ret:" + zInsert, null);
                    } else {
                        zy.f fVar = new zy.f();
                        fVar.field_talker = talker;
                        fVar.field_ecsUnhandledGiftCount = 0;
                        fVar.field_ecsGiftRedLabelType = 2;
                        zInsert = gVarAa.insert(fVar);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsConversationRecordStorage", "insertOrUpdateEcsGiftRedLabelType, insert new, talker:" + talker + ", red label type:2", null);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "markEcsGiftRedLabelLotteryDraw, talker:" + talker + ", ret:" + zInsert, null);
                    p3 p3VarP2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p(talker);
                    kotlin.jvm.internal.o.f(p3VarP2, "get(...)");
                    p3VarP2.p1(p3VarP2.D0() | 4096);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "markEcsGiftRedLabelLotteryDraw, update conv ret:" + ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().a0(p3VarP2, talker, true, true), null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "markEcsGiftRedLabelLotteryDraw, not handle conv", null);
                }
            }
        }
        return null;
    }
}
