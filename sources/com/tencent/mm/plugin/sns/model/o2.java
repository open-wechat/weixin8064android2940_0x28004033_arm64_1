package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import java.io.OutputStream;
import wq4.nh5;
import wq4.q84;
import wq4.qv5;
import wq4.rv5;

/* loaded from: classes4.dex */
public class o2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154787d;

    /* renamed from: e */
    public String f154788e;

    /* renamed from: f */
    public OutputStream f154789f = null;

    /* renamed from: g */
    public final String f154790g;

    /* renamed from: h */
    public final String f154791h;

    /* renamed from: i */
    public final int f154792i;

    /* renamed from: m */
    public final boolean f154793m;

    /* renamed from: n */
    public final String f154794n;

    /* renamed from: o */
    public com.tencent.mm.modelbase.u0 f154795o;

    /* renamed from: p */
    public final q84 f154796p;

    public o2(q84 q84Var, String str, String str2, int i16, boolean z16, int i17, String str3) {
        this.f154788e = "";
        this.f154792i = -1;
        this.f154793m = true;
        this.f154794n = null;
        SnsMethodCalculate.markStartTimeMs("setMediaId", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        this.f154788e = str;
        SnsMethodCalculate.markEndTimeMs("setMediaId", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        this.f154796p = q84Var;
        this.f154793m = z16;
        this.f154792i = i17;
        this.f154794n = str3;
        String strD = f6.d(l4.ga(), str);
        this.f154790g = strD;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qv5();
        lVar.f66575b = new rv5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsdownload";
        lVar.f66577d = 208;
        lVar.f66578e = 96;
        lVar.f66579f = 1000000096;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154787d = oVarA;
        qv5 qv5Var = (qv5) oVarA.f66620a.f66594a;
        com.tencent.mm.plugin.sns.storage.g2 g2VarK1 = l4.mc().K1(str);
        g2VarK1 = g2VarK1 == null ? new com.tencent.mm.plugin.sns.storage.g2() : g2VarK1;
        g2VarK1.k(str);
        g2VarK1.j(0);
        l4.mc().C3(str, g2VarK1);
        if (z16) {
            this.f154791h = pw3.x0.c0(q84Var);
        } else {
            this.f154791h = pw3.x0.Y(q84Var);
        }
        com.tencent.mm.vfs.w6.v(strD);
        com.tencent.mm.vfs.w6.h(f6.d(l4.ga(), str) + this.f154791h);
        qv5Var.f408554f = str2;
        qv5Var.f408556h = 0;
        qv5Var.f408552d = 0;
        qv5Var.f408553e = 0;
        SnsMethodCalculate.markStartTimeMs("getDownType", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        SnsMethodCalculate.markEndTimeMs("getDownType", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        qv5Var.f408555g = i16;
    }

    public String K() {
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        String str = this.f154788e;
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        return str;
    }

    public int L() {
        SnsMethodCalculate.markStartTimeMs("getRequestDownloadType", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        SnsMethodCalculate.markEndTimeMs("getRequestDownloadType", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        return this.f154792i;
    }

    public final void M() {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        l4.Zb().C(this.f154794n);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
    }

    public final void N() throws IOException {
        SnsMethodCalculate.markStartTimeMs("releaseFileHandle", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        try {
            OutputStream outputStream = this.f154789f;
            if (outputStream != null) {
                outputStream.flush();
                this.f154789f.close();
                this.f154789f = null;
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsDownload", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("releaseFileHandle", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        this.f154795o = u0Var;
        int iDispatch = dispatch(sVar, this.f154787d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        return 208;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws IOException {
        boolean z16;
        int length;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        com.tencent.mm.modelbase.n nVar = (com.tencent.mm.modelbase.n) v0Var.getRespObj();
        rv5 rv5Var = (rv5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        int retCode = nVar.getRetCode();
        String str2 = this.f154794n;
        if (retCode != 0) {
            this.f154795o.onSceneEnd(i17, i18, str, this);
            l4.Zb().C(str2);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            return;
        }
        com.tencent.mm.plugin.sns.storage.g2 g2VarK1 = l4.mc().K1(K());
        int i19 = rv5Var.f409350e;
        if (i19 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsDownload", "error 1", null);
            M();
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            return;
        }
        nh5 nh5Var = rv5Var.f409351f;
        if (nh5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsDownload", "error 2", null);
            M();
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            return;
        }
        int i26 = rv5Var.f409349d;
        if (i26 < 0 || nh5Var.f405660f.f181696a.length + i26 > i19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsDownload", "error 3", null);
            M();
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            return;
        }
        if (i26 != g2VarK1.d()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsDownload", "error 4", null);
            M();
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            return;
        }
        byte[] bArrG = rv5Var.f409351f.f405660f.g();
        String str3 = this.f154790g;
        SnsMethodCalculate.markStartTimeMs("appendBuf", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        boolean zL0 = pw3.x0.l0(l4.fa());
        String str4 = this.f154791h;
        if (zL0) {
            try {
                try {
                    if (this.f154789f == null) {
                        com.tencent.mm.vfs.w6.v(str3);
                        this.f154789f = com.tencent.mm.vfs.w6.L(str3 + str4, false);
                    }
                    this.f154789f.write(bArrG);
                    N();
                    length = bArrG.length;
                    SnsMethodCalculate.markEndTimeMs("appendBuf", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
                    z16 = false;
                } catch (IOException e16) {
                    z16 = false;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsDownload", e16, "appendBuf failed: " + str4, new Object[0]);
                    N();
                    SnsMethodCalculate.markEndTimeMs("appendBuf", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
                    length = -1;
                }
            } catch (Throwable th6) {
                N();
                SnsMethodCalculate.markEndTimeMs("appendBuf", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
                throw th6;
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("appendBuf", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            z16 = false;
            length = 0;
        }
        if (length < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsDownload", "error 5", null);
            M();
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            return;
        }
        g2VarK1.j(g2VarK1.d() + length);
        int i27 = rv5Var.f409350e;
        SnsMethodCalculate.markStartTimeMs("setTotallen", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        g2VarK1.f156272g = i27;
        SnsMethodCalculate.markEndTimeMs("setTotallen", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        l4.mc().C3(K(), g2VarK1);
        SnsMethodCalculate.markStartTimeMs("isGetCompleted", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        if (g2VarK1.d() == g2VarK1.f() && g2VarK1.f() != 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isGetCompleted", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            q84 q84Var = this.f154796p;
            int i28 = this.f154792i;
            String strW = i28 == 1 ? pw3.x0.W(q84Var) : i28 == 10 ? pw3.x0.f0(q84Var) : i28 == 11 ? pw3.x0.P(q84Var) : pw3.x0.L(q84Var);
            String strD = f6.d(l4.ga(), K());
            com.tencent.mm.vfs.w6.h(strD + strW);
            com.tencent.mm.vfs.w6.Q(strD, str4, strW);
            if (this.f154793m) {
                com.tencent.mm.plugin.sns.storage.h2.v1(strD, strW, pw3.x0.g0(q84Var), l4.Ra());
            } else {
                String strW2 = pw3.x0.W(q84Var);
                if (!com.tencent.mm.vfs.w6.k(strD + strW2)) {
                    com.tencent.mm.plugin.sns.storage.h2.e1(strD, strW, strW2, l4.ob());
                }
                String strG0 = pw3.x0.g0(q84Var);
                if (!com.tencent.mm.vfs.w6.k(strD + strG0)) {
                    com.tencent.mm.plugin.sns.storage.h2.v1(strD, strW, strG0, l4.Ra());
                }
            }
            l4.Zb().C(str2);
            SnsMethodCalculate.markEndTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
            this.f154795o.onSceneEnd(i17, i18, str, this);
        } else {
            doScene(dispatcher(), this.f154795o);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        SnsMethodCalculate.markStartTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        SnsMethodCalculate.markEndTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        return 100;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        com.tencent.mm.modelbase.p1 p1Var = com.tencent.mm.modelbase.p1.EOk;
        SnsMethodCalculate.markEndTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.NetSceneSnsDownload");
        return p1Var;
    }
}
