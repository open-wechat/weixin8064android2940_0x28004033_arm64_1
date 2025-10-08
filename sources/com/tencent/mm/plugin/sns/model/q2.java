package com.tencent.mm.plugin.sns.model;

import android.os.Looper;
import com.tencent.mm.autogen.events.CheckSnsAutoPlayEvent;
import com.tencent.mm.autogen.events.SnsStarFeedOperateEvent;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import dl.vw;
import gl.sa;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fx5;
import wq4.hs6;
import wq4.lu5;
import wq4.mv5;
import wq4.nh5;
import wq4.nw5;
import wq4.ou5;
import wq4.sw5;
import wq4.tu5;
import wq4.tw5;
import wq4.uw5;
import wq4.vw5;
import wq4.ww5;
import wq4.xw5;

/* loaded from: classes4.dex */
public class q2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f154824d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f154825e;

    /* renamed from: f */
    public final int f154826f;

    /* renamed from: g */
    public final long f154827g;

    /* renamed from: h */
    public final int f154828h;

    /* renamed from: i */
    public final mv5 f154829i;

    /* renamed from: m */
    public final Object f154830m;

    /* renamed from: n */
    public final tw5 f154831n;

    /* renamed from: o */
    public int f154832o;

    public q2(long j16, tw5 tw5Var) {
        this.f154826f = -1;
        this.f154827g = 0L;
        this.f154828h = -1;
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f154827g = j16;
        this.f154826f = 15;
        this.f154831n = tw5Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ww5();
        lVar.f66575b = new xw5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsobjectop";
        lVar.f66577d = 218;
        lVar.f66578e = 104;
        lVar.f66579f = 1000000104;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154825e = oVarA;
        ww5 ww5Var = (ww5) oVarA.f66620a.f66594a;
        sw5 sw5Var = new sw5();
        sw5Var.f410251d = j16;
        sw5Var.f410252e = 15;
        SnsMethodCalculate.markStartTimeMs("debugPrintSnsObjectOpVisibility", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "debugPrintSnsObjectOpVisibility:\n OpType=%d\n GroupUserCount=%d\n GroupContactTagIdList=[%s]\n GroupContactTagIdListCount=%d\n BlackListCount=%d\n BlackContactTagIdList=[%s]\n BlackContactTagIdListCount=%d,", Integer.valueOf(tw5Var.f411129o), Integer.valueOf(tw5Var.f411125h), x8.u0(tw5Var.f411128n), Integer.valueOf(tw5Var.f411127m), Integer.valueOf(tw5Var.f411121d), x8.u0(tw5Var.f411124g), Integer.valueOf(tw5Var.f411123f));
        SnsMethodCalculate.markEndTimeMs("debugPrintSnsObjectOpVisibility", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        try {
            nh5 nh5Var = new nh5();
            nh5Var.d(tw5Var.toByteArray());
            sw5Var.f410253f = nh5Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsObjectOp", "opSwitch error " + e16.getMessage(), null);
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(sw5Var);
        ww5Var.f413795e = linkedList;
        ww5Var.f413794d = linkedList.size();
    }

    public final void K(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("clearSnsObjectExcludeBlackList", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        snsObject.BlackList.clear();
        snsObject.BlackListCount = 0;
        snsObject.BlackContactTagIdList.clear();
        snsObject.BlackContactTagIdListCount = 0;
        SnsMethodCalculate.markEndTimeMs("clearSnsObjectExcludeBlackList", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
    }

    public final void L(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("clearSnsObjectIncludeContactList", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        snsObject.GroupUser.clear();
        snsObject.GroupUserCount = 0;
        snsObject.GroupContactTagIdList.clear();
        snsObject.GroupContactTagIdListCount = 0;
        SnsMethodCalculate.markEndTimeMs("clearSnsObjectIncludeContactList", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
    }

    public long M() {
        SnsMethodCalculate.markStartTimeMs("getCommentId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        mv5 mv5Var = this.f154829i;
        if (mv5Var == null) {
            SnsMethodCalculate.markEndTimeMs("getCommentId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
            return 0L;
        }
        if (this.f154826f == 6) {
            long j16 = mv5Var.f405215r;
            SnsMethodCalculate.markEndTimeMs("getCommentId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
            return j16;
        }
        long j17 = mv5Var.f405210m;
        SnsMethodCalculate.markEndTimeMs("getCommentId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        return j17;
    }

    public int N() {
        SnsMethodCalculate.markStartTimeMs("getLoalId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        SnsMethodCalculate.markEndTimeMs("getLoalId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        return this.f154828h;
    }

    public int O() {
        SnsMethodCalculate.markStartTimeMs("getOpType", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        SnsMethodCalculate.markEndTimeMs("getOpType", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        return this.f154826f;
    }

    public long P() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        return this.f154827g;
    }

    public final void Q(Long l16) {
        SnsMethodCalculate.markStartTimeMs("resetLikeFlag", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        try {
            SnsInfo snsInfoE1 = l4.ic().e1(l16.longValue());
            if (snsInfoE1 != null) {
                boolean z16 = true;
                snsInfoE1.setLikeFlag(1);
                SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(snsInfoE1.field_attrBuf);
                String strS = nt0.w1.s();
                Iterator<mv5> it = snsObject.LikeUserList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    } else if (it.next().f405204d.equals(strS)) {
                        break;
                    }
                }
                if (!z16) {
                    mv5 mv5Var = new mv5();
                    mv5Var.f405204d = strS;
                    snsObject.LikeUserList.add(mv5Var);
                    snsObject.LikeCount = snsObject.LikeUserList.size();
                    snsInfoE1.field_attrBuf = snsObject.toByteArray();
                }
                com.tencent.mm.plugin.sns.storage.g1.c(snsInfoE1);
            }
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("resetLikeFlag", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        this.f154824d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "doScene: ", null);
        int iDispatch = dispatch(sVar, this.f154825e, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        return 218;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        androidx.lifecycle.c1 c1VarA;
        androidx.lifecycle.c1 c1VarA2;
        androidx.lifecycle.c1 c1VarA3;
        int i19;
        androidx.lifecycle.c1 c1VarA4;
        androidx.lifecycle.c1 c1VarA5;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        mv5 mv5Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        if (i17 != 0 || i18 != 0) {
            this.f154832o = (int) x8.i1();
            if (i17 == 4) {
                int i26 = this.f154826f;
                if (i26 == 1) {
                    l4.Hb().y(this.f154827g);
                } else if (i26 == 5) {
                    l4.Hb().k(this.f154827g, 20, this.f154832o, null);
                    l4.Hb().z(this.f154827g);
                    Q(Long.valueOf(this.f154827g));
                } else if (i26 == 7) {
                    l4.Hb().k(this.f154827g, 21, this.f154832o, null);
                    l4.Hb().z(this.f154827g);
                    Q(Long.valueOf(this.f154827g));
                }
            }
            this.f154824d.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
            return;
        }
        switch (this.f154826f) {
            case 1:
                l4.Hb().y(this.f154827g);
                l4.ic().delete(this.f154827g);
                xw5 xw5Var = (xw5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
                if (xw5Var.f414702f == 1) {
                    l4.hc().D2(l4.lb(), xw5Var.f414704h);
                }
                cy3.e eVar = cy3.e.f206849a;
                long j16 = this.f154827g;
                SnsMethodCalculate.markStartTimeMs("deleteStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
                if (qy3.b.f340926a.c()) {
                    ht4.i0 i0VarF = eVar.f();
                    lt4.i0 i0Var = sa.f252494y;
                    i0Var.getClass();
                    lt4.h0 h0VarI = sa.A.i(Long.valueOf(j16));
                    if (i0Var instanceof lt4.v) {
                        throw new IllegalArgumentException("Not support multi table delete");
                    }
                    String table = i0Var.c();
                    lt4.e eVar2 = (lt4.e) h0VarI;
                    String strC = eVar2.c();
                    String[] strArrE = eVar2.e();
                    kotlin.jvm.internal.o.g(table, "table");
                    int iDelete = i0VarF.delete(table, strC, strArrE);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarSnsInfoStorage", "deleteStarSnsInfo >>  " + j16 + " result: " + iDelete, null);
                    if (iDelete > 0) {
                        SnsStarFeedOperateEvent snsStarFeedOperateEvent = new SnsStarFeedOperateEvent();
                        String strJ = com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", j16);
                        vw vwVar = snsStarFeedOperateEvent.f52181g;
                        vwVar.f214412b = strJ;
                        vwVar.f214411a = 3;
                        vwVar.f214413c = nt0.w1.s();
                        snsStarFeedOperateEvent.e();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("deleteStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
                break;
            case 2:
                SnsInfo snsInfoE1 = l4.ic().e1(this.f154827g);
                if (snsInfoE1 != null) {
                    snsInfoE1.setPravited(1);
                    snsInfoE1.setLocalPrivate();
                    SnsObject snsObjectF = s5.f(snsInfoE1);
                    snsObjectF.ExtFlag &= -1543;
                    K(snsObjectF);
                    L(snsObjectF);
                    try {
                        snsInfoE1.field_attrBuf = snsObjectF.toByteArray();
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e16, "", new Object[0]);
                    }
                    l4.ic().G4(this.f154827g, snsInfoE1);
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    pz3.f fVar = (pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class);
                    long j17 = this.f154827g;
                    kt4.b bVar = kt4.b.f294019b;
                    fVar.W3(j17, kt4.b.f294021d);
                    break;
                }
                break;
            case 3:
                SnsInfo snsInfoE12 = l4.ic().e1(this.f154827g);
                if (snsInfoE12 != null) {
                    snsInfoE12.setPravited(0);
                    snsInfoE12.unLocalPrivate();
                    snsInfoE12.setExtFlag();
                    l4.ic().G4(this.f154827g, snsInfoE12);
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA2 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    pz3.f fVar2 = (pz3.f) ((pz3.g) c1VarA2).C3(pz3.f.class);
                    long j18 = this.f154827g;
                    kt4.b bVar2 = kt4.b.f294019b;
                    fVar2.W3(j18, kt4.b.f294021d);
                    break;
                }
                break;
            case 4:
                SnsInfo snsInfoE13 = l4.ic().e1(this.f154827g);
                if (snsInfoE13 != null) {
                    try {
                        SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(snsInfoE13.field_attrBuf);
                        Iterator<mv5> it = snsObject.CommentUserList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                mv5 next = it.next();
                                mv5 mv5Var2 = this.f154829i;
                                if (mv5Var2 != null && next.f405210m == mv5Var2.f405210m) {
                                    mv5Var = next;
                                }
                            }
                        }
                        if (mv5Var != null) {
                            snsObject.CommentUserList.remove(mv5Var);
                        }
                        snsInfoE13.setAttrBuf(snsObject.toByteArray());
                        l4.ic().s4(snsInfoE13);
                        synchronized (ug0.k.f372755i) {
                            rg0.j1.b().c();
                            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                            }
                            c1VarA3 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                        }
                        pz3.f fVar3 = (pz3.f) ((pz3.g) c1VarA3).C3(pz3.f.class);
                        long j19 = this.f154827g;
                        kt4.b bVar3 = kt4.b.f294019b;
                        fVar3.W3(j19, kt4.b.f294021d);
                        l4.Qb().G0(snsInfoE13.field_snsId, r0.f405210m, this.f154829i.f405207g);
                        break;
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e17, "", new Object[0]);
                        break;
                    }
                }
                break;
            case 5:
                l4.Hb().z(this.f154827g);
                break;
            case 6:
                AdSnsInfo adSnsInfoX0 = l4.Ba().x0(this.f154827g);
                if (adSnsInfoX0 != null) {
                    try {
                        SnsObject snsObject2 = (SnsObject) new SnsObject().parseFrom(adSnsInfoX0.field_attrBuf);
                        Iterator<mv5> it5 = snsObject2.CommentUserList.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                mv5 next2 = it5.next();
                                mv5 mv5Var3 = this.f154829i;
                                if (mv5Var3 != null && next2.f405215r == mv5Var3.f405215r) {
                                    mv5Var = next2;
                                }
                            }
                        }
                        if (mv5Var != null) {
                            snsObject2.CommentUserList.remove(mv5Var);
                        }
                        adSnsInfoX0.setAttrBuf(snsObject2.toByteArray());
                        l4.Ba().replace(adSnsInfoX0);
                        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = l4.Qb();
                        long j26 = adSnsInfoX0.field_snsId;
                        mv5 mv5Var4 = this.f154829i;
                        r1VarQb.G0(j26, mv5Var4.f405215r, mv5Var4.f405207g);
                        break;
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e18, "", new Object[0]);
                        break;
                    }
                }
                break;
            case 7:
                l4.Hb().z(this.f154827g);
                break;
            case 8:
                Object obj = this.f154830m;
                com.tencent.mm.plugin.sns.storage.c cVar = obj != null && (obj instanceof com.tencent.mm.plugin.sns.storage.c) ? (com.tencent.mm.plugin.sns.storage.c) obj : null;
                if (cVar != null && (i19 = cVar.f156231e) > 0) {
                    if (i19 != 1 || ((Integer) cVar.f156232f.get(0)).intValue() != 101) {
                        bv3.n.c(this.f154827g);
                        mt3.u1.b(22, 1, 103);
                        new CheckSnsAutoPlayEvent().e();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "onGYNetEnd, reasonIdCount = " + cVar.f156231e, null);
                    break;
                } else if (obj == null || !(obj instanceof com.tencent.mm.plugin.sns.storage.c) || ((com.tencent.mm.plugin.sns.storage.c) obj).f156230d != 101) {
                    bv3.n.c(this.f154827g);
                    mt3.u1.b(22, 1, 103);
                    new CheckSnsAutoPlayEvent().e();
                    break;
                }
                break;
            case 9:
                SnsInfo snsInfoE14 = l4.ic().e1(this.f154827g);
                if (snsInfoE14 != null) {
                    snsInfoE14.removeSourceFlag(2);
                    l4.ic().G4(this.f154827g, snsInfoE14);
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA4 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    pz3.f fVar4 = (pz3.f) ((pz3.g) c1VarA4).C3(pz3.f.class);
                    long j27 = this.f154827g;
                    kt4.b bVar4 = kt4.b.f294019b;
                    fVar4.W3(j27, kt4.b.f294022e);
                    break;
                }
                break;
            case 11:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "scene end switch 0", null);
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEWYEAR_2016_HONGBAO_SNS_CTRLLUCKYOPEN_BOOLEAN_SYNC, Boolean.TRUE);
                rg0.j1.i();
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_NEWYEAR_2016_HONGBAO_SNS_CTRLLUCKYCOUNT_INT_SYNC;
                int iIntValue = ((Integer) r2VarD.m(y2Var, 0)).intValue();
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Integer.valueOf(iIntValue + 1));
                rg0.j1.i();
                com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_NEWYEAR_2016_HONGBAO_SNS_CTRLLUCKYCOUNT2_INT_SYNC;
                int iIntValue2 = ((Integer) r2VarD2.m(y2Var2, 0)).intValue() + 1;
                int i27 = (iIntValue2 * 2) + j61.b1.CTRL_INDEX;
                if (i27 >= 216) {
                    i27 = 216;
                }
                if (i27 >= 200) {
                    uw3.b.a(i27);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "opcount open " + i27 + " " + iIntValue2, null);
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var2, Integer.valueOf(iIntValue2));
                break;
            case 12:
                Object obj2 = this.f154830m;
                if (obj2 != null && (obj2 instanceof nw5)) {
                    boolean z16 = ((nw5) obj2).f406099d == 1;
                    l4.Qb().M1(this.f154827g, z16);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "remind  update [snsId:%d] ->isSilence: %b", Long.valueOf(this.f154827g), Boolean.valueOf(z16));
                    break;
                }
                break;
            case 15:
                SnsInfo snsInfoE15 = l4.ic().e1(this.f154827g);
                if (snsInfoE15 != null && this.f154831n != null) {
                    SnsObject snsObjectF2 = s5.f(snsInfoE15);
                    tw5 tw5Var = this.f154831n;
                    int i28 = tw5Var.f411129o;
                    if (i28 == 3 && (tw5Var.f411125h > 0 || tw5Var.f411127m > 0)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "[onGYNetEnd] CHANGE_VISIBILITY -> INCLUDE", null);
                        tw5 tw5Var2 = this.f154831n;
                        int i29 = tw5Var2.f411125h;
                        if (i29 > 0) {
                            snsObjectF2.ExtFlag = 4 | snsObjectF2.ExtFlag;
                        }
                        int i36 = tw5Var2.f411127m;
                        if (i36 > 0) {
                            snsObjectF2.ExtFlag |= 512;
                        }
                        snsObjectF2.GroupUser = tw5Var2.f411126i;
                        snsObjectF2.GroupUserCount = i29;
                        snsObjectF2.GroupContactTagIdList = tw5Var2.f411128n;
                        snsObjectF2.GroupContactTagIdListCount = i36;
                        K(snsObjectF2);
                        snsInfoE15.setPravited(0);
                        snsInfoE15.unLocalPrivate();
                    } else if (i28 == 4 && (tw5Var.f411121d > 0 || tw5Var.f411123f > 0)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "[onGYNetEnd] CHANGE_VISIBILITY -> EXCLUDE", null);
                        tw5 tw5Var3 = this.f154831n;
                        int i37 = tw5Var3.f411121d;
                        if (i37 > 0) {
                            snsObjectF2.ExtFlag |= 2;
                        }
                        int i38 = tw5Var3.f411123f;
                        if (i38 > 0) {
                            snsObjectF2.ExtFlag |= 1024;
                        }
                        snsObjectF2.BlackList = tw5Var3.f411122e;
                        snsObjectF2.BlackListCount = i37;
                        snsObjectF2.BlackContactTagIdList = tw5Var3.f411124g;
                        snsObjectF2.BlackContactTagIdListCount = i38;
                        L(snsObjectF2);
                        snsInfoE15.setPravited(0);
                        snsInfoE15.unLocalPrivate();
                    } else if (i28 == 1 || i28 == 2) {
                        if (i28 == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "[onGYNetEnd] CHANGE_VISIBILITY -> PUBLIC", null);
                            snsInfoE15.setPravited(0);
                            snsInfoE15.unLocalPrivate();
                            snsInfoE15.setExtFlag();
                        }
                        if (this.f154831n.f411129o == 2) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "[onGYNetEnd] CHANGE_VISIBILITY -> PRIVATE", null);
                            snsInfoE15.setPravited(1);
                            snsInfoE15.setLocalPrivate();
                        }
                        snsObjectF2.ExtFlag &= -1543;
                        K(snsObjectF2);
                        L(snsObjectF2);
                    }
                    try {
                        snsInfoE15.field_attrBuf = snsObjectF2.toByteArray();
                    } catch (IOException e19) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e19, "", new Object[0]);
                    }
                    l4.ic().G4(this.f154827g, snsInfoE15);
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA5 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    pz3.f fVar5 = (pz3.f) ((pz3.g) c1VarA5).C3(pz3.f.class);
                    long j28 = this.f154827g;
                    kt4.b bVar5 = kt4.b.f294019b;
                    fVar5.W3(j28, kt4.b.f294021d);
                    break;
                }
                break;
        }
        l4.Hb().g();
        this.f154824d.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
    }

    public q2(long j16, int i16) {
        this(j16, i16, (mv5) null, (Object) null);
    }

    public q2(long j16, int i16, Object obj) {
        this(j16, i16, (mv5) null, obj);
    }

    public q2(long j16, int i16, mv5 mv5Var) {
        this(j16, i16, mv5Var, (Object) null);
    }

    public q2(long j16, int i16, mv5 mv5Var, Object obj) {
        SnsInfo snsInfo;
        String str;
        String str2;
        ww5 ww5Var;
        String string;
        int i17;
        String strD;
        this.f154826f = -1;
        this.f154827g = 0L;
        this.f154828h = -1;
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f154829i = mv5Var;
        this.f154826f = i16;
        this.f154827g = j16;
        this.f154830m = obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "snsId : " + j16 + "  op : " + i16, null);
        if (mv5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", mv5Var.f405210m + " " + mv5Var.f405215r, null);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ww5();
        lVar.f66575b = new xw5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsobjectop";
        lVar.f66577d = 218;
        lVar.f66578e = 104;
        lVar.f66579f = 1000000104;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154825e = oVarA;
        ww5 ww5Var2 = (ww5) oVarA.f66620a.f66594a;
        SnsInfo snsInfoE1 = l4.ic().e1(j16);
        if (snsInfoE1 != null) {
            this.f154828h = snsInfoE1.localid;
        }
        SnsMethodCalculate.markStartTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        SnsMethodCalculate.markStartTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        sw5 sw5Var = new sw5();
        sw5Var.f410253f = new nh5();
        sw5Var.f410251d = j16;
        sw5Var.f410252e = i16;
        SnsMethodCalculate.markEndTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        StringBuilder sb6 = new StringBuilder("getSnsObjectOp ");
        sb6.append(i16);
        sb6.append(" ");
        sb6.append(obj == null ? "" : obj.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", sb6.toString(), null);
        if (i16 == 8 || i16 == 10 || i16 == 7 || i16 == 8 || i16 == 6) {
            AdSnsInfo adSnsInfoX0 = l4.Ba().x0(j16);
            SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0 != null ? adSnsInfoX0.convertToSnsInfo() : null;
            if (snsInfoConvertToSnsInfo == null || !snsInfoConvertToSnsInfo.isAd()) {
                snsInfo = snsInfoConvertToSnsInfo;
                str = "";
            } else {
                ADInfo adInfo = snsInfoConvertToSnsInfo.getAdInfo();
                str = adInfo == null ? "" : adInfo.uxInfo;
                snsInfo = snsInfoConvertToSnsInfo;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "aduxinfo " + str, null);
            }
            if (i16 == 7) {
                nr3.z2 z2Var = nr3.z2.f313937a;
                String strJ = com.tencent.mm.plugin.sns.storage.r2.j("ad_table_", j16);
                str2 = str;
                SnsMethodCalculate.markStartTimeMs("onAdUnlikeResponse", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
                ww5Var = ww5Var2;
                com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", "onAdUnlikeResponse() called with: snsId = " + strJ, null);
                ((kotlinx.coroutines.flow.p2) nr3.z2.f313949m).e(strJ);
                SnsMethodCalculate.markEndTimeMs("onAdUnlikeResponse", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            } else {
                str2 = str;
                ww5Var = ww5Var2;
            }
            string = str2;
        } else {
            string = "";
            ww5Var = ww5Var2;
            snsInfo = null;
        }
        if (i16 == 6) {
            if (mv5Var != null && (mv5Var.f405210m != 0 || mv5Var.f405215r != 0)) {
                tu5 tu5Var = new tu5();
                tu5Var.f411071d = mv5Var.f405215r;
                boolean z16 = x8.f182599a;
                tu5Var.f411072e = yy0.j1.i(string == null ? "" : string);
                try {
                    byte[] byteArray = tu5Var.toByteArray();
                    nh5 nh5Var = new nh5();
                    nh5Var.d(byteArray);
                    sw5Var.f410253f = nh5Var;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e16, "", new Object[0]);
                }
                SnsMethodCalculate.markEndTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
            } else {
                SnsMethodCalculate.markEndTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
            }
        } else {
            if (i16 == 7) {
                lu5 lu5Var = new lu5();
                boolean z17 = x8.f182599a;
                lu5Var.f404417d = yy0.j1.i(string == null ? "" : string);
                try {
                    byte[] byteArray2 = lu5Var.toByteArray();
                    nh5 nh5Var2 = new nh5();
                    nh5Var2.d(byteArray2);
                    sw5Var.f410253f = nh5Var2;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e17, "", new Object[0]);
                }
            } else if (i16 == 8) {
                boolean z18 = obj != null && (obj instanceof com.tencent.mm.plugin.sns.storage.c);
                if (z18) {
                    com.tencent.mm.plugin.sns.storage.c cVar = (com.tencent.mm.plugin.sns.storage.c) obj;
                    boolean z19 = x8.f182599a;
                    string = string == null ? "" : string;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(string);
                    sb7.append("&" + cVar.f156233g + "|" + cVar.f156234h);
                    string = sb7.toString();
                }
                ou5 ou5Var = new ou5();
                boolean z26 = x8.f182599a;
                ou5Var.f406815d = yy0.j1.i(string == null ? "" : string);
                if (snsInfo != null) {
                    ou5Var.f406816e = snsInfo.getAdRecSrc();
                    String snsId = snsInfo.getSnsId();
                    SnsMethodCalculate.markStartTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
                    SnsInfo snsInfoG1 = l4.ic().g1(snsId);
                    if (snsInfoG1 != null) {
                        strD = mt3.p0.d(snsInfoG1.getTimeLine());
                        SnsMethodCalculate.markEndTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
                        strD = "";
                    }
                    ou5Var.f406817f = yy0.j1.i(strD == null ? "" : strD);
                }
                com.tencent.mm.plugin.sns.storage.c cVar2 = z18 ? (com.tencent.mm.plugin.sns.storage.c) obj : null;
                if (cVar2 != null && (i17 = cVar2.f156231e) > 0) {
                    ou5Var.f406819h = i17;
                    LinkedList linkedList = ou5Var.f406820i;
                    LinkedList linkedList2 = cVar2.f156232f;
                    if (linkedList != null) {
                        linkedList.addAll(linkedList2);
                    }
                    if (cVar2.f156231e != 1 || ((Integer) linkedList2.get(0)).intValue() != 101) {
                        bv3.n.c(j16);
                        mt3.u1.b(22, 1, 102);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "getSnsObjectOp, reasonIdCount = " + cVar2.f156231e, null);
                } else if (z18 && ((com.tencent.mm.plugin.sns.storage.c) obj).f156230d == 101) {
                    ou5Var.f406818g = 101;
                } else {
                    bv3.n.c(j16);
                    mt3.u1.b(22, 1, 102);
                    if (z18) {
                        ou5Var.f406818g = ((com.tencent.mm.plugin.sns.storage.c) obj).f156230d;
                    }
                }
                try {
                    byte[] byteArray3 = ou5Var.toByteArray();
                    nh5 nh5Var3 = new nh5();
                    nh5Var3.d(byteArray3);
                    sw5Var.f410253f = nh5Var3;
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e18, "", new Object[0]);
                }
            } else if (i16 == 4) {
                if (mv5Var != null && (mv5Var.f405210m != 0 || mv5Var.f405215r != 0)) {
                    uw5 uw5Var = new uw5();
                    uw5Var.f412044d = mv5Var.f405210m;
                    try {
                        byte[] byteArray4 = uw5Var.toByteArray();
                        nh5 nh5Var4 = new nh5();
                        nh5Var4.d(byteArray4);
                        sw5Var.f410253f = nh5Var4;
                    } catch (Exception e19) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e19, "", new Object[0]);
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
                }
            } else if (i16 == 10) {
                fx5 fx5Var = new fx5();
                if (obj instanceof com.tencent.mm.protobuf.g) {
                    com.tencent.mm.protobuf.g gVar = (com.tencent.mm.protobuf.g) obj;
                    fx5Var.f399491d = yy0.j1.a(gVar.f181696a);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "NetSceneSnsObjectOpticket " + gVar.f181696a.length, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsObjectOp", "error ticket", null);
                }
                try {
                    byte[] byteArray5 = fx5Var.toByteArray();
                    nh5 nh5Var5 = new nh5();
                    nh5Var5.d(byteArray5);
                    sw5Var.f410253f = nh5Var5;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "opFree " + byteArray5.length, null);
                } catch (Exception e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsObjectOp", "error ticket " + e26.getMessage(), null);
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e26, "", new Object[0]);
                }
            } else if (i16 == 12) {
                if (obj instanceof nw5) {
                    nw5 nw5Var = (nw5) obj;
                    try {
                        sw5Var.f410253f = yy0.j1.a(nw5Var.toByteArray());
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "snsMetionBlockOp, switch:%d " + nw5Var.f406099d, null);
                    } catch (Exception e27) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsObjectOp", "error snsMetionBlockOp " + e27.getMessage(), null);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsObjectOp", "error snsMetionBlockOp", null);
                }
            }
            SnsMethodCalculate.markEndTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        }
        LinkedList linkedList3 = new LinkedList();
        linkedList3.add(sw5Var);
        ww5 ww5Var3 = ww5Var;
        ww5Var3.f413795e = linkedList3;
        ww5Var3.f413794d = linkedList3.size();
        if (i16 == 1) {
            try {
                hs6 hs6Var = new hs6();
                nh5 nh5Var6 = new nh5();
                nh5Var6.d(xc3.r.INSTANCE.l());
                hs6Var.f401007f = nh5Var6;
                nh5 nh5Var7 = new nh5();
                nh5Var7.d(hs6Var.toByteArray());
                ww5Var3.f413796f = nh5Var7;
            } catch (Throwable unused) {
            }
        }
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.NetSceneSnsObjectOp", "snsId:" + j16 + " type:" + i16, new Object[0]);
    }

    public q2(long j16, int i16, int i17, String str) {
        this.f154826f = -1;
        this.f154827g = 0L;
        this.f154828h = -1;
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f154829i = null;
        this.f154826f = 9;
        this.f154827g = j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectOp", "snsId : " + j16 + "  op : 9", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ww5();
        lVar.f66575b = new xw5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsobjectop";
        lVar.f66577d = 218;
        lVar.f66578e = 104;
        lVar.f66579f = 1000000104;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154825e = oVarA;
        ww5 ww5Var = (ww5) oVarA.f66620a.f66594a;
        SnsInfo snsInfoE1 = l4.ic().e1(j16);
        if (snsInfoE1 != null) {
            this.f154828h = snsInfoE1.localid;
        }
        SnsMethodCalculate.markStartTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        sw5 sw5Var = new sw5();
        sw5Var.f410253f = new nh5();
        sw5Var.f410251d = j16;
        sw5Var.f410252e = 9;
        SnsMethodCalculate.markEndTimeMs("getSnsObjectOp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
        vw5 vw5Var = new vw5();
        vw5Var.f412931f = i16;
        vw5Var.f412929d = i17;
        vw5Var.f412930e = yy0.j1.i(str);
        try {
            byte[] byteArray = vw5Var.toByteArray();
            nh5 nh5Var = new nh5();
            nh5Var.d(byteArray);
            sw5Var.f410253f = nh5Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectOp", e16, "", new Object[0]);
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(sw5Var);
        ww5Var.f413795e = linkedList;
        ww5Var.f413794d = linkedList.size();
    }
}
