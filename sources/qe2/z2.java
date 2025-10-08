package qe2;

import android.content.Context;
import g32.i4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.coroutines.Continuation;
import md2.j4;
import pp2.b5;
import wq4.hm1;
import wq4.im1;
import wq4.jp1;
import wq4.mm1;
import wq4.or1;
import wq4.oy3;
import wq4.pr1;
import wq4.tr1;
import wq4.ur1;
import wq4.xr1;
import wq4.yw3;
import x52.nl;

/* loaded from: classes3.dex */
public final class z2 extends zd2.e {

    /* renamed from: f */
    public final int f336335f;

    /* renamed from: g */
    public final o82.d f336336g;

    /* renamed from: h */
    public final androidx.lifecycle.g0 f336337h;

    /* renamed from: i */
    public LinkedList f336338i;

    /* renamed from: m */
    public xd2.x f336339m;

    /* renamed from: n */
    public ConcurrentLinkedDeque f336340n;

    /* renamed from: o */
    public mm1 f336341o;

    /* renamed from: p */
    public final androidx.lifecycle.j0 f336342p;

    /* renamed from: q */
    public boolean f336343q;

    /* renamed from: r */
    public oy3 f336344r;

    /* renamed from: s */
    public xd2.x f336345s;

    /* renamed from: t */
    public yw3 f336346t;

    /* renamed from: u */
    public final int f336347u;

