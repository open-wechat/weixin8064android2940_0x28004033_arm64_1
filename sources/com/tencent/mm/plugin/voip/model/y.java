package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import nt0.g8;
import nt0.g9;
import nt0.s9;
import r53.q3;
import wq4.oh5;
import wq4.pa4;
import wq4.qa4;
import wq4.qm5;
import wq4.rm5;

/* loaded from: classes7.dex */
public class y extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: g, reason: collision with root package name */
    public static final List f166873g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public static final Set f166874h = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f166875d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f166876e;

    /* renamed from: f, reason: collision with root package name */
    public final List f166877f = new LinkedList();

    public y(String str, String str2, int i16, int i17) {
        boolean z16 = x8.f182599a;
        c4.b(true);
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
        long jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
        nh5.a.g(null, jKa != -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "new msg inserted to db , local id = " + jKa, null);
        if ((i17 & 4) != 0) {
            ((HashSet) f166874h).add(Long.valueOf(jKa));
        }
    }

    public final void K(int i16) {
        i8 i8Var = (i8) ((LinkedList) this.f166877f).get(i16);
        i8Var.C1(5);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
        Iterator it = ((ArrayList) f166873g).iterator();
        while (it.hasNext()) {
            g8 g8Var = (g8) it.next();
            i8Var.j();
            g8Var.getClass();
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f166875d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qm5();
        lVar.f66575b = new rm5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/newsendmsg";
        lVar.f66577d = 522;
        lVar.f66578e = 237;
        lVar.f66579f = 1000000237;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f166876e = oVarA;
        qm5 qm5Var = (qm5) oVarA.f66620a.f66594a;
        List listE7 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e7(Integer.MAX_VALUE);
        if (listE7.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "no sending message", null);
            return -2;
        }
        List list = this.f166877f;
        LinkedList linkedList = (LinkedList) list;
        linkedList.clear();
        for (int i16 = 0; i16 < listE7.size(); i16++) {
            i8 i8Var = (i8) listE7.get(i16);
            if (i8Var.J0() == 1) {
                pa4 pa4Var = new pa4();
                oh5 oh5Var = new oh5();
                oh5Var.f406577d = i8Var.V0();
                oh5Var.f406578e = true;
                pa4Var.f407227d = oh5Var;
                pa4Var.f407230g = (int) (i8Var.getCreateTime() / 1000);
                pa4Var.f407229f = i8Var.getType();
                pa4Var.f407228e = i8Var.j();
                pa4Var.f407231h = nt0.v1.a(nt0.w1.s(), i8Var.getCreateTime()).hashCode();
                pa4Var.f407232i = s9.f(null);
                if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(i8Var.V0())) {
                    pa4Var.f407233m = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().X(i8Var.V0());
                }
                qm5Var.f408394e.add(pa4Var);
                qm5Var.f408393d = qm5Var.f408394e.size();
                linkedList.add(i8Var);
            }
        }
        int iDispatch = dispatch(sVar, this.f166876e, this);
        if (iDispatch < 0) {
            for (int i17 = 0; i17 < ((LinkedList) list).size(); i17++) {
                K(i17);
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "onGYNetEnd errtype:" + i17 + " errcode:" + i18, null);
        rm5 rm5Var = (rm5) this.f166876e.f66621b.f66604a;
        if (rm5Var != null && (i17 == 4 || (i17 == 0 && i18 == 0))) {
            ((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).ga(rm5Var.f409174f);
        }
        List list = this.f166877f;
        if (i17 != 0 || i18 != 0) {
            for (int i19 = 0; i19 < ((LinkedList) list).size(); i19++) {
                K(i19);
            }
            this.f166875d.onSceneEnd(i17, i18, str, this);
            return;
        }
        LinkedList linkedList = rm5Var.f409173e;
        LinkedList linkedList2 = (LinkedList) list;
        if (linkedList2.size() == linkedList.size()) {
            int i26 = 0;
            while (i26 < linkedList.size()) {
                qa4 qa4Var = (qa4) linkedList.get(i26);
                if (qa4Var.f408159d != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendMsg", "send msg failed: item ret code=" + qa4Var.f408159d, null);
                    K(i26);
                    this.f166875d.onSceneEnd(4, qa4Var.f408159d, str, this);
                    return;
                }
                long msgId = ((i8) linkedList2.get(i26)).getMsgId();
                String strV0 = ((i8) linkedList2.get(i26)).V0();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "msg local id = " + msgId + ", SvrId = " + qa4Var.f408166n + " sent successfully!", null);
                i8 i8VarCh = sn0.g0.ch(strV0, msgId);
                i8VarCh.v1(qa4Var.f408166n);
                i8VarCh.C1(2);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(msgId, i8VarCh, true);
                i26++;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "total " + i26 + " msgs sent successfully", null);
        }
        int iDoScene = doScene(dispatcher(), this.f166875d);
        if (iDoScene == -2) {
            this.f166875d.onSceneEnd(0, 0, str, this);
        } else if (iDoScene < 0) {
            this.f166875d.onSceneEnd(3, -1, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return ((LinkedList) this.f166877f).size() > 0 ? com.tencent.mm.modelbase.p1.EOk : com.tencent.mm.modelbase.p1.EFailed;
    }
}
