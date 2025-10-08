package i72;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import java.util.List;
import md2.k4;
import qb2.h4;
import tw4.u7;
import wq4.dg1;
import wq4.l52;
import wq4.v61;
import y62.cw;
import zd2.d4;

/* loaded from: classes3.dex */
public final class u1 extends d72.b implements h72.c {

    /* renamed from: m */
    public oh5.l f267957m;

    /* renamed from: n */
    public kotlinx.coroutines.q2 f267958n;

    /* renamed from: o */
    public final oh5.g f267959o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f267959o = oh5.h.a(new g1(this));
    }

    public static final boolean N3(u1 u1Var) {
        sa saVar;
        List list = ((d4) u1Var.business(d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
        if (!ah0.v.E(list)) {
            return true;
        }
        if (((d4) u1Var.business(d4.class)).Y != null && (saVar = (sa) u1Var.E3(sa.class)) != null) {
            saVar.A1();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "[BattleTemplateInfo] checkAnchorPkMicing skip. anchorPkMicUserList is empty, curBattle = " + ((d4) u1Var.business(d4.class)).Y, null);
        return false;
    }

    public static final void O3(u1 u1Var, String str, dg1 dg1Var, l52 l52Var) {
        u1Var.getClass();
        if (l52Var != null) {
            StringBuilder sb6 = new StringBuilder("dumpTempInfo source: ");
            sb6.append(str);
            sb6.append(" seq: ");
            sb6.append(l52Var.getInteger(3));
            sb6.append(" svTime: ");
            sb6.append(l52Var.getLong(4));
            sb6.append(" battleId: ");
            sb6.append(dg1Var.getString(0));
            sb6.append(" lastId: ");
            h4 h4Var = ((d4) u1Var.business(d4.class)).Y;
            sb6.append(h4Var != null ? h4Var.f334434a : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", sb6.toString(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(i72.u1 r19, qb2.m r20, int r21, boolean r22, di5.l r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.u1.P3(i72.u1, qb2.m, int, boolean, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Q3(i72.u1 r30, zd2.d4 r31, wq4.dg1 r32, oh5.l r33) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.u1.Q3(i72.u1, zd2.d4, wq4.dg1, oh5.l):void");
    }

    public static final void R3(u1 u1Var, String str) {
        h4 h4Var = ((d4) u1Var.business(d4.class)).Y;
        StringBuilder sb6 = new StringBuilder("recoverToNormalMode: ");
        sb6.append(str);
        sb6.append(" finishPublicityJob: ");
        kotlinx.coroutines.q2 q2Var = u1Var.f267958n;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        sb6.append(" curBattle: ");
        sb6.append(h4Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", sb6.toString(), null);
        if (h4Var == null) {
            return;
        }
        ah0.v.V(new t1(u1Var, str));
    }

    public static void T3(u1 u1Var, di5.l lVar, int i16, Object obj) {
        di5.l lVar2 = (i16 & 1) != 0 ? null : lVar;
        h4 h4Var = ((d4) u1Var.business(d4.class)).Y;
        xd2.c cVar = ((d4) u1Var.business(d4.class)).V;
        if (((h4Var == null || cVar == null) ? null : ld2.u.d(u1Var, null, null, new x0(h4Var, cVar, u1Var, lVar2, null), 3, null)) == null) {
            u7.g(u1Var.B3(), u1Var.B3().getResources().getString(R.string.d6k));
            sa saVar = (sa) u1Var.E3(sa.class);
            if (saVar != null) {
                saVar.x1();
            }
            q7 q7Var = (q7) u1Var.E3(q7.class);
            if (q7Var != null) {
                q7Var.G1(2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorNewAcceptBattle fail, curBattle: " + ((d4) u1Var.business(d4.class)).Y + " curAnchorMicPkData: " + ((d4) u1Var.business(d4.class)).V, null);
        }
    }

    public static /* synthetic */ void V3(u1 u1Var, boolean z16, di5.l lVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        u1Var.U3(z16, lVar);
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        dg1 dg1Var;
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        oh5.l lVar = this.f267957m;
        if (lVar == null || (dg1Var = (dg1) lVar.f319907d) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "onMicInfoChanged onBattleStart use tempBattleInfoPair, state: " + dg1Var.getInteger(2), null);
        if (dg1Var.getInteger(2) == 10) {
            b4((d4) business(d4.class), dg1Var, lVar);
        }
    }

    public final void S3(qb2.m battleData, di5.l lVar) {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        xd2.c cVar = ((d4) business(d4.class)).V;
        if (cVar != null) {
            ((zd2.p2) business(zd2.p2.class)).f443991u = battleData;
            if (ld2.u.d(this, null, null, new u0(battleData, cVar, this, lVar, null), 3, null) != null) {
                return;
            }
        }
        u7.g(B3(), B3().getResources().getString(R.string.d6m));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorNewApplyBattle fail , pk data is null", null);
    }

    public final void U3(boolean z16, di5.l lVar) {
        h4 h4Var = ((d4) business(d4.class)).Y;
        xd2.c cVar = ((d4) business(d4.class)).V;
        if (((h4Var == null || cVar == null) ? null : ld2.u.d(this, null, null, new a1(h4Var, cVar, this, z16, lVar, null), 3, null)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorNewCloseBattle fail, curBattle: " + ((d4) business(d4.class)).Y + " curAnchorMicPkData: " + ((d4) business(d4.class)).V, null);
        }
    }

    public final void W3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "cancelPublicityJob: " + str + " finishPublicityJob: " + this.f267958n, null);
        kotlinx.coroutines.q2 q2Var = this.f267958n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f267958n = null;
    }

    public final void X3(h4 h4Var, String source) {
        ei0.v0 v0VarD3;
        kotlin.jvm.internal.o.g(source, "source");
        if (h4Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "checkOnMicModeSelectChanged battleScope: " + h4Var.f334446m + " source: " + source, null);
        if (k4.f304092a.B1() && (v0VarD3 = D3()) != null) {
            int i16 = h4Var.f334446m;
            boolean z16 = false;
            if (i16 == 0) {
                int i17 = h4Var.f334448o == 1 ? 8 : 1;
                ki0.c0 c0VarS = v0VarD3.S();
                if (c0VarS != null && c0VarS.f289599r == i17) {
                    z16 = true;
                }
                if (z16) {
                    return;
                }
                v0VarD3.f0(i17, "");
                return;
            }
            if (i16 != 3) {
                return;
            }
            ki0.c0 c0VarS2 = v0VarD3.S();
            if (c0VarS2 != null && c0VarS2.f289599r == 7) {
                z16 = true;
            }
            if (z16) {
                return;
            }
            v0VarD3.f0(7, "");
        }
    }

    public final void Y3() {
        ei0.v0 v0VarD3;
        h4 h4Var;
        if (!k4.f304092a.B1() || (v0VarD3 = D3()) == null || (h4Var = ((d4) business(d4.class)).Y) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "checkResetToNormalMode battleData: " + h4Var, null);
        if (h4Var.f334446m == 0) {
            ki0.c0 c0VarS = v0VarD3.S();
            boolean z16 = false;
            if (c0VarS != null && c0VarS.f289599r == 1) {
                z16 = true;
            }
            if (z16) {
                return;
            }
            v0VarD3.f0(1, "");
        }
    }

    public final void a4(h4 h4Var) {
        cw cwVar = (cw) controller(cw.class);
        if (cwVar != null && !cwVar.f430419u) {
            cwVar.P3(h4Var);
        }
        ah0.v.V(new p1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b4(zd2.d4 r35, wq4.dg1 r36, oh5.l r37) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.u1.b4(zd2.d4, wq4.dg1, oh5.l):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        ld2.u.d(this, null, null, new s1(this, null), 3, null);
    }
}
