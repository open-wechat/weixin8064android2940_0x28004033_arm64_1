package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftSendBtn;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.a15;
import wq4.m02;

/* loaded from: classes3.dex */
public final class no extends i {

    /* renamed from: y0 */
    public static final rn f107592y0 = new rn(null);
    public boolean A;
    public boolean B;
    public boolean C;
    public Integer D;
    public LinkedList E;
    public final LinkedList F;
    public final Map G;
    public final Map H;
    public final ld2.i I;

    /* renamed from: J */
    public final FinderLiveGiftSendBtn f107593J;
    public ld2.p K;
    public tn L;
    public af4.k M;
    public String N;
    public boolean P;
    public String Q;
    public com.tencent.mm.ui.widget.dialog.i1 R;
    public volatile boolean S;
    public final boolean T;
    public final boolean U;
    public final int V;
    public zd2.n5 W;
    public int X;
    public cl0 Y;
    public boolean Z;

    /* renamed from: p */
    public final aj0.c f107594p;

    /* renamed from: p0 */
    public final List f107595p0;

    /* renamed from: q */
    public final Object f107596q;

    /* renamed from: r */
    public String f107597r;

    /* renamed from: s */
    public String f107598s;

    /* renamed from: t */
    public String f107599t;

    /* renamed from: u */
    public zd2.j2 f107600u;

    /* renamed from: v */
    public boolean f107601v;

    /* renamed from: w */
    public boolean f107602w;

    /* renamed from: x */
    public boolean f107603x;

    /* renamed from: x0 */
    public Bundle f107604x0;

    /* renamed from: y */
    public String f107605y;

