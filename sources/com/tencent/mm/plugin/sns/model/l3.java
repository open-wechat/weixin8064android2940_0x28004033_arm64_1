package com.tencent.mm.plugin.sns.model;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.bv5;
import wq4.cy5;
import wq4.dy5;
import wq4.nh5;
import wq4.t84;
import wq4.wc6;

/* loaded from: classes4.dex */
public class l3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: z */
    public static int f154624z;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f154626e;

    /* renamed from: g */
    public final int f154628g;

    /* renamed from: h */
    public final String f154629h;

    /* renamed from: i */
    public final cy5 f154630i;

    /* renamed from: m */
    public final int f154631m;

    /* renamed from: n */
    public final String f154632n;

    /* renamed from: o */
    public com.tencent.mm.modelbase.u0 f154633o;

    /* renamed from: p */
    public String f154634p;

    /* renamed from: q */
    public final boolean f154635q;

    /* renamed from: r */
    public final boolean f154636r;

    /* renamed from: s */
    public final long f154637s;

    /* renamed from: t */
    public final long f154638t;

    /* renamed from: u */
    public final int f154639u;

    /* renamed from: v */
    public final int f154640v;

    /* renamed from: x */
    public k3 f154642x;

    /* renamed from: d */
    public final int f154625d = 8192;

    /* renamed from: f */
    public int f154627f = 0;

    /* renamed from: w */
    public int f154641w = 0;

    /* renamed from: y */
    public final dm.j f154643y = new j3(this);

    public l3(int i16, String str, boolean z16, int i17) throws Throwable {
        boolean z17 = false;
        this.f154629h = "";
        this.f154631m = 0;
        this.f154632n = "";
        this.f154634p = "";
        this.f154635q = false;
        this.f154636r = false;
        this.f154637s = 0L;
        this.f154638t = 0L;
        this.f154639u = 0;
        this.f154640v = 0;
        this.f154637s = System.currentTimeMillis();
        this.f154631m = i16;
        this.f154632n = str;
        this.f154640v = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cy5();
        lVar.f66575b = new dy5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsupload";
        lVar.f66577d = 207;
        lVar.f66578e = 95;
        lVar.f66579f = 1000000095;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154626e = oVarA;
        cy5 cy5Var = (cy5) oVarA.f66620a.f66594a;
        this.f154630i = cy5Var;
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = l4.mc().J1(i16);
        this.f154636r = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "start snsupload netscene localId " + i16 + "  offset " + g2VarJ1.d() + " path " + g2VarJ1.e() + " totallen " + g2VarJ1.f(), null);
        com.tencent.mm.plugin.sns.statistics.o0.c(i16);
        if (!z16) {
            cy5Var.f396886t = 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "this is single upload", null);
        }
        try {
            t84 t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
            String str2 = f6.d(l4.ga(), g2VarJ1.e()) + pw3.x0.Z(g2VarJ1.e());
            this.f154629h = str2;
            int iL = (int) com.tencent.mm.vfs.w6.l(str2);
            this.f154628g = iL;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "totallen " + iL + " isLongPic: " + pw3.x0.m0(str2), null);
            String strG = t84Var.f410562p;
            if (x8.K0(strG)) {
                strG = rj.k.g(("" + SystemClock.elapsedRealtime()).getBytes());
                t84Var.f410562p = strG;
                try {
                    g2VarJ1.m(t84Var.toByteArray());
                    l4.mc().X3(g2VarJ1.c(), g2VarJ1);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsUpload", e16, "", new Object[0]);
                }
            }
            cy5 cy5Var2 = this.f154630i;
            cy5Var2.f396876g = this.f154628g;
            cy5Var2.f396874e = g2VarJ1.d();
            cy5 cy5Var3 = this.f154630i;
            cy5Var3.f396878i = strG;
            this.f154634p = strG;
            cy5Var3.f396879m = t84Var.f410553d;
            cy5Var3.f396881o = t84Var.f410561o + "";
            this.f154630i.f396880n = t84Var.f410554e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "request upload type " + g2VarJ1.g() + " md5: " + t84Var.f410569w + " appid " + t84Var.f410570x + " contenttype " + t84Var.f410571y, null);
            this.f154630i.f396873d = g2VarJ1.g();
            wc6 wc6Var = new wc6();
            wc6Var.f413292d = t84Var.f410563q;
            wc6Var.f413293e = t84Var.f410564r;
            this.f154630i.f396884r = wc6Var;
            if (!x8.K0(t84Var.f410569w)) {
                this.f154630i.f396887u = t84Var.f410569w;
            }
            if (!x8.K0(t84Var.f410570x)) {
                this.f154630i.f396885s = t84Var.f410570x;
            }
            cy5 cy5Var4 = this.f154630i;
            cy5Var4.f396888v = t84Var.f410571y;
            if (yy0.o1.f440454d) {
                cy5Var4.f396873d = 0;
            }
            if (this.f154638t == 0) {
                this.f154638t = System.currentTimeMillis();
                this.f154639u = 20201;
            }
            cy5 cy5Var5 = this.f154630i;
            SnsMethodCalculate.markStartTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            if (!((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).sa(32)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSnsUpload", "cdntra not use cdn flag:%b", Boolean.valueOf(((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).sa(32)));
                SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            } else if (yy0.o1.B == 2) {
                SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            } else {
                String str3 = cy5Var5.f396878i;
                this.f154634p = str3;
                if (x8.K0(str3)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSnsUpload", "cdntra genClientId failed not use cdn", null);
                    SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                } else {
                    SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                    z17 = true;
                }
            }
            if (z17) {
                this.f154635q = true;
            } else {
                if (O()) {
                    return;
                }
                L();
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsUpload", "parseFrom MediaUploadInfo error in NetSceneSnsUpload", null);
        }
    }

    public int K() {
        SnsMethodCalculate.markStartTimeMs("getLocalId", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        SnsMethodCalculate.markEndTimeMs("getLocalId", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        return this.f154631m;
    }

    public final void L() {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        com.tencent.mm.plugin.sns.storage.h2 h2VarMc = l4.mc();
        int i16 = this.f154631m;
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = h2VarMc.J1(i16);
        g2VarJ1.j(0);
        try {
            t84 t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
            t84Var.f410562p = "";
            g2VarJ1.m(t84Var.toByteArray());
            l4.mc().X3(i16, g2VarJ1);
            l4.Hb().C(i16);
            SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsUpload", "parseFrom MediaUploadInfo error in NetSceneSnsUpload", null);
            SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        }
    }

    public final void M(int i16) {
        SnsMethodCalculate.markStartTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        com.tencent.mm.plugin.sns.storage.h2 h2VarMc = l4.mc();
        int i17 = this.f154631m;
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = h2VarMc.J1(i17);
        try {
            t84 t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
            t84Var.f410560n = 1;
            t84Var.f410565s = i16;
            g2VarJ1.m(t84Var.toByteArray());
        } catch (Exception unused) {
        }
        l4.Hb().C(i17);
        l4.mc().X3(i17, g2VarJ1);
        if (this.f154642x != null) {
            SnsMethodCalculate.markStartTimeMs("onUploadResult", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$customSnsUploadCallback$1");
            ah0.v.V(new oy3.a(false, i17));
            SnsMethodCalculate.markEndTimeMs("onUploadResult", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$customSnsUploadCallback$1");
        }
        SnsMethodCalculate.markEndTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N(java.lang.String r25, int r26, java.lang.String r27, int r28, java.lang.String r29, java.lang.String r30, wq4.ck r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.l3.N(java.lang.String, int, java.lang.String, int, java.lang.String, java.lang.String, wq4.ck):boolean");
    }

    public final boolean O() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onPreDoScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = l4.mc().J1(K());
        int iF = g2VarJ1.f() - g2VarJ1.d();
        int i16 = this.f154625d;
        if (iF > i16) {
            iF = i16;
        }
        int iD = g2VarJ1.d();
        this.f154627f = iD;
        byte[] bArrO = com.tencent.mm.vfs.w6.O(this.f154629h, iD, iF);
        if (bArrO == null || bArrO.length <= 0) {
            SnsMethodCalculate.markEndTimeMs("onPreDoScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            return false;
        }
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrO);
        cy5 cy5Var = this.f154630i;
        cy5Var.f396877h = nh5Var;
        cy5Var.f396874e = this.f154627f;
        SnsMethodCalculate.markEndTimeMs("onPreDoScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        SnsMethodCalculate.markStartTimeMs("cancel", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        super.cancel();
        if (this.f154635q && !x8.K0(this.f154634p)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "cancel by cdn " + this.f154634p, null);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(this.f154634p);
        }
        SnsMethodCalculate.markEndTimeMs("cancel", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d9  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int doScene(com.tencent.mm.network.s r18, com.tencent.mm.modelbase.u0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.l3.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        return 207;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        dy5 dy5Var = (dy5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        int i19 = this.f154640v;
        if (i17 == 4) {
            M(i18);
            if (i19 == 21) {
                uw3.b.a(12);
            }
            this.f154633o.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            return;
        }
        if (i17 != 0 || i18 != 0) {
            L();
            if (i19 == 21) {
                uw3.b.a(13);
            }
            this.f154633o.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            return;
        }
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = l4.mc().J1(K());
        int i26 = dy5Var.f397763d;
        if (i26 < 0 || (i26 > g2VarJ1.f() && g2VarJ1.f() > 0)) {
            L();
            if (i17 == 3) {
                uw3.b.a(14);
            }
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            return;
        }
        if (dy5Var.f397763d < g2VarJ1.d()) {
            L();
            if (i17 == 3) {
                uw3.b.a(14);
            }
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", " bufferUrl: " + dy5Var.f397766g.f395942d + " bufferUrlType: " + dy5Var.f397766g.f395943e + "  id:" + dy5Var.f397769m + " thumb Count: " + dy5Var.f397767h + "  type " + dy5Var.f397770n + " startPos : " + dy5Var.f397763d, null);
        g2VarJ1.j(dy5Var.f397763d);
        l4.mc().X3(K(), g2VarJ1);
        if (g2VarJ1.i()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "uploadsns done pass: " + (System.currentTimeMillis() - this.f154637s), null);
            LinkedList linkedList = dy5Var.f397768i;
            int size = linkedList.size();
            cy5 cy5Var = this.f154630i;
            if (size == 0 || linkedList.size() <= 0) {
                bv5 bv5Var = dy5Var.f397766g;
                N(bv5Var.f395942d, bv5Var.f395943e, "", 0, dy5Var.f397769m + "", cy5Var.f396887u, null);
            } else {
                bv5 bv5Var2 = dy5Var.f397766g;
                N(bv5Var2.f395942d, bv5Var2.f395943e, ((bv5) linkedList.get(0)).f395942d, ((bv5) linkedList.get(0)).f395943e, dy5Var.f397769m + "", cy5Var.f396887u, null);
            }
            this.f154633o.onSceneEnd(i17, i18, str, this);
        } else if (O() && doScene(dispatcher(), this.f154633o) < 0) {
            this.f154633o.onSceneEnd(3, -1, "doScene failed", this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        SnsMethodCalculate.markStartTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_image_http_upload_limit, 2500);
        SnsMethodCalculate.markEndTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        return iSa;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        com.tencent.mm.modelbase.p1 p1Var = com.tencent.mm.modelbase.p1.EOk;
        SnsMethodCalculate.markEndTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        return p1Var;
    }
}
