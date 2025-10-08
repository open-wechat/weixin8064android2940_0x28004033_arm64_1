package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.nh5;
import wq4.q84;
import wq4.wx5;
import wq4.xx5;

/* loaded from: classes4.dex */
public class v2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154953d;

    /* renamed from: e */
    public long f154954e;

    /* renamed from: f */
    public final String f154955f;

    /* renamed from: g */
    public final int f154956g;

    /* renamed from: h */
    public int f154957h = 0;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f154958i;

    public v2() {
        this.f154954e = 0L;
        this.f154955f = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wx5();
        lVar.f66575b = new xx5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnspreloadingtimeline";
        lVar.f66577d = 718;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154953d = oVarA;
        int iF = pw3.x0.F();
        this.f154956g = 2;
        wx5 wx5Var = (wx5) oVarA.f66620a.f66594a;
        wx5Var.f413816m = iF;
        wx5Var.f413811e = 0L;
        int i16 = l4.Jc().i();
        long jP3 = l4.ic().p3(0L, i16, true);
        this.f154954e = jP3;
        wx5Var.f413812f = jP3;
        wx5Var.f413813g = f1.c(jP3, 0L, "@__weixintimtline");
        long jP32 = l4.ic().p3(0L, 1, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsPreTimeLine", "newerid " + jP32, null);
        wx5Var.f413814h = jP32;
        com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = l4.hc().R0("@__weixintimtline");
        String str = y1VarR0.field_md5;
        this.f154955f = str;
        if (str == null) {
            this.f154955f = "";
        }
        wx5Var.f413810d = this.f154955f;
        byte[] bArr = y1VarR0.field_adsession;
        if (bArr == null) {
            nh5 nh5Var = new nh5();
            nh5Var.d(new byte[0]);
            wx5Var.f413815i = nh5Var;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsPreTimeLine", "request adsession %s", bArr);
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(y1VarR0.field_adsession);
            wx5Var.f413815i = nh5Var2;
        }
        nh5 nh5Var3 = new nh5();
        SnsMethodCalculate.markStartTimeMs("getAdPassThroughInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        byte[] bArrB = nr3.f3.b(null, 0, true, 0L, true);
        SnsMethodCalculate.markEndTimeMs("getAdPassThroughInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        nh5Var3.d(bArrB);
        wx5Var.f413826w = nh5Var3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsPreTimeLine", "This req nextCount: " + i16 + " min:" + this.f154954e + " ReqTime:" + wx5Var.f413813g + " nettype: " + iF, null);
        pw3.x0.t0(this.f154954e);
    }

    public final void K(q84 q84Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("dealwithMedia", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("dealwithMedia", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
            return;
        }
        String strW = pw3.x0.W(q84Var);
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        if (!com.tencent.mm.vfs.w6.k(strD + strW)) {
            if (!com.tencent.mm.vfs.w6.k(strD + pw3.x0.L(q84Var))) {
                if (!com.tencent.mm.vfs.w6.k(strD + pw3.x0.Y(q84Var))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsPreTimeLine", "dealwithMedia ready to download:%s", q84Var.f408099d);
                    pw3.q0 q0Var = new pw3.q0(q84Var);
                    q0Var.d(z16 ? 1 : 0);
                    q0Var.e(q84Var.f408099d);
                    m0 m0VarZb = l4.Zb();
                    int i16 = q84Var.f408100e == 6 ? 5 : 1;
                    com.tencent.mm.storage.w6 w6Var = com.tencent.mm.storage.w6.f183857c;
                    m0VarZb.getClass();
                    SnsMethodCalculate.markStartTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    m0VarZb.f(q84Var, i16, q0Var, w6Var, null, "", "", 1);
                    SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    SnsMethodCalculate.markEndTimeMs("dealwithMedia", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsPreTimeLine", "dealwithMedia exist:%s", q84Var.f408099d);
        SnsMethodCalculate.markEndTimeMs("dealwithMedia", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(wq4.xx5 r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.v2.L(wq4.xx5, java.lang.String):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
        this.f154958i = u0Var;
        int iDispatch = dispatch(sVar, this.f154953d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine");
        return 718;
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x0370 A[Catch: all -> 0x03f1, TryCatch #1 {all -> 0x03f1, blocks: (B:191:0x028a, B:195:0x0293, B:198:0x02a7, B:200:0x02ad, B:202:0x02d1, B:204:0x02d7, B:206:0x02e5, B:208:0x02e9, B:209:0x02f0, B:211:0x02f7, B:213:0x02fb, B:233:0x0364, B:235:0x0370, B:238:0x03af, B:240:0x03ca, B:232:0x0344, B:241:0x03d4, B:242:0x03ef), top: B:283:0x028a }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03c9  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r19, int r20, int r21, java.lang.String r22, com.tencent.mm.network.v0 r23, byte[] r24) {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.v2.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
