package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Vector;
import wq4.q84;
import wq4.wx5;
import wq4.xx5;

/* loaded from: classes4.dex */
public class h3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, cw3.z {

    /* renamed from: y */
    public static final Vector f154433y = new Vector();

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154434d;

    /* renamed from: e */
    public final boolean f154435e;

    /* renamed from: f */
    public final long f154436f;

    /* renamed from: g */
    public long f154437g;

    /* renamed from: h */
    public long f154438h;

    /* renamed from: i */
    public final String f154439i;

    /* renamed from: m */
    public final int f154440m;

    /* renamed from: r */
    public com.tencent.mm.modelbase.u0 f154445r;

    /* renamed from: t */
    public final int f154447t;

    /* renamed from: v */
    public final long f154449v;

    /* renamed from: w */
    public final String f154450w;

    /* renamed from: x */
    public final boolean f154451x;

    /* renamed from: n */
    public boolean f154441n = false;

    /* renamed from: o */
    public boolean f154442o = false;

    /* renamed from: p */
    public int f154443p = 0;

    /* renamed from: q */
    public int f154444q = 0;

    /* renamed from: s */
    public int f154446s = 0;

    /* renamed from: u */
    public boolean f154448u = false;

    /* JADX WARN: Can't wrap try/catch for region: R(36:119|121|(1:126)(1:125)|127|(1:129)(1:130)|131|(2:133|(2:(3:136|(1:138)(1:139)|140)(1:141)|142))(2:(3:144|(2:146|(2:148|(2:149|(2:151|(2:236|234)(2:233|155))(1:231)))(0))(0)|156)(1:157)|158)|159|(1:161)(1:162)|163|(3:165|(1:167)(1:168)|169)(1:170)|171|(1:173)(1:174)|175|(3:177|(1:179)|180)|181|(20:183|(0)(1:186)|189|225|190|227|191|(1:199)(1:200)|201|(1:203)|204|(2:207|205)|229|208|(2:211|209)|230|212|(1:214)(2:215|(1:217)(1:(1:219)(1:220)))|221|(2:223|224)(1:237))(1:187)|188|189|225|190|227|191|(0)(0)|201|(0)|204|(1:205)|229|208|(1:209)|230|212|(0)(0)|221|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x029f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02a1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02a2, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02a3, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("AdPullRequestHelper", "getAdPullEnable, exp=" + r0, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0333 A[LOOP:0: B:205:0x032d->B:207:0x0333, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0390 A[LOOP:1: B:209:0x038a->B:211:0x0390, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h3(long r21, long r23, int r25) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.h3.<init>(long, long, int):void");
    }

    public static synchronized boolean K(String str) {
        SnsMethodCalculate.markStartTimeMs("addTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        Vector vector = f154433y;
        if (vector.contains(str)) {
            SnsMethodCalculate.markEndTimeMs("addTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
            return false;
        }
        vector.add(str);
        SnsMethodCalculate.markEndTimeMs("addTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return true;
    }

    public static synchronized boolean P(String str) {
        SnsMethodCalculate.markStartTimeMs("removeTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        f154433y.remove(str);
        SnsMethodCalculate.markEndTimeMs("removeTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return true;
    }

    @Override // cw3.z
    public int A() {
        SnsMethodCalculate.markStartTimeMs("getFetchMode", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("getFetchMode", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return -1;
    }

    @Override // cw3.z
    public int E() {
        SnsMethodCalculate.markStartTimeMs("getPullType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("getPullType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return this.f154447t;
    }

    @Override // cw3.z
    public boolean F() {
        SnsMethodCalculate.markStartTimeMs("isFp", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("isFp", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return this.f154435e;
    }

    @Override // cw3.z
    public long G() {
        SnsMethodCalculate.markStartTimeMs("getUserLastId", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        long j16 = this.f154438h;
        SnsMethodCalculate.markEndTimeMs("getUserLastId", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return j16;
    }

    @Override // cw3.z
    public boolean H() {
        SnsMethodCalculate.markStartTimeMs("isUpAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("isUpAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return false;
    }

    public xx5 L() {
        SnsMethodCalculate.markStartTimeMs("getResponse", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        xx5 xx5Var = (xx5) this.f154434d.f66621b.f66604a;
        SnsMethodCalculate.markEndTimeMs("getResponse", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return xx5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:316:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0388 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M(int r23, int r24, java.lang.String r25, wq4.xx5 r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.h3.M(int, int, java.lang.String, wq4.xx5):void");
    }

    public final void N(xx5 xx5Var, String str) {
        SnsInfo snsInfoE1;
        SnsMethodCalculate.markStartTimeMs("insertListAndUpdateFaultInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        s5.h("@__weixintimtline", this.f154440m, xx5Var.f414710f, str);
        LinkedList linkedList = xx5Var.f414710f;
        this.f154438h = ((SnsObject) linkedList.getLast()).Id;
        long j16 = this.f154437g;
        if (j16 == 0) {
            this.f154437g = ((SnsObject) linkedList.getFirst()).Id;
        } else {
            this.f154437g = f1.a(j16);
        }
        f1.d("@__weixintimtline", this.f154437g, this.f154438h, xx5Var.f414711g);
        try {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                SnsObject snsObject = (SnsObject) it.next();
                if (snsObject.NoChange == 0 && (snsInfoE1 = l4.ic().e1(snsObject.Id)) != null && snsInfoE1.getTimeLine() != null) {
                    xw3.m.f427995a.f(snsInfoE1);
                    if (snsInfoE1.getTypeFlag() == 15) {
                        try {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14388, Long.valueOf(snsObject.Id), 4, ((q84) snsInfoE1.getTimeLine().ContentObj.f408750h.get(0)).f408102g, 0);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("insertListAndUpdateFaultInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
    }

    public boolean O() {
        SnsMethodCalculate.markStartTimeMs("isForUnreadPreload", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        boolean z16 = this.f154447t == 2;
        SnsMethodCalculate.markEndTimeMs("isForUnreadPreload", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return z16;
    }

    @Override // cw3.z
    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("isUpFetchFinish", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        boolean z16 = this.f154448u;
        SnsMethodCalculate.markEndTimeMs("isUpFetchFinish", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        this.f154445r = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f154434d;
        wx5 wx5Var = (wx5) oVar.f66620a.f66594a;
        LinkedList linkedListY = com.tencent.mm.plugin.sns.statistics.l0.f155111l0.y();
        if (linkedListY == null || linkedListY.isEmpty()) {
            wx5Var.f413817n = 0;
        } else {
            wx5Var.f413818o = linkedListY;
            wx5Var.f413817n = linkedListY.size();
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_UPDATE_SNS_TIMELINE_SCENE_INT;
        wx5Var.f413819p = r2VarD.r(y2Var, 0);
        rg0.j1.u().d().x(y2Var, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsTimeLine", "req sns timeline read exposure size[%d] update scene[%d]", Integer.valueOf(wx5Var.f413817n), Integer.valueOf(wx5Var.f413819p));
        if (this.f154435e && this.f154451x) {
            String str = this.f154450w;
            if (!x8.K0(str)) {
                yt3.p pVar = yt3.p.f439563a;
                SnsMethodCalculate.markStartTimeMs("requestPullAd", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                com.tencent.mm.sdk.platformtools.m2.j("AdPullRequestHelper", "requestPullAd() called with: uuid = " + str, null);
                if (str == null) {
                    SnsMethodCalculate.markEndTimeMs("requestPullAd", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                } else {
                    Boolean bool = Boolean.FALSE;
                    yt3.p.d(str, new oh5.l(bool, null));
                    yt3.p.c(str, new oh5.l(bool, null));
                    ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(yt3.p.f439569g)), null, null, new yt3.l(str, wx5Var, null), 3, null)).N(new yt3.m(str));
                    SnsMethodCalculate.markEndTimeMs("requestPullAd", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                }
            }
        }
        int iDispatch = dispatch(sVar, oVar, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return iDispatch;
    }

    @Override // cw3.z
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("isOtherFetch", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        boolean z16 = this.f154447t == 1;
        SnsMethodCalculate.markEndTimeMs("isOtherFetch", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return z16;
    }

    @Override // cw3.z
    public long g() {
        SnsMethodCalculate.markStartTimeMs("getRecentLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("getRecentLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return 0L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return 211;
    }

    @Override // cw3.z
    public String getUserName() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return "@__weixintimtline";
    }

    @Override // cw3.z
    public boolean i() {
        SnsMethodCalculate.markStartTimeMs("isDownAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        boolean z16 = this.f154441n;
        SnsMethodCalculate.markEndTimeMs("isDownAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return z16;
    }

    @Override // cw3.z
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("isNeedGetNextPage", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        boolean z16 = this.f154442o;
        SnsMethodCalculate.markEndTimeMs("isNeedGetNextPage", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return z16;
    }

    @Override // cw3.z
    public int m() {
        SnsMethodCalculate.markStartTimeMs("respCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        int i16 = this.f154446s;
        SnsMethodCalculate.markEndTimeMs("respCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return i16;
    }

    @Override // cw3.z
    public String o() {
        SnsMethodCalculate.markStartTimeMs("getRecentTips", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("getRecentTips", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x024b  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r23, int r24, int r25, java.lang.String r26, com.tencent.mm.network.v0 r27, byte[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.h3.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // cw3.z
    public boolean q() {
        SnsMethodCalculate.markStartTimeMs("isBgChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("isBgChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return false;
    }

    @Override // cw3.z
    public boolean s() {
        SnsMethodCalculate.markStartTimeMs("isPrivacy", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        SnsMethodCalculate.markEndTimeMs("isPrivacy", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return false;
    }

    @Override // cw3.z
    public long t() {
        SnsMethodCalculate.markStartTimeMs("getMaxLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        long j16 = this.f154437g;
        SnsMethodCalculate.markEndTimeMs("getMaxLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
        return j16;
    }
}