    /* renamed from: v */
    public final int f336348v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f336335f = ((Number) ((o32.g) ((oh5.n) nl.f420519o4).getValue()).p()).intValue();
        o82.d dVar = new o82.d(null, 1, null);
        dVar.f317312d = new k2(dVar);
        this.f336336g = dVar;
        this.f336337h = dVar;
        this.f336338i = new LinkedList();
        this.f336340n = new ConcurrentLinkedDeque();
        this.f336342p = new androidx.lifecycle.j0(Boolean.FALSE);
        this.f336344r = new oy3();
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.V1).getValue()).p()).intValue();
        this.f336347u = iIntValue;
        this.f336348v = iIntValue / 2;
    }

    public static /* synthetic */ Object E3(z2 z2Var, boolean z16, Context context, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            context = null;
        }
        return z2Var.D3(z16, context, continuation);
    }

    public final Object A3(ur1 ur1Var, Context context, Continuation continuation) {
        String string;
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        long j16 = ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
        long j17 = ((zd2.x0) business(zd2.x0.class)).f444313m;
        String str = ((zd2.x0) business(zd2.x0.class)).f444321u;
        int integer = ur1Var.getInteger(1);
        String string2 = ur1Var.getString(2);
        String str2 = "";
        if (string2 == null) {
            string2 = "";
        }
        or1 or1Var = (or1) ur1Var.getCustom(3);
        int integer2 = or1Var != null ? or1Var.getInteger(0) : 0;
        or1 or1Var2 = (or1) ur1Var.getCustom(3);
        if (or1Var2 != null && (string = or1Var2.getString(1)) != null) {
            str2 = string;
        }
        int integer3 = ur1Var.getInteger(4);
        long j18 = ur1Var.getLong(5);
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(((zd2.x0) business(zd2.x0.class)).f444314n);
        pr1 pr1Var = (pr1) ur1Var.getCustom(6);
        int integer4 = ur1Var.getInteger(0);
        xr1 xr1Var = (xr1) ur1Var.getCustom(9);
        or1 or1Var3 = (or1) ur1Var.getCustom(3);
        rb2.k0 k0Var = new rb2.k0(new rb2.l0(j16, j17, str, integer, string2, integer2, str2, 0, integer3, j18, gVarB, pr1Var, integer4, xr1Var, or1Var3 != null ? or1Var3.getString(3) : null));
        qp2.j.r(k0Var, context, null, 0L, 6, null);
        ma5.g gVarJ = k0Var.j();
        gVarJ.K(new n2(this, nVar));
        gVarJ.m(this);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final androidx.lifecycle.j0 B3() {
        return this.f336342p;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.concurrent.ConcurrentLinkedDeque C3() {
        /*
            r18 = this;
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_LOTTERYID_STRING_SYNC
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.m(r1, r2)
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.o.e(r0, r1)
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            java.util.concurrent.ConcurrentLinkedDeque r0 = new java.util.concurrent.ConcurrentLinkedDeque
            r0.<init>()
            int r1 = r2.length()
            r8 = 1
            r9 = 0
            if (r1 != 0) goto L27
            r1 = r8
            goto L28
        L27:
            r1 = r9
        L28:
            r10 = 0
            java.lang.String r11 = "MMFinder.LiveLotterySlice"
            if (r1 == 0) goto L34
            java.lang.String r1 = "getLotteryIdList lotteryList is empty!"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r1, r10)
            goto Le1
        L34:
            java.lang.String r1 = "|"
            java.lang.String[] r3 = new java.lang.String[]{r1}
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            java.util.List r1 = wk5.n0.b0(r2, r3, r4, r5, r6, r7)
            int r2 = r1.size()
            r3 = r9
        L47:
            if (r3 >= r2) goto Ld0
            java.lang.Object r4 = r1.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = ":"
            java.lang.String[] r13 = new java.lang.String[]{r5}
            r14 = 0
            r15 = 0
            r16 = 6
            r17 = 0
            r12 = r4
            java.util.List r5 = wk5.n0.b0(r12, r13, r14, r15, r16, r17)
            int r6 = r5.size()
            r7 = 2
            if (r6 == r7) goto L81
            md2.j4 r5 = md2.j4.f304079a
            boolean r5 = r5.E()
            if (r5 == 0) goto Lcc
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getLotteryIdList invalid lotteryInfo:"
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r4, r10)
            goto Lcc
        L81:
            java.lang.Object r6 = r5.get(r9)
            java.lang.String r6 = (java.lang.String) r6
            long r6 = com.tencent.mm.sdk.platformtools.x8.E1(r6)
            java.lang.Object r5 = r5.get(r8)
            java.lang.String r5 = (java.lang.String) r5
            r12 = 0
            int r12 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r12 == 0) goto Lb3
            if (r5 == 0) goto La2
            int r12 = r5.length()
            if (r12 != 0) goto La0
            goto La2
        La0:
            r12 = r9
            goto La3
        La2:
            r12 = r8
        La3:
            if (r12 == 0) goto La6
            goto Lb3
        La6:
            oh5.l r4 = new oh5.l
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r4.<init>(r6, r5)
            r0.add(r4)
            goto Lcc
        Lb3:
            md2.j4 r5 = md2.j4.f304079a
            boolean r5 = r5.E()
            if (r5 == 0) goto Lcc
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getLotteryIdList invalid liveId lotteryInfo:"
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r4, r10)
        Lcc:
            int r3 = r3 + 1
            goto L47
        Ld0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getLotteryIdList lotteryList:"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r1, r10)
        Le1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qe2.z2.C3():java.util.concurrent.ConcurrentLinkedDeque");
    }

    public final Object D3(boolean z16, Context context, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        hm1 hm1Var = new hm1();
        hm1Var.set(1, i4.f235504a.a(8605));
        hm1Var.set(2, Long.valueOf(((zd2.x0) business(zd2.x0.class)).f444313m));
        hm1Var.set(3, com.tencent.mm.protobuf.g.b(((zd2.x0) business(zd2.x0.class)).f444314n));
        hm1Var.set(4, ((zd2.x0) business(zd2.x0.class)).f444321u);
        hm1Var.set(5, ((zd2.v0) business(zd2.v0.class)).f444185n);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8605;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetlotterypanel";
        lVar.f66574a = hm1Var;
        lVar.f66575b = new im1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) bv4.n0.c(b5.class))).aa();
        iVarAa.k(oVarA);
        qp2.j jVar = (qp2.j) iVarAa;
        if (z16) {
            if (context == null) {
                context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            Context context2 = context;
            kotlin.jvm.internal.o.d(context2);
            qp2.j.r(jVar, context2, null, 0L, 6, null);
        }
        ma5.g gVarJ = jVar.j();
        if (gVarJ != null) {
            gVarJ.K(new p2(this, nVar));
            gVarJ.m(this);
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final boolean F3() {
        tr1 tr1Var;
        xd2.x xVar = this.f336339m;
        boolean zY = ah0.v.y((xVar == null || (tr1Var = xVar.f422778d) == null) ? 0 : tr1Var.getInteger(9), 1);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "haveParticipated :" + zY, null);
        return zY;
    }

    public final boolean G3() {
        xd2.x xVar = this.f336339m;
        return xVar != null && xVar.f422775a == 2;
    }

    public final boolean I3(tr1 tr1Var, tr1 tr1Var2) {
        if (!kotlin.jvm.internal.o.b(tr1Var.getString(0), tr1Var2.getString(0))) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "isRemoteItemValid invalid id:" + tr1Var.getString(0) + ',' + tr1Var2.getString(0), null);
            return false;
        }
        int integer = tr1Var2.getInteger(8);
        int integer2 = tr1Var.getInteger(8);
        int integer3 = tr1Var2.getInteger(3);
        int integer4 = tr1Var.getInteger(3);
        if (integer4 >= integer3) {
            if (integer3 < integer4) {
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "printLotteryInfoList RemoteItem:" + ah0.b0.g(Integer.valueOf(integer2)) + " invalid", null);
                return false;
            }
            if ((integer2 == 1 && integer != 1) || (integer2 == 2 && integer == 3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "printLotteryInfoList RemoteItem:" + ah0.b0.g(Integer.valueOf(integer2)) + " invalid", null);
                return false;
            }
        }
        return true;
    }

    public final boolean J3() {
        xd2.x xVar = this.f336339m;
        return xVar != null && xVar.f422775a == 1;
    }

    public final boolean K3(String lotteryId) {
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        if (this.f336340n.isEmpty()) {
            this.f336340n = C3();
        }
        Iterator it = this.f336340n.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                return false;
            }
            oh5.l lVar = (oh5.l) it.next();
            jp1 jp1Var = ((zd2.x0) business(zd2.x0.class)).f444317q;
            if (jp1Var != null && ((Number) lVar.f319907d).longValue() == jp1Var.getLong(0)) {
                z16 = true;
            }
            if (z16 && kotlin.jvm.internal.o.b(lVar.f319908e, lotteryId)) {
                return true;
            }
        }
    }

    public final void L3(mm1 mm1Var) {
        ah0.v.V(new q2(mm1Var, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M3(int r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe2.z2.M3(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void N3(String prefix, boolean z16) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        StringBuilder sb6 = new StringBuilder("printLotteryInfoList(" + prefix + ",fromJoinLive:" + z16 + ")\uff1a");
        int i16 = 0;
        for (Object obj : this.f336338i) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append("index:" + i16 + ',' + ((xd2.x) obj) + "};");
            i16 = i17;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", sb6.toString(), null);
    }

    public final void O3(pr1 pr1Var) {
        tr1 tr1Var;
        kotlin.jvm.internal.o.g(pr1Var, "new");
        StringBuilder sb6 = new StringBuilder("replaceClaimMethod from ");
        xd2.x xVar = this.f336339m;
        Object obj = (xVar == null || (tr1Var = xVar.f422778d) == null) ? null : (pr1) tr1Var.getCustom(13);
        if (obj == null) {
            obj = "";
        }
        sb6.append(ah0.b0.g(obj));
        sb6.append(" to ");
        sb6.append(ah0.b0.g(pr1Var));
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", sb6.toString(), null);
        xd2.x xVar2 = this.f336339m;
        tr1 tr1Var2 = xVar2 != null ? xVar2.f422778d : null;
        if (tr1Var2 == null) {
            return;
        }
        tr1Var2.set(13, pr1Var);
    }

    public final void P3(LinkedList liveMsgLotteryInfoList, boolean z16) {
        kotlin.jvm.internal.o.g(liveMsgLotteryInfoList, "liveMsgLotteryInfoList");
        ah0.v.V(new v2(z16, this, liveMsgLotteryInfoList));
    }

    public final void Q3(String str) {
        jp1 jp1Var = ((zd2.x0) business(zd2.x0.class)).f444317q;
        if (str != null) {
            if (this.f336340n.isEmpty()) {
                this.f336340n = C3();
            }
            Iterator it = this.f336340n.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                oh5.l lVar = (oh5.l) it.next();
                jp1 jp1Var2 = ((zd2.x0) business(zd2.x0.class)).f444317q;
                if (jp1Var2 != null && ((Number) lVar.f319907d).longValue() == jp1Var2.getLong(0)) {
                    it.remove();
                    break;
                }
            }
            int size = this.f336340n.size();
            int i16 = this.f336348v;
            int i17 = this.f336347u;
            if (size > i17) {
                for (int i18 = 0; i18 < i16; i18++) {
                    this.f336340n.removeLast();
                }
            }
            this.f336340n.add(new oh5.l(Long.valueOf(jp1Var.getLong(0)), str));
            ConcurrentLinkedDeque concurrentLinkedDeque = this.f336340n;
            StringBuilder sb6 = new StringBuilder();
            Iterator it5 = concurrentLinkedDeque.iterator();
            kotlin.jvm.internal.o.f(it5, "iterator(...)");
            while (it5.hasNext()) {
                oh5.l lVar2 = (oh5.l) it5.next();
                sb6.append(((Number) lVar2.f319907d).longValue() + ':' + ((String) lVar2.f319908e));
                sb6.append("|");
            }
            if (!(sb6.length() == 0)) {
                sb6.deleteCharAt(sb6.length() - 1);
            }
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_LOTTERYID_STRING_SYNC, string);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "saveLastWinLotteryId MAX_LOTTERY_ID_LIST:" + i17 + ",DROP_LIST_SIZE:" + i16 + ",liveId:" + jp1Var.getLong(0) + ",lotteryId:" + str + ",lotteryList:" + this.f336340n + ",cacheListStr:" + string, null);
        }
    }

    public final void R3(boolean z16) {
        boolean zY = ah0.v.y(((zd2.v0) business(zd2.v0.class)).G1, 262144);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "isSecurityDisable = " + zY, null);
        if (zY) {
            this.f336343q = false;
        } else {
            this.f336343q = z16;
        }
    }

    public final void S3(mm1 mm1Var) {
        StringBuilder sb6 = new StringBuilder("set lotteryRecord:");
        Object obj = this.f336341o;
        if (obj == null) {
            obj = "";
        }
        sb6.append(ah0.b0.g(obj));
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", sb6.toString(), null);
        this.f336341o = mm1Var;
    }

    public final void T3() {
        nl nlVar = nl.f420402a;
        R3((((Number) ((o32.g) ((oh5.n) nl.R1).getValue()).p()).intValue() == 1) || j4.f304079a.E());
    }

    public final void U3(tr1 tr1Var) {
        ah0.v.V(new y2(tr1Var, this));
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        ah0.v.V(new w2(this));
        ah0.v.V(new m2(this));
        this.f336340n = new ConcurrentLinkedDeque();
        this.f336345s = null;
        R3(false);
        S3(null);
        this.f336344r = new oy3();
    }
}
