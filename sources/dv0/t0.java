package dv0;

import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.autogen.events.SendMsgSuccessEvent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.database.SQLiteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.g8;
import nt0.g9;
import nt0.kc;
import nt0.s9;
import r53.g3;
import r53.i3;
import r53.l3;
import r53.q3;
import r53.w3;
import wq4.oh5;
import wq4.pa4;
import wq4.qa4;
import wq4.qm5;
import wq4.rm5;

/* loaded from: classes7.dex */
public class t0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: r */
    public static final List f216418r = new ArrayList();

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f216419d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f216420e;

    /* renamed from: f */
    public final long f216421f;

    /* renamed from: g */
    public final String f216422g;

    /* renamed from: h */
    public int f216423h;

    /* renamed from: i */
    public final List f216424i;

    /* renamed from: m */
    public int f216425m;

    /* renamed from: n */
    public boolean f216426n;

    /* renamed from: o */
    public final List f216427o;

    /* renamed from: p */
    public i8 f216428p;

    /* renamed from: q */
    public l3 f216429q;

    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public t0(String str, String str2, int i16, int i17, Object obj) {
        ?? r26;
        boolean z16;
        this.f216423h = 15;
        this.f216424i = new LinkedList();
        this.f216425m = 3;
        this.f216426n = false;
        this.f216427o = new ArrayList();
        this.f216428p = null;
        this.f216429q = null;
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            boolean z17 = x8.f182599a;
        }
        if (x8.K0(str)) {
            return;
        }
        i8 i8Var = new i8();
        i8Var.C1(1);
        i8Var.G1(str);
        i8Var.h1(g9.o(str));
        i8Var.p1(1);
        i8Var.g1(str2);
        i8Var.setType(i16);
        String strAa = ((k1) ((w3) bv4.n0.c(w3.class))).aa(i8Var);
        Object[] objArr = new Object[3];
        objArr[0] = strAa;
        objArr[1] = Boolean.valueOf(obj == null);
        objArr[2] = Integer.valueOf(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "[mergeMsgSource] rawSource:%s args is null:%s flag:%s", objArr);
        if (!x8.K0(strAa) && !strAa.startsWith("<msgsource>")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSendMsg", "[mergeMsgSource] the msgsource is right? %s", strAa);
        } else if ((i17 & 1) != 0 && (obj instanceof HashMap)) {
            StringBuffer stringBuffer = new StringBuffer();
            if (x8.K0(strAa)) {
                stringBuffer.append("<msgsource>");
            }
            for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                String str3 = (String) entry.getValue();
                String str4 = (String) entry.getKey();
                if (x8.K0(str3) || x8.K0(str4)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSendMsg", "%s %s", str4, str3);
                } else if (!"similar_paste_seq".equalsIgnoreCase(str4)) {
                    stringBuffer.append("<");
                    stringBuffer.append(str4);
                    stringBuffer.append(">");
                    stringBuffer.append(str3);
                    stringBuffer.append("</");
                    stringBuffer.append(str4);
                    stringBuffer.append(">");
                }
            }
            if (x8.K0(strAa)) {
                stringBuffer.append("</msgsource>");
                strAa = stringBuffer.toString();
            } else {
                strAa = strAa.replace("<msgsource>", "<msgsource>" + stringBuffer.toString());
            }
        }
        if (!x8.K0(strAa)) {
            i8Var.r3(strAa);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "NetSceneSendMsg:MsgSource:%s", i8Var.G);
        }
        int i18 = i17 & 4;
        if (i18 == 0 && (i17 & 8) == 0) {
            int i19 = i17 & 16;
            if (i19 != 0 || (i17 & 32) != 0) {
                int i26 = i19 != 0 ? 4 : 5;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "has paste similar change flag, %d", Integer.valueOf(i26));
                HashMap map = new HashMap();
                map.put(".msgsource.alnode.cf", String.valueOf(i26));
                if (obj instanceof HashMap) {
                    map.put(".msgsource.alnode.inlenlist", (String) ((HashMap) obj).get("similar_paste_seq"));
                }
                s9.M(i8Var, s9.E(map), false);
            }
        } else {
            int i27 = i18 != 0 ? 2 : 3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "has paste fully flag, %d", Integer.valueOf(i27));
            HashMap map2 = new HashMap();
            map2.put(".msgsource.alnode.cf", String.valueOf(i27));
            if (obj instanceof HashMap) {
                map2.put(".msgsource.alnode.inlenlist", (String) ((HashMap) obj).get("similar_paste_seq"));
            }
            s9.M(i8Var, s9.E(map2), false);
        }
        try {
            this.f216421f = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ma(i8Var, true);
        } catch (SQLiteException e16) {
            ql3.f.INSTANCE.idkeyStat(111L, 255L, 1L, false);
            if (!e16.toString().contains("UNIQUE constraint failed")) {
                throw e16;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "fallback to insert", null);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Hb();
            this.f216421f = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ma(i8Var, true);
        } catch (IllegalStateException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSendMsg", e17, "", new Object[0]);
        }
        if (this.f216421f == -1) {
            ql3.f.INSTANCE.idkeyStat(111L, 255L, 1L, false);
        } else if (((dx2.e) ((g3) bv4.n0.c(g3.class))).aa(str)) {
            g3 g3Var = (g3) bv4.n0.c(g3.class);
            String strS = nt0.w1.s();
            long j16 = this.f216421f;
            String strV0 = i8Var.V0();
            dx2.e eVar = (dx2.e) g3Var;
            eVar.getClass();
            eVar.fa(str, strS, str2, j16, kc.e(), strV0);
        }
        if (this.f216421f != -1) {
            z16 = true;
            r26 = 0;
        } else {
            r26 = 0;
            z16 = false;
        }
        nh5.a.g(r26, z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "new msg inserted to db , local id = " + this.f216421f, r26);
    }

    public final void K(String str) {
        int iDoScene = doScene(dispatcher(), this.f216419d);
        if (iDoScene == -2) {
            this.f216419d.onSceneEnd(0, 0, str, this);
        } else if (iDoScene < 0) {
            this.f216419d.onSceneEnd(3, -1, str, this);
        }
    }

    public final void L(int i16) {
        i8 i8Var = (i8) this.f216424i.get(i16);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSendMsg", "markMsgFailed for id:%d", Long.valueOf(i8Var.getMsgId()));
        M(i8Var);
    }

    public final void M(i8 i8Var) {
        i8Var.C1(5);
        ql3.f.INSTANCE.idkeyStat(111L, 30L, 1L, true);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
        Iterator it = ((ArrayList) f216418r).iterator();
        while (it.hasNext()) {
            g8 g8Var = (g8) it.next();
            i8Var.j();
            g8Var.getClass();
        }
    }

    public final void N(int i16) {
        List list = this.f216424i;
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "publishMsgSendFailEvent, sendingList is null", null);
            return;
        }
        LinkedList linkedList = (LinkedList) list;
        if (i16 >= linkedList.size() || i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "publishMsgSendFailEvent, index:%d, sendingList.size:%d", Integer.valueOf(i16), Integer.valueOf(linkedList.size()));
            return;
        }
        i8 i8Var = (i8) linkedList.get(i16);
        SendMsgFailEvent sendMsgFailEvent = new SendMsgFailEvent();
        sendMsgFailEvent.f52095g.f213711a = i8Var;
        sendMsgFailEvent.e();
        i8Var.getMsgId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.List] */
    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        ArrayList arrayListE7;
        this.f216419d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qm5();
        lVar.f66575b = new rm5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/newsendmsg";
        lVar.f66577d = 522;
        lVar.f66578e = 237;
        lVar.f66579f = 1000000237;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f216420e = oVarA;
        qm5 qm5Var = (qm5) oVarA.f66620a.f66594a;
        i8 i8Var = this.f216428p;
        if (i8Var == null) {
            arrayListE7 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().e7(this.f216423h);
        } else {
            if (i8Var.S0() != 5) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSendMsg", "msg:%d status:%d should not be resend !", Long.valueOf(this.f216428p.getMsgId()), Integer.valueOf(this.f216428p.S0()));
            }
            this.f216428p.C1(1);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().sb(this.f216421f, this.f216428p);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f216428p);
            this.f216428p = null;
            arrayListE7 = arrayList;
        }
        if (arrayListE7.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSendMsg", "no sending message", null);
            return -2;
        }
        List list = this.f216424i;
        LinkedList linkedList = (LinkedList) list;
        linkedList.clear();
        for (int i16 = 0; i16 < arrayListE7.size(); i16++) {
            i8 i8Var2 = (i8) arrayListE7.get(i16);
            if (i8Var2.J0() == 1) {
                pa4 pa4Var = new pa4();
                oh5 oh5Var = new oh5();
                oh5Var.f406577d = i8Var2.V0();
                oh5Var.f406578e = true;
                pa4Var.f407227d = oh5Var;
                pa4Var.f407230g = (int) (i8Var2.getCreateTime() / 1000);
                pa4Var.f407229f = i8Var2.getType();
                pa4Var.f407228e = i8Var2.j();
                pa4Var.f407231h = nt0.v1.a(nt0.w1.s(), i8Var2.getCreateTime()).hashCode();
                if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(i8Var2.V0())) {
                    pa4Var.f407233m = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().X(i8Var2.V0());
                }
                if (this.f216429q == null) {
                    this.f216429q = ((k1) ((w3) bv4.n0.c(w3.class))).f216362d;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "using message source assembler %s", this.f216429q);
                this.f216429q.d(pa4Var, i8Var2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "reqCmd.MsgSource:%s", pa4Var.f407232i);
                qm5Var.f408394e.add(pa4Var);
                qm5Var.f408393d = qm5Var.f408394e.size();
                linkedList.add(i8Var2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "Req MsgSource %s", pa4Var.f407232i);
            }
        }
        int iDispatch = dispatch(sVar, this.f216420e, this);
        if (iDispatch < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "mark all failed. do scene %d", Integer.valueOf(iDispatch));
            for (int i17 = 0; i17 < ((LinkedList) list).size(); i17++) {
                L(i17);
            }
        }
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 522;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        boolean z16;
        int i19;
        List list = this.f216424i;
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "mark all failed. onGYNetEnd. errType:%d errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(111L, i17 + 40, 1L, true);
            fVar.idkeyStat(111L, 253L, 1L, false);
            if (i18 == 413) {
                int iComputeSize = this.f216420e.f66620a.f66594a.computeSize();
                int i26 = this.f216423h / 2;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "send msgs req exceed max limit, size %s, sendMsgMaxNum %s, newSendMsgMaxNum %s", Integer.valueOf(iComputeSize), Integer.valueOf(this.f216423h), Integer.valueOf(i26));
                if (this.f216423h != 1) {
                    this.f216423h = i26;
                    K(str);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "one msg exceed?????", null);
                for (int i27 = 0; i27 < ((LinkedList) list).size(); i27++) {
                    L(i27);
                }
                this.f216419d.onSceneEnd(i17, i18, str, this);
                for (int i28 = 0; i28 < ((LinkedList) list).size(); i28++) {
                    N(i28);
                }
                return;
            }
            if (i17 == 3 || i17 == 9 || i17 == 7 || i17 == 8 || i17 == 1) {
                this.f216419d.onSceneEnd(i17, i18, str, this);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "Message delivery failed due to network reasons.", null);
                return;
            }
            for (int i29 = 0; i29 < ((LinkedList) list).size(); i29++) {
                L(i29);
            }
            this.f216419d.onSceneEnd(i17, i18, str, this);
            for (int i36 = 0; i36 < ((LinkedList) list).size(); i36++) {
                N(i36);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "send fail, continue send SENDING msg", null);
            K(str);
            return;
        }
        rm5 rm5Var = (rm5) this.f216420e.f66621b.f66604a;
        LinkedList linkedList4 = rm5Var.f409173e;
        ((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).ga(rm5Var.f409174f);
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList5 = (LinkedList) list;
        if (linkedList5.size() == linkedList4.size()) {
            int i37 = 0;
            while (true) {
                int size = linkedList4.size();
                List list2 = this.f216427o;
                if (i37 >= size) {
                    ArrayList arrayList2 = (ArrayList) list2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "summerdktext total  [%d]msgs sent successfully, [%d]msgs need verifypsw", Integer.valueOf(i37 - arrayList2.size()), Integer.valueOf(arrayList2.size()));
                    break;
                }
                qa4 qa4Var = (qa4) linkedList4.get(i37);
                if (qa4Var.f408159d != 0 || yy0.o1.K) {
                    linkedList = linkedList4;
                    linkedList2 = linkedList5;
                    ql3.f.INSTANCE.idkeyStat(111L, 252L, 1L, false);
                    int i38 = qa4Var.f408159d;
                    if (i38 == -49 || yy0.o1.K) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "summerdktext send msg failed: item ret code[%d], index[%d], testVerifyPsw[%b], retryVerifyCount[%d]", Integer.valueOf(i38), Integer.valueOf(i37), Boolean.valueOf(yy0.o1.K), Integer.valueOf(this.f216425m));
                        if (this.f216426n) {
                            linkedList3 = linkedList2;
                            ((ArrayList) list2).add((i8) linkedList3.get(i37));
                        } else {
                            linkedList3 = linkedList2;
                            int i39 = this.f216425m;
                            if (i39 < 0) {
                                L(i37);
                                this.f216419d.onSceneEnd(4, qa4Var.f408159d, str, this);
                                N(i37);
                                return;
                            } else {
                                this.f216426n = true;
                                this.f216425m = i39 - 1;
                                ((ArrayList) list2).add((i8) linkedList3.get(i37));
                                rg0.j1.e().j(new s0(this, str));
                            }
                        }
                        i37++;
                        linkedList5 = linkedList3;
                        linkedList4 = linkedList;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "send msg fail ret = %s MsgId=%s MsgSource=%s", Integer.valueOf(i38), Integer.valueOf(qa4Var.f408161f), qa4Var.f408167o);
                        L(i37);
                        this.f216419d.onSceneEnd(4, qa4Var.f408159d, str, this);
                        N(i37);
                    }
                } else {
                    long msgId = ((i8) linkedList5.get(i37)).getMsgId();
                    String strV0 = ((i8) linkedList5.get(i37)).V0();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "msg local id = " + msgId + ", SvrId = " + qa4Var.f408166n + " sent successfully!", null);
                    i8 i8VarCh = sn0.g0.ch(strV0, msgId);
                    i8VarCh.v1(qa4Var.f408166n);
                    s9.O(i8VarCh, qa4Var.f408167o, false);
                    if (10007 != yy0.o1.f440467q || (i19 = yy0.o1.f440468r) == 0) {
                        linkedList = linkedList4;
                        linkedList2 = linkedList5;
                    } else {
                        linkedList = linkedList4;
                        linkedList2 = linkedList5;
                        i8VarCh.v1(i19);
                        yy0.o1.f440468r = 0;
                    }
                    if (((i8VarCh.F & 512) > 0) && i8VarCh.getType() == 42) {
                        ((o90.e) ((s53.l0) bv4.n0.c(s53.l0.class))).getClass();
                        z16 = true;
                        com.tencent.mm.modelsimple.h1.O(i8VarCh, 21, 1);
                    } else {
                        z16 = true;
                    }
                    i8VarCh.C1(2);
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(msgId, i8VarCh, z16);
                    if (list == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "publishMsgSendSuccessEvent, sendingList is null", null);
                    } else {
                        LinkedList linkedList6 = (LinkedList) list;
                        if (i37 >= linkedList6.size() || i37 < 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "publishMsgSendSuccessEvent, index:%d, sendingList.size:%d", Integer.valueOf(i37), Integer.valueOf(linkedList6.size()));
                        } else {
                            i8 i8VarCh2 = sn0.g0.ch(((i8) linkedList6.get(i37)).V0(), ((i8) linkedList6.get(i37)).getMsgId());
                            SendMsgSuccessEvent sendMsgSuccessEvent = new SendMsgSuccessEvent();
                            sendMsgSuccessEvent.f52097g.f213874a = i8VarCh2;
                            sendMsgSuccessEvent.e();
                        }
                    }
                    arrayList.add(Integer.valueOf(i37));
                    if (1 == qa4Var.f408165m) {
                        ql3.f fVar2 = ql3.f.INSTANCE;
                        fVar2.q(11942, true, false, Long.valueOf(qa4Var.f408166n));
                        fVar2.q(11945, false, true, Long.valueOf(qa4Var.f408166n));
                        fVar2.q(11946, false, false, Long.valueOf(qa4Var.f408166n));
                        fVar2.idkeyStat(90L, 0L, 1L, false);
                        fVar2.idkeyStat(90L, 1L, 1L, true);
                    }
                }
                linkedList3 = linkedList2;
                i37++;
                linkedList5 = linkedList3;
                linkedList4 = linkedList;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "summerdktext send finish, continue send SENDING msg verifyingPsw[%b]", Boolean.valueOf(this.f216426n));
        if (this.f216426n) {
            this.f216419d.onSceneEnd(i17, i18, str, this);
        } else {
            K(str);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean securityLimitCountReach() {
        boolean zSecurityLimitCountReach = super.securityLimitCountReach();
        if (zSecurityLimitCountReach) {
            ql3.f.INSTANCE.idkeyStat(111L, 254L, 1L, false);
        }
        return zSecurityLimitCountReach;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return this.f216424i.size() > 0 ? com.tencent.mm.modelbase.p1.EOk : com.tencent.mm.modelbase.p1.EFailed;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }

    public t0(String str, String str2, int i16, int i17, long j16) {
        String str3;
        this.f216423h = 15;
        this.f216424i = new LinkedList();
        this.f216425m = 3;
        this.f216426n = false;
        this.f216427o = new ArrayList();
        this.f216428p = null;
        this.f216429q = null;
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            boolean z16 = x8.f182599a;
        }
        if (x8.K0(str)) {
            return;
        }
        i8 i8Var = new i8();
        i8Var.C1(1);
        i8Var.G1(str);
        i8Var.h1(g9.o(str));
        i8Var.p1(1);
        i8Var.g1(str2);
        i8Var.setType(i16);
        if (i17 == 1 && i16 == 42) {
            i8Var.t1(i8Var.F | 512);
        }
        String strAa = ((k1) ((w3) bv4.n0.c(w3.class))).aa(i8Var);
        if (!x8.K0(strAa)) {
            i8Var.r3(strAa);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "NetSceneSendMsg:MsgSource:%s", i8Var.G);
        }
        try {
            this.f216421f = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ma(i8Var, true);
            this.f216422g = str;
        } catch (SQLiteException e16) {
            ql3.f.INSTANCE.idkeyStat(111L, 255L, 1L, false);
            if (e16.toString().contains("UNIQUE constraint failed")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "fallback to insert", null);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Hb();
                this.f216421f = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ma(i8Var, true);
            } else {
                throw e16;
            }
        } catch (IllegalStateException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSendMsg", e17, "", new Object[0]);
        }
        if (this.f216421f == -1 || !((dx2.e) ((g3) bv4.n0.c(g3.class))).aa(str)) {
            str3 = "MicroMsg.NetSceneSendMsg";
        } else {
            g3 g3Var = (g3) bv4.n0.c(g3.class);
            String strS = nt0.w1.s();
            long j17 = this.f216421f;
            String strV0 = i8Var.V0();
            dx2.e eVar = (dx2.e) g3Var;
            eVar.getClass();
            str3 = "MicroMsg.NetSceneSendMsg";
            eVar.fa(str, strS, str2, j17, kc.e(), strV0);
        }
        nh5.a.g(null, this.f216421f != -1);
        com.tencent.mm.sdk.platformtools.m2.j(str3, "new msg inserted to db , local id = " + this.f216421f, null);
    }

    public t0(long j16, int i16, String str) {
        this.f216423h = 15;
        this.f216424i = new LinkedList();
        this.f216425m = 3;
        this.f216426n = false;
        this.f216427o = new ArrayList();
        this.f216428p = null;
        this.f216429q = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "resend msg , local id = " + j16, null);
        this.f216421f = j16;
        this.f216422g = str;
        i8 i8VarCh = sn0.g0.ch(str, j16);
        this.f216428p = i8VarCh;
        if (i8VarCh == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "resend msg , msg is null localid:%d", Long.valueOf(j16));
        }
    }

    public t0() {
        this.f216423h = 15;
        this.f216424i = new LinkedList();
        this.f216425m = 3;
        this.f216426n = false;
        this.f216427o = new ArrayList();
        this.f216428p = null;
        this.f216429q = null;
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "empty msg sender created", null);
    }
}
