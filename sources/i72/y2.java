package i72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import kotlin.coroutines.Continuation;
import md2.k4;
import qb2.h4;
import qb2.yc;
import wq4.dg1;
import wq4.v61;
import zd2.d4;

/* loaded from: classes3.dex */
public final class y2 extends d72.b implements h72.c {

    /* renamed from: m */
    public kotlinx.coroutines.q2 f268008m;

    /* renamed from: n */
    public boolean f268009n;

    /* renamed from: o */
    public int f268010o;

    /* renamed from: p */
    public int f268011p;

    /* renamed from: q */
    public oh5.l f268012q;

    /* renamed from: r */
    public final oh5.g f268013r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f268010o = 1;
        this.f268011p = -1;
        this.f268013r = oh5.h.a(new n2(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:239:0x0425, code lost:
    
        if (kotlinx.coroutines.l.g(r3, r5, r4) == r6) goto L230;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0408  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(i72.y2 r34, qb2.yc r35, int r36, boolean r37, di5.l r38, kotlin.coroutines.Continuation r39) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.y2.N3(i72.y2, qb2.yc, int, boolean, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void O3(i72.y2 r31, zd2.d4 r32, wq4.dg1 r33, oh5.l r34) {
        /*
            r0 = r31
            r1 = r32
            r2 = r33
            r3 = r34
            r4 = 0
            r0.f268012q = r4
            qb2.h4 r5 = r1.Y
            r6 = 15
            java.lang.String r7 = "getBattle_teams(...)"
            r8 = 9
            r9 = 8
            r10 = 0
            r11 = 13
            if (r5 == 0) goto L2c
            java.lang.String r5 = r2.getString(r10)
            qb2.h4 r12 = r1.Y
            if (r12 == 0) goto L25
            java.lang.String r12 = r12.f334434a
            goto L26
        L25:
            r12 = r4
        L26:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.D0(r5, r12)
            if (r5 != 0) goto L74
        L2c:
            qb2.h4 r5 = new qb2.h4
            r12 = r5
            java.lang.String r13 = r2.getString(r10)
            r10 = 1
            long r14 = r2.getLong(r10)
            r16 = 0
            r17 = -1
            r18 = 6
            r19 = 0
            int r20 = r2.getInteger(r9)
            r21 = 0
            r22 = 0
            java.util.LinkedList r10 = r2.getList(r8)
            r23 = r10
            kotlin.jvm.internal.o.f(r10, r7)
            java.lang.Object r10 = r3.f319908e
            r24 = r10
            wq4.l52 r24 = (wq4.l52) r24
            r25 = 0
            int r26 = r2.getInteger(r11)
            int r27 = r2.getInteger(r6)
            r28 = 0
            r29 = 18848(0x49a0, float:2.6412E-41)
            r30 = 0
            r12.<init>(r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r1.Y = r5
            i72.t2 r5 = new i72.t2
            r5.<init>(r0, r1)
            ah0.v.V(r5)
        L74:
            qb2.h4 r5 = r1.Y
            if (r5 == 0) goto Lde
            java.util.LinkedList r8 = r2.getList(r8)
            kotlin.jvm.internal.o.f(r8, r7)
            r5.f334443j = r8
            java.lang.Object r3 = r3.f319908e
            wq4.l52 r3 = (wq4.l52) r3
            r5.f334444k = r3
            int r3 = r2.getInteger(r9)
            r5.f334440g = r3
            int r3 = r2.getInteger(r11)
            r5.f334446m = r3
            r3 = 10
            int r7 = r2.getInteger(r3)
            r5.f334441h = r7
            int r6 = r2.getInteger(r6)
            r5.f334447n = r6
            int r3 = r2.getInteger(r3)
            r6 = 11
            com.tencent.mm.protobuf.g r6 = r2.getByteString(r6)
            java.lang.String r3 = r5.b(r3, r6)
            r5.f334442i = r3
            r3 = 4
            java.util.LinkedList r3 = r2.getList(r3)
            java.lang.String r6 = "getPlayer_info(...)"
            kotlin.jvm.internal.o.f(r3, r6)
            r5.m(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "[BattleTemplateInfo] receive create battle status, curBattle:"
            r3.<init>(r6)
            qb2.h4 r1 = r1.Y
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = "FinderLiveMicVisitorBattlePkController"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            int r1 = r5.f334440g
            int r2 = r2.getInteger(r11)
            java.lang.String r3 = "onBattleCreate"
            r0.S3(r1, r2, r3)
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.y2.O3(i72.y2, zd2.d4, wq4.dg1, oh5.l):void");
    }

    public static final void P3(y2 y2Var, String str) {
        h4 h4Var = ((d4) y2Var.business(d4.class)).Y;
        StringBuilder sb6 = new StringBuilder("recoverToNormalMode: ");
        sb6.append(str);
        sb6.append(" finishPublicityJob: ");
        kotlinx.coroutines.q2 q2Var = y2Var.f268008m;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        sb6.append(" curBattle: ");
        sb6.append(h4Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", sb6.toString(), null);
        if (h4Var == null) {
            return;
        }
        ah0.v.V(new w2(y2Var, str));
    }

    public static /* synthetic */ Object V3(y2 y2Var, int i16, String str, boolean z16, di5.l lVar, Continuation continuation, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        boolean z17 = z16;
        if ((i17 & 8) != 0) {
            lVar = null;
        }
        return y2Var.U3(i16, str, z17, lVar, continuation);
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        dg1 dg1Var;
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        oh5.l lVar = this.f268012q;
        if (lVar == null || (dg1Var = (dg1) lVar.f319907d) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "onMicInfoChanged onBattleStart use tempBattleInfoPair, state: " + dg1Var.getInteger(2), null);
        if (dg1Var.getInteger(2) == 10) {
            W3((d4) business(d4.class), dg1Var, lVar);
        }
    }

    public final void Q3(int i16, yc battleRequestData, di5.l lVar) {
        kotlin.jvm.internal.o.g(battleRequestData, "battleRequestData");
        ((zd2.p2) business(zd2.p2.class)).f443989s = battleRequestData;
        this.f268009n = false;
        ld2.u.d(this, null, null, new x1(this, battleRequestData, i16, lVar, null), 3, null);
    }

    public final void R3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "cancelPublicityJob: " + str + " finishPublicityJob: " + this.f268008m, null);
        kotlinx.coroutines.q2 q2Var = this.f268008m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f268008m = null;
    }

    public final void S3(int i16, int i17, String str) {
        ei0.v0 v0VarD3;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "checkOnMicModeSelectChanged battleMode: " + i16 + " source: " + str + " lastBattleMode: " + this.f268011p, null);
        if (((zd2.x0) business(zd2.x0.class)).S3()) {
            T3(i16);
            return;
        }
        if (k4.f304092a.B1() && (v0VarD3 = D3()) != null) {
            int i18 = i16 == 1 ? 5 : i17 == 3 ? 7 : 6;
            ki0.c0 c0VarS = v0VarD3.S();
            Integer numValueOf = c0VarS != null ? Integer.valueOf(c0VarS.f289599r) : null;
            if ((numValueOf == null || numValueOf.intValue() != 5) && ((numValueOf == null || numValueOf.intValue() != 6) && (numValueOf == null || numValueOf.intValue() != 7))) {
                this.f268010o = numValueOf != null ? numValueOf.intValue() : 1;
            }
            ki0.c0 c0VarS2 = v0VarD3.S();
            if (c0VarS2 != null && c0VarS2.f289599r == i18) {
                return;
            }
            v0VarD3.f0(i18, "");
        }
    }

    public final void T3(int i16) {
        ki0.c0 c0VarS;
        int i17 = i16 != 1 ? i16 != 2 ? 1 : 6 : 5;
        if (this.f268011p == i16) {
            if (!k4.f304092a.B1()) {
                return;
            }
            ei0.v0 v0VarD3 = D3();
            if ((v0VarD3 == null || (c0VarS = v0VarD3.S()) == null || c0VarS.f289599r != i17) ? false : true) {
                return;
            }
        }
        this.f268011p = i16;
        if (!k4.f304092a.B1()) {
            ka2.w wVar = (ka2.w) E3(ka2.w.class);
            if (wVar != null) {
                wVar.t1();
                return;
            }
            return;
        }
        ka2.w wVar2 = (ka2.w) E3(ka2.w.class);
        if (wVar2 != null) {
            wVar2.s1();
        }
        ei0.v0 v0VarD32 = D3();
        th0.q qVar = v0VarD32 instanceof th0.q ? (th0.q) v0VarD32 : null;
        if (qVar != null) {
            qVar.f0(i17, "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object U3(int r19, java.lang.String r20, boolean r21, di5.l r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.y2.U3(int, java.lang.String, boolean, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W3(zd2.d4 r36, wq4.dg1 r37, oh5.l r38) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.y2.W3(zd2.d4, wq4.dg1, oh5.l):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        ld2.u.d(this, null, null, new v2(this, null), 3, null);
    }
}
