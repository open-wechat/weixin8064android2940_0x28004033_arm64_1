package com.tencent.mm.pluginsdk.model.app;

import android.os.Handler;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;
import wq4.mg6;
import wq4.ng6;

/* loaded from: classes7.dex */
public class s4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final int f178840d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f178841e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f178842f;

    /* renamed from: g */
    public final String f178843g;

    /* renamed from: h */
    public final d f178844h;

    /* renamed from: i */
    public long f178845i;

    /* renamed from: n */
    public boolean f178847n;

    /* renamed from: m */
    public final boolean f178846m = true;

    /* renamed from: o */
    public final Handler f178848o = new r4(this, null);

    /* renamed from: p */
    public long f178849p = 0;

    /* renamed from: q */
    public String f178850q = "";

    /* renamed from: r */
    public final dm.j f178851r = new q4(this);

    public s4(String str, d dVar) {
        this.f178840d = 8192;
        dVar.field_offset = 0L;
        dVar.field_isUpload = true;
        L(true);
        dVar.field_status = 101;
        dVar.field_netTimes = 0L;
        this.f178843g = str;
        this.f178844h = dVar;
        if (com.tencent.mm.sdk.platformtools.w4.A(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            this.f178840d = 32768;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mg6();
        lVar.f66575b = new ng6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadappattach";
        lVar.f66577d = 220;
        lVar.f66578e = 105;
        lVar.f66579f = 1000000105;
        this.f178841e = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttachForHandOff", "summerbig new NetSceneUploadAppAttachForHandOff stack[%s]", new com.tencent.mm.sdk.platformtools.c4());
    }

    public static d K(AbsHandOffFile absHandOffFile) {
        d dVar = new d();
        dVar.field_totalLen = absHandOffFile.getSize();
        dVar.field_fileFullPath = absHandOffFile.getFullPath();
        dVar.field_sdkVer = 0L;
        dVar.field_appId = "";
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        dVar.field_clientAppDataId = sb6.toString();
        dVar.field_type = 0L;
        dVar.field_status = 200L;
        dVar.field_isUpload = true;
        dVar.field_createTime = kc.a();
        dVar.field_lastModifyTime = kc.e();
        dVar.field_mediaSvrId = "" + System.currentTimeMillis();
        dVar.field_isUseCdn = 0;
        return dVar;
    }

    public final int L(boolean z16) {
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(z16);
        sb6.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        return 101;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ba  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r31, com.tencent.mm.modelbase.u0 r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.s4.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 220;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19;
        Handler handler = this.f178848o;
        if (i17 == 3 && i18 == -1 && !x8.K0(this.f178850q)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttachForHandOff", "cdntra using cdn trans,  wait cdn service callback! clientid:%s", this.f178850q);
            this.f178847n = false;
            handler.removeMessages(1);
            return;
        }
        String str2 = this.f178843g;
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttachForHandOff", "onGYNetEnd : errType = " + i17 + ", errCode = " + i18, null);
            this.f178847n = false;
            handler.removeMessages(1);
            ((mx2.i) bv4.n0.c(mx2.i.class)).gh(str2, "");
            return;
        }
        ng6 ng6Var = (ng6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        String str3 = ng6Var.f405642d;
        d dVar = this.f178844h;
        if (str3 != null && (!str3.equals(dVar.field_appId) || !ng6Var.f405644f.equals(dVar.field_clientAppDataId))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttachForHandOff", "argument is not consistent", null);
            this.f178847n = false;
            handler.removeMessages(1);
            ((mx2.i) bv4.n0.c(mx2.i.class)).gh(str2, "");
            return;
        }
        int i26 = ng6Var.f405646h;
        if (i26 >= 0) {
            long j16 = i26;
            long j17 = dVar.field_totalLen;
            if (j16 == j17 && (i19 = ng6Var.f405647i) >= 0 && i19 <= j17) {
                dVar.field_offset = i19;
                dVar.field_mediaSvrId = t0.b(ng6Var.f405643e) ? ng6Var.f405643e : "";
                if (dVar.field_status == 105) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttachForHandOff", "onGYNetEnd STATUS PAUSE [" + dVar.field_mediaSvrId + "," + dVar.field_offset + "] ", null);
                    this.f178847n = false;
                    handler.removeMessages(1);
                    return;
                }
                long j18 = dVar.field_offset;
                if (j18 != dVar.field_totalLen) {
                    this.f178845i = j18;
                } else {
                    if (x8.K0(dVar.field_mediaSvrId)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttachForHandOff", "finish upload but mediaid == null!", null);
                        this.f178847n = false;
                        handler.removeMessages(1);
                        ((mx2.i) bv4.n0.c(mx2.i.class)).gh(str2, "");
                        return;
                    }
                    dVar.field_status = 199L;
                }
                if (dVar.field_status == 199) {
                    this.f178847n = false;
                    handler.removeMessages(1);
                    ((mx2.i) bv4.n0.c(mx2.i.class)).x6(str2, dVar.field_appId, (int) dVar.field_sdkVer, dVar.field_mediaSvrId);
                    return;
                } else {
                    if (doScene(dispatcher(), this.f178842f) < 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttachForHandOff", "onGYNetEnd : doScene fail", null);
                        this.f178847n = false;
                        handler.removeMessages(1);
                        ((mx2.i) bv4.n0.c(mx2.i.class)).gh(str2, "");
                        return;
                    }
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttachForHandOff", "dataLen, startPos or totalLen is incorrect", null);
        this.f178847n = false;
        handler.removeMessages(1);
        ((mx2.i) bv4.n0.c(mx2.i.class)).gh(str2, "");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3200;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }
}
