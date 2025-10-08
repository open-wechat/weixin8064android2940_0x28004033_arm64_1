package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public abstract class i1 {

    /* renamed from: a */
    public static long f183471a;

    /* renamed from: b */
    public static int f183472b;

    /* renamed from: c */
    public static int f183473c;

    /* renamed from: d */
    public static boolean f183474d;

    /* renamed from: e */
    public static boolean f183475e;

    /* renamed from: f */
    public static int f183476f;

    /* renamed from: g */
    public static Boolean f183477g;

    /* renamed from: h */
    public static Boolean f183478h;

    public static void a(i8 i8Var) {
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z16;
        boolean z17;
        int i26;
        com.tencent.wechat.mm.biz.c0 c0VarC;
        rn0.p0 p0VarG;
        if (i8Var == null) {
            return;
        }
        String strV0 = i8Var.V0();
        rj.j jVar = rn0.f0.f347272a;
        if (vt0.m.a(strV0) || d3.E4(i8Var.V0())) {
            return;
        }
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(i8Var.V0(), true);
        if (d3VarN == null || !d3VarN.u2() || d3VarN.o2()) {
            nt0.o9 o9VarW = nt0.g9.w(i8Var.G);
            if (o9VarW != null) {
                i16 = o9VarW.f314365b;
                i17 = o9VarW.f314366c;
                i18 = o9VarW.f314367d;
                long j16 = o9VarW.f314371h;
                z16 = (8 & j16) != 0;
                z17 = (16 & j16) != 0;
                if ((j16 & 4) != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "doInsertBizTimeLineMsg not allow to insert,talker %s bizFlag = %d", i8Var.V0(), Long.valueOf(o9VarW.f314371h));
                    return;
                }
                i19 = (int) j16;
            } else {
                i16 = -1;
                i17 = -1;
                i18 = -1;
                i19 = 0;
                z16 = false;
                z17 = false;
            }
            if (i17 != 0) {
                return;
            }
            if (o9VarW != null && (o9VarW.f314371h & 64) != 0 && d3VarN != null && d3VarN.u2()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizTimeLineInfoStorageLogic", "not fans msg should not be is contact", null);
                return;
            }
            if (i8Var.getType() == 10000 && i18 == 7) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "doInsertBizTimeLineMsg, intercept not allow to insert,talker %s", i8Var.V0());
                return;
            }
            boolean z18 = (i8Var.getType() == 34 || i8Var.getType() == 3 || i8Var.getType() == 1 || (i16 != 3 && i18 != 9 && i18 != 15 && i18 != 17) || !i8Var.w2() || (p0VarG = g(i8Var)) == null || com.tencent.mm.sdk.platformtools.x8.L0(p0VarG.f347349i)) ? false : true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "doInsertBizTimeLineMsg %s, isTimeLine %b, msgId=%d, svrId=%d", i8Var.V0(), Boolean.valueOf(z18), Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
            if (!z18) {
                qo4.o.f338547b = true;
                b(i8Var, false);
                return;
            }
            if (o9VarW != null && (o9VarW.f314371h & 2) != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "doInsertBizTimeLineMsg not allow to insert,talker %s bizFlag = %d", i8Var.V0(), Long.valueOf(o9VarW.f314371h));
                return;
            }
            qo4.o.f338547b = true;
            y0 y0Var = new y0();
            y0Var.field_msgId = i8Var.getMsgId();
            y0Var.field_msgSvrId = i8Var.P0();
            y0Var.field_content = i8Var.j();
            y0Var.field_type = i8Var.getType();
            y0Var.field_talker = i8Var.V0();
            y0Var.field_talkerId = i8Var.W0();
            y0Var.field_createTime = i8Var.getCreateTime();
            y0Var.field_imgPath = i8Var.I0();
            y0Var.I = i8Var.F;
            y0Var.f250247J = i8Var.G;
            y0Var.f250256o = true;
            y0Var.field_bizClientMsgId = i8Var.E0();
            y0Var.field_originBitFlag = i19;
            if (z17) {
                y0Var.field_bitFlag |= 1;
            }
            if (d3VarN == null || !d3VarN.z2()) {
                i26 = 0;
                y0Var.field_placeTop = 0;
            } else {
                y0Var.field_placeTop = 1;
                i26 = 0;
            }
            y0Var.field_status = i8Var.S0();
            y0Var.field_hasShow = i26;
            y0Var.field_isExpand = z16;
            y0Var.field_rankSessionId = "";
            ((av.c2) ((vj.p7) bv4.n0.c(vj.p7.class))).getClass();
            if (cv.w0.f206343a.j()) {
                cv.a3 a3Var = cv.a3.f206169a;
                if (cv.a3.f206174f && (c0VarC = a3Var.c()) != null) {
                    c0VarC.o(a3Var.a(y0Var, true), cv.v2.f206341a);
                }
            }
        }
    }

    public static void b(i8 i8Var, boolean z16) {
        y0 y0VarS0 = bu0.x2.Sa().S0(i8Var.P0(), "msgSvrId");
        y0 y0Var = y0VarS0 == null ? new y0() : y0VarS0;
        if (z16) {
            y0Var.field_msgId = bu0.x2.Sa().v1();
        } else {
            y0Var.field_msgId = i8Var.getMsgId();
        }
        y0Var.field_msgSvrId = i8Var.P0();
        y0Var.field_content = i8Var.j();
        y0Var.field_type = i8Var.getType();
        y0Var.field_talker = i8Var.V0();
        y0Var.field_talkerId = i8Var.W0();
        y0Var.field_createTime = i8Var.getCreateTime();
        y0Var.field_imgPath = i8Var.I0();
        y0Var.I = i8Var.F;
        y0Var.f250247J = i8Var.G;
        y0Var.f250256o = true;
        y0Var.field_status = i8Var.S0();
        if (y0VarS0 == null) {
            bu0.x2.Sa().insert(y0Var);
        } else {
            bu0.x2.Sa().J1(y0Var);
        }
    }

    public static int c() {
        if (!com.tencent.mm.sdk.platformtools.r4.M("brandService").getBoolean("BizTimeLineKeepPoseEnableForDebug", true)) {
            return 0;
        }
        int i16 = f183476f;
        if (i16 != 0) {
            return i16;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_open_biz_time_line_stay_time, 180);
        f183476f = iSa;
        return iSa;
    }

    public static boolean d(i8 i8Var) {
        d3 d3VarN;
        if (i8Var == null) {
            return false;
        }
        String strV0 = i8Var.V0();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strV0) && (d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strV0, true)) != null && d3VarN.p2() && d3VarN.u2()) {
            return true;
        }
        nt0.o9 o9VarW = nt0.g9.w(i8Var.G);
        return o9VarW != null && o9VarW.f314366c == 1;
    }

    public static boolean e() {
        Boolean bool = f183477g;
        if (bool != null) {
            return bool.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("brandService");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int iN = r4VarM.n("BizTimeLineOpenStatus", vs4.c.a() ? 1 : -1);
        if (iN == 1) {
            f183477g = Boolean.TRUE;
        } else if (iN == 0) {
            f183477g = Boolean.FALSE;
        } else {
            boolean zI = nt0.x0.f314531a.a().i("BizTLRecommendFeedsSvrOpen", false);
            com.tencent.mm.sdk.platformtools.m2.j("Micromsg.BizTLRecFeedsDataUtil", "BizTLRecommendFeedsSvrOpen = " + zI, null);
            f183477g = Boolean.valueOf(zI);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "isRecFeedsOpen svrOpen %b", Boolean.valueOf(zI));
        }
        return f183477g.booleanValue();
    }

    public static boolean f() {
        Boolean bool = f183478h;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_open_biz_time_line_show_time_v2, 0) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "isShowBizTimeLineTime localOpen", null);
            Boolean bool2 = Boolean.TRUE;
            f183478h = bool2;
            return bool2.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarA = m1.f183617a.a();
        k1[] k1VarArr = k1.f183536d;
        int iN = r4VarA.n("ReSortBizMsgRecommendReasonMode", 0);
        k1[] k1VarArr2 = k1.f183536d;
        if (iN == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "isShowBizTimeLineTime svrShowTime", null);
            Boolean bool3 = Boolean.TRUE;
            f183478h = bool3;
            return bool3.booleanValue();
        }
        Boolean bool4 = Boolean.FALSE;
        f183478h = bool4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorageLogic", "isShowBizTimeLineTime %b", bool4);
        return f183478h.booleanValue();
    }

    public static rn0.p0 g(i8 i8Var) {
        if (!i8Var.w2()) {
            return null;
        }
        return (rn0.p0) ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j());
    }
}