    /* renamed from: z */
    public int f107606z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107594p = statusMonitor;
        this.f107596q = root.getContext().getSystemService("vibrator");
        this.f107605y = "";
        this.f107606z = -1;
        this.F = new LinkedList();
        this.f107593J = (FinderLiveGiftSendBtn) root;
        this.N = "";
        this.Q = "";
        this.S = true;
        this.T = true;
        this.U = true;
        this.f107595p0 = new ArrayList();
        root.post(new ln(root));
        this.I = new on(this);
        x52.nl nlVar = x52.nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.f420604z1).getValue()).p()).intValue();
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420580w1).getValue()).p()).intValue() * 1000;
        this.V = iIntValue2;
        this.T = iIntValue == 0;
        this.U = iIntValue2 >= 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "sendLocalGiftToMsgValue :" + iIntValue + ",memberListAutoRefreshValue:" + iIntValue2, null);
        this.G = new HashMap();
        this.H = new HashMap();
    }

    public static void B1(no noVar, String str, int i16, qb2.g gVar, boolean z16, boolean z17, int i17, Object obj) {
        a15 a15Var;
        int i18 = i16;
        int i19 = 1;
        boolean z18 = (i17 & 8) != 0 ? true : z16;
        boolean z19 = (i17 & 16) != 0 ? false : z17;
        noVar.getClass();
        noVar.L = new co(noVar, str, z19, i16, z18);
        z52.h hVarE = qb2.w6.f335063a.e(str);
        Object[] objArr = null;
        if (hVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveGiftSendPlugin", "sendGift giftInfo is empty, giftId:" + str + " diffCnt:" + i18 + ",comboId:" + gVar.f334374b + ",sendGiftTargetUserName:" + noVar.N, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveGiftSendPlugin", "sendGift giftInfo giftId:" + str + " diffCnt:" + i18 + ",comboId:" + gVar.f334374b + ",sendGiftTargetUserName:" + noVar.N + " isFromPatchSend: " + z19, null);
        if (md2.j4.f304079a.E() && ((Number) ((o32.g) ((oh5.n) x52.c2.f420115l).getValue()).p()).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "sendGift mock", null);
            return;
        }
        m02 m02VarY1 = noVar.y1(str, z19);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "sendGift, scene: " + m02VarY1.getInteger(0) + " wishId: " + m02VarY1.getString(1) + " giftId:" + str + " diffCnt:" + i18 + " price:" + hVarE.R0() + ",comboId:" + gVar.f334374b + ",sendGiftTargetUserName:" + noVar.N + ", isFromOneClick:" + noVar.f107602w, null);
        zd2.q5 q5Var = (zd2.q5) noVar.P0(zd2.q5.class);
        q5Var.f444027o = nt0.kc.c();
        StringBuilder sb6 = new StringBuilder("markGiftSend lastGiftSendTime: ");
        sb6.append(q5Var.f444027o);
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictConsumeSlice", sb6.toString(), null);
        if (noVar.Z) {
            ld2.u.e(noVar, null, null, new ao(noVar, null), 3, null);
            return;
        }
        Cdo cdo = new Cdo(str, noVar, hVarE, gVar, m02VarY1);
        if (!noVar.f107603x) {
            cdo.invoke(Integer.valueOf(i16), null, null);
            return;
        }
        if (noVar.E == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "pkgGiftPatchInfoList is null, return", null);
            return;
        }
        int i26 = 0;
        while (i18 > 0) {
            LinkedList linkedList = noVar.E;
            if (i26 >= (linkedList != null ? linkedList.size() : 0)) {
                return;
            }
            StringBuilder sb7 = new StringBuilder("[pkg-doPostGift] index = ");
            sb7.append(i26);
            sb7.append(", needToPostCnt = ");
            sb7.append(i18);
            sb7.append(", prefixSumArray = ");
            LinkedList linkedList2 = noVar.F;
            sb7.append(linkedList2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", sb7.toString(), objArr);
            if (linkedList2.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "prefixSumArray is empty, return", objArr);
                return;
            }
            int size = linkedList2.size() - i19;
            if (i26 <= size) {
                size = i26;
            }
            Object obj2 = linkedList2.get(size);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            long jLongValue = ((Number) obj2).longValue();
            LinkedList linkedList3 = noVar.E;
            if (linkedList3 == null || (a15Var = (a15) ph5.n0.Y(linkedList3, i26)) == null) {
                StringBuilder sb8 = new StringBuilder("pkgGiftPatchInfoList.get null, ");
                LinkedList linkedList4 = noVar.E;
                sb8.append(linkedList4 != null ? linkedList4.size() : 0);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", sb8.toString(), null);
                return;
            }
            Cdo cdo2 = cdo;
            long j16 = a15Var.getLong(6);
            int iE = nt0.kc.e();
            boolean z26 = j16 - ((long) iE) < 0;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "expireTime = " + j16 + ", currentTime = " + iE + ", isExpire = " + z26, null);
            if (md2.j4.f304079a.E() && z26) {
                ah0.v.V(new vn(noVar, a15Var, j16));
            }
            long j17 = i18;
            if (j17 <= jLongValue) {
                long j18 = a15Var.getLong(1);
                a15Var.set(1, Long.valueOf(jLongValue - j17));
                long j19 = j18 - a15Var.getLong(1);
                noVar.u1("doPostGift-if");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "[pkg-doPostGift-if] postCnt:" + j19, null);
                cdo2.invoke(Integer.valueOf((int) j19), a15Var.getString(3), a15Var.getString(0));
                cdo = cdo2;
                i18 = 0;
                i19 = 1;
            } else {
                int i27 = (int) a15Var.getLong(1);
                if (i27 != 0) {
                    a15Var.set(1, 0L);
                    i18 -= i27;
                    noVar.u1("doPostGift-else");
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "[pkg-doPostGift-else] postCnt:" + i27, null);
                    cdo2.invoke(Integer.valueOf(i27), a15Var.getString(3), a15Var.getString(0));
                } else if (i26 + 1 >= linkedList2.size()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "[pkg-doPostGift-else] batch isEmpty\uff0creturn", null);
                    i18 = 0;
                }
                i26++;
                i19 = 1;
                cdo = cdo2;
            }
            objArr = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x006d, code lost:
    
        if (r1 != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.view.View s1(com.tencent.mm.plugin.finder.live.plugin.no r4) {
        /*
            int r0 = r4.x1()
            r1 = 7
            r2 = 0
            java.lang.String r3 = "Finder.FinderLiveGiftSendPlugin"
            if (r0 != r1) goto L20
            java.lang.Class<y62.j7> r0 = y62.j7.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r4.T0(r0)
            y62.j7 r0 = (y62.j7) r0
            if (r0 == 0) goto L71
            android.view.View r0 = r0.T3()
            if (r0 == 0) goto L71
            java.lang.String r4 = "[getDelegateSendBtn] funding btn"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            goto L6f
        L20:
            boolean r0 = r4.A
            if (r0 == 0) goto L45
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.ld0> r0 = com.tencent.mm.plugin.finder.live.plugin.ld0.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r4.W0(r0)
            com.tencent.mm.plugin.finder.live.plugin.ld0 r0 = (com.tencent.mm.plugin.finder.live.plugin.ld0) r0
            if (r0 == 0) goto L71
            rc2.e1 r4 = r0.F
            oh5.g r4 = r4.f344181i
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            android.view.View r4 = (android.view.View) r4
            java.lang.String r0 = "<get-clickArea>(...)"
            kotlin.jvm.internal.o.f(r4, r0)
            java.lang.String r0 = "[getDelegateSendBtn] outerGiftView"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            goto L73
        L45:
            boolean r0 = r4.C
            if (r0 == 0) goto L71
            java.lang.Class<ka2.w> r0 = ka2.w.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r4.W0(r0)
            ka2.w r0 = (ka2.w) r0
            if (r0 == 0) goto L71
            android.view.View r0 = r0.w1()
            if (r0 == 0) goto L71
            r1 = 2131310488(0x7f093798, float:1.823929E38)
            android.view.View r0 = r0.findViewById(r1)
            com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget r0 = (com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget) r0
            if (r0 == 0) goto L71
            java.lang.String r1 = "[getDelegateSendBtn] ktvOuterGiftView"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            boolean r1 = r0.getF105773e()
            if (r1 == 0) goto L71
        L6f:
            r4 = r0
            goto L73
        L71:
            com.tencent.mm.plugin.finder.live.view.FinderLiveGiftSendBtn r4 = r4.f107593J
        L73:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.no.s1(com.tencent.mm.plugin.finder.live.plugin.no):android.view.View");
    }

    public static final void t1(no noVar, String str, String str2, String str3, int i16) {
        noVar.getClass();
        ah0.v.V(new mo(str, str2, i16, noVar, str3));
    }

    public final void A1() {
        ah0.v.V(new xn(this));
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        A1();
        return true;
    }

    public final void C1(String str, z52.h hVar, int i16, long j16) {
        ah0.v.V(new ko(this, str, hVar, i16, j16));
        if (this.f107594p.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434137i, "", 0);
        }
    }

    public final void D1() {
        ah0.v.V(new lo(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void E0(int i16) {
        this.S = com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "networkChange " + i16 + ",networkEnable:" + this.S, null);
        if (this.S) {
            return;
        }
        ah0.v.V(new yn(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void J0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        y62.ct ctVar;
        y62.j7 j7Var;
        y62.ct ctVar2;
        super.K0(i16);
        if (i16 == 0) {
            y62.j7 j7Var2 = (y62.j7) T0(y62.j7.class);
            if (j7Var2 == null || (ctVar = (y62.ct) T0(y62.ct.class)) == null) {
                return;
            }
            ctVar.P3(j7Var2);
            return;
        }
        if (i16 != 8 || (j7Var = (y62.j7) T0(y62.j7.class)) == null || ph5.z.E(new y62.y5[]{y62.y5.f432236m, y62.y5.f432235i}, j7Var.R3().f319907d) || (ctVar2 = (y62.ct) T0(y62.ct.class)) == null) {
            return;
        }
        ctVar2.R3(j7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:290:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0177  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.no.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        FinderLiveGiftSendBtn finderLiveGiftSendBtn = this.f107593J;
        MMPAGView mMPAGView = finderLiveGiftSendBtn.f109588g;
        if (mMPAGView.f()) {
            mMPAGView.n();
        }
        ah0.v.B(finderLiveGiftSendBtn.singleClickPagTask);
        this.P = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() {
        ((zd2.q5) P0(zd2.q5.class)).f444026n.observe(this, new zn(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void u1(String str) {
        LinkedList linkedList = this.F;
        linkedList.clear();
        LinkedList linkedList2 = this.E;
        if (linkedList2 != null) {
            int i16 = 0;
            for (Object obj : linkedList2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                a15 a15Var = (a15) obj;
                if (i16 == 0) {
                    linkedList.add(Long.valueOf(a15Var.getLong(1)));
                } else {
                    Object obj2 = linkedList.get(i16 - 1);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    linkedList.add(Long.valueOf(((Number) obj2).longValue() + a15Var.getLong(1)));
                }
                i16 = i17;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", str + " buildPrefixSumArray = " + linkedList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0242 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v1(int r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.no.v1(int, boolean):boolean");
    }

    public final pn w1(String sendGiftTargetUserName, String giftId, boolean z16) {
        kotlin.jvm.internal.o.g(sendGiftTargetUserName, "sendGiftTargetUserName");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        y62.cw cwVar = (y62.cw) T0(y62.cw.class);
        return new pn(S0(), sendGiftTargetUserName, y1(giftId, z16), cwVar != null ? cwVar.R3(sendGiftTargetUserName) : 0);
    }

    public final int x1() {
        if (this.f107602w) {
            return 3;
        }
        String str = this.f107598s;
        if (!(str == null || str.length() == 0)) {
            return 2;
        }
        if (this.f107606z > 0) {
            return 8;
        }
        String str2 = this.f107605y;
        if (!(str2 == null || str2.length() == 0)) {
            return 7;
        }
        zd2.j2 j2Var = this.f107600u;
        String str3 = j2Var != null ? j2Var.f443855e : null;
        if (!(str3 == null || str3.length() == 0)) {
            return 1;
        }
        if (this.A) {
            return 9;
        }
        if (this.B) {
            return 10;
        }
        return this.C ? 11 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.m02 y1(java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.no.y1(java.lang.String, boolean):wq4.m02");
    }

    public final boolean z1() {
        boolean z16 = (this.N.length() > 0) && !kotlin.jvm.internal.o.b(this.N, ((zd2.v0) P0(zd2.v0.class)).f444185n);
        qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
        return ((zd2.f2) P0(zd2.f2.class)).f443769i && (h4Var != null && h4Var.h()) && !z16;
    }
}
