package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.gx5;
import wq4.mu5;
import wq4.mv5;
import wq4.nu5;
import wq4.pu5;
import wq4.t06;
import wq4.uu5;
import wq4.vu5;

/* loaded from: classes4.dex */
public class i2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154519d;

    /* renamed from: e, reason: collision with root package name */
    public final String f154520e;

    /* renamed from: f, reason: collision with root package name */
    public final int f154521f;

    /* renamed from: g, reason: collision with root package name */
    public final vu5 f154522g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154523h;

    /* renamed from: i, reason: collision with root package name */
    public SnsInfo f154524i;

    /* renamed from: m, reason: collision with root package name */
    public SnsObject f154525m;

    /* renamed from: n, reason: collision with root package name */
    public final int f154526n;

    public i2(vu5 vu5Var, String str, String str2, int i16) {
        t06 t06VarH;
        TimeLineObject timeLine;
        this.f154526n = 0;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mu5();
        lVar.f66575b = new nu5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsadcomment";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154519d = oVarA;
        mu5 mu5Var = (mu5) oVarA.f66620a.f66594a;
        mu5Var.f405179d = vu5Var;
        this.f154521f = vu5Var.f412868f.f411970h;
        this.f154522g = vu5Var;
        mu5Var.f405180e = str;
        mu5Var.f405184i = i16;
        this.f154520e = str;
        long j16 = vu5Var.f412866d;
        SnsMethodCalculate.markStartTimeMs("parseStatSnsAdInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(j16);
        if (adSnsInfoX0 == null || (timeLine = adSnsInfoX0.getTimeLine()) == null) {
            SnsMethodCalculate.markEndTimeMs("parseStatSnsAdInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
            t06VarH = null;
        } else {
            t06VarH = com.tencent.mm.modelstat.n0.h(timeLine.statExtStr);
            SnsMethodCalculate.markEndTimeMs("parseStatSnsAdInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        }
        if (t06VarH != null) {
            mu5Var.f405183h = yy0.j1.i(com.tencent.mm.modelstat.n0.g(t06VarH));
            mu5Var.f405182g = t06VarH.f410369g;
        }
        mu5Var.f405181f = yy0.j1.i(str2 == null ? "" : str2);
        if (nr3.f3.e()) {
            mu5Var.f405187o = nr3.e.b();
        }
        String strF = qs3.j.f();
        if (!x8.K0(strF)) {
            mu5Var.f405188p = strF;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdComment", "the req vangogh version is " + mu5Var.f405188p, null);
        }
        this.f154526n = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdComment", vu5Var.f412868f.f411966d + " " + vu5Var.f412868f.f411967e + " type " + vu5Var.f412868f.f411970h + " aduxinfo " + str2 + ", SnsStat=" + mu5Var.f405183h + ", source=" + mu5Var.f405182g + ", scene=" + i16 + ", SupportCapability = " + mu5Var.f405187o, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
        this.f154523h = u0Var;
        int iDispatch = dispatch(sVar, this.f154519d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
        return com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsObject snsObject;
        SnsObject snsObject2;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
        if (i17 == 0 && i18 == 0) {
            l4.Hb().x(this.f154522g.f412866d, this.f154521f, this.f154520e);
            SnsMethodCalculate.markStartTimeMs("mergeToDb", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            uu5 uu5Var = this.f154522g.f412868f;
            int i19 = uu5Var.f411970h;
            if (i19 == 1 || i19 == 2 || i19 == 3 || i19 == 5 || i19 == 7 || i19 == 8 || i19 == 16) {
                mv5 mv5Var = new mv5();
                mv5Var.f405209i = uu5Var.f411972m;
                mv5Var.f405207g = uu5Var.f411970h;
                mv5Var.f405206f = uu5Var.f411971i;
                mv5Var.f405204d = uu5Var.f411966d;
                mv5Var.f405205e = uu5Var.f411968f;
                mv5Var.f405208h = uu5Var.f411973n;
                mv5Var.f405217t = uu5Var.f411980u;
                try {
                    com.tencent.mm.modelbase.o oVar = this.f154519d;
                    mu5 mu5Var = (mu5) oVar.f66620a.f66594a;
                    nu5 nu5Var = (nu5) oVar.f66621b.f66604a;
                    int i26 = mu5Var.f405182g;
                    if (i26 == 1 || i26 == 2) {
                        gx5 gx5Var = nu5Var.f406031e;
                        snsObject = gx5Var.f400363d;
                        Object obj = x.f154994a;
                        SnsMethodCalculate.markStartTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                        pu5 pu5VarD = x.d(gx5Var);
                        SnsMethodCalculate.markStartTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                        SnsMethodCalculate.markStartTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                        x.r(pu5VarD, "", 0, false);
                        SnsMethodCalculate.markEndTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                        SnsMethodCalculate.markEndTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                        SnsMethodCalculate.markEndTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                    } else {
                        synchronized (x.f154994a) {
                            try {
                                pu5 pu5Var = nu5Var.f406030d;
                                snsObject = pu5Var.f407656d;
                                boolean z17 = x.h() == 1;
                                String str2 = "";
                                if (z17) {
                                    boolean z18 = x.z(pu5Var);
                                    if (z18) {
                                        String strG = yy0.j1.g(pu5Var.f407659g);
                                        if (strG == null) {
                                            strG = "";
                                        }
                                        str2 = strG;
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1802, 2);
                                    } else {
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1802, 3);
                                    }
                                    z16 = z18;
                                } else {
                                    z16 = false;
                                }
                                int i27 = z17 ? 2 : 0;
                                if (z17 && !z16) {
                                    i27 = 1;
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdComment", "adDynamic, graySwitch=" + z17 + ", isValid=" + z16 + ", replaceMode=" + i27 + ", dynamicAdInfoStr=" + str2, null);
                                SnsMethodCalculate.markStartTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                                x.r(pu5Var, str2, i27, false);
                                SnsMethodCalculate.markEndTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                            } finally {
                                SnsMethodCalculate.markEndTimeMs("mergeToDb", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
                            }
                        }
                    }
                    this.f154525m = snsObject;
                    snsObject.toString();
                    snsObject.LikeUserList.size();
                    snsObject.CommentUserList.size();
                    if (uu5Var.f411970h == 7 && (snsObject2 = this.f154525m) != null) {
                        nr3.z2 z2Var = nr3.z2.f313937a;
                        String strJ = com.tencent.mm.plugin.sns.storage.r2.j("ad_table_", snsObject2.Id);
                        SnsMethodCalculate.markStartTimeMs("onAdLikeResponse", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
                        com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", "onAdLikeResponse() called with: snsId = " + strJ, null);
                        ((kotlinx.coroutines.flow.p2) nr3.z2.f313948l).e(strJ);
                        SnsMethodCalculate.markEndTimeMs("onAdLikeResponse", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsAdComment", e16, "", new Object[0]);
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("mergeToDb", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            }
            l4.Hb().g();
        } else if (i17 == 4) {
            l4.Hb().x(this.f154522g.f412866d, this.f154521f, this.f154520e);
        }
        this.f154523h.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
    }
}
