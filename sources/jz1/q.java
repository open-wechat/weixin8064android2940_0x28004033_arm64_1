package jz1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.mk0;
import wq4.nh5;
import wq4.nk0;
import wq4.v13;

/* loaded from: classes8.dex */
public class q extends a implements l0, c {

    /* renamed from: d, reason: collision with root package name */
    public u0 f284866d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f284867e;

    /* renamed from: f, reason: collision with root package name */
    public String f284868f = null;

    /* renamed from: g, reason: collision with root package name */
    public String f284869g = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f284870h = false;

    public q(long j16, String str, String str2, String str3, String str4, int i16, float f16, int i17, boolean z16, int i18) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mk0();
        lVar.f66575b = new nk0();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/faceidentify";
        lVar.f66577d = 1080;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284867e = oVarA;
        v13 v13Var = new v13();
        v13Var.f412153d = i18;
        mk0 mk0Var = (mk0) oVarA.f66620a.f66594a;
        mk0Var.f404956d = str;
        mk0Var.f404957e = j16;
        mk0Var.f404958f = str2;
        mk0Var.f404960h = str3;
        mk0Var.f404959g = str4;
        mk0Var.f404963n = i16;
        mk0Var.f404964o = f16;
        mk0Var.f404965p = i17;
        mk0Var.f404967r = com.tencent.mm.protobuf.g.b(v13Var.toByteArrayOrNull());
        if (!z16) {
            mk0Var.f404961i = 7;
        }
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            mk0Var.f404966q = new com.tencent.mm.protobuf.g(hs6Var.toByteArray());
        } catch (Throwable unused) {
        }
        m2.j("MicroMsg.NetSceneFaceVerifyFace", "NetSceneFacePicThirdVerifyFace, checkAliveType: %s  ,light:%f ,upload_video:%d  appid:%s  bioid:%s json_str:%s picture_cdn_id:%s cdnAesKey:%s uploadVideo:%s", Integer.valueOf(i16), Float.valueOf(f16), Integer.valueOf(i17), str, Long.valueOf(j16), str2, str3, str4, Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284866d = u0Var;
        return dispatch(sVar, this.f284867e, this);
    }

    @Override // jz1.c
    public boolean f() {
        return this.f284870h;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1080;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneFaceVerifyFace", "NetSceneFacePicThirdVerifyFace errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        nk0 nk0Var = (nk0) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        m2.j("MicroMsg.NetSceneFaceVerifyFace", "identity_id: %s canRetry:%b tip:%s bizName:%s", nk0Var.f405712d, Boolean.valueOf(nk0Var.f405713e), nk0Var.f405715g, nk0Var.f405714f);
        this.f284868f = nk0Var.f405712d;
        this.f284870h = nk0Var.f405713e;
        this.f284869g = nk0Var.f405715g;
        u0 u0Var = this.f284866d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // jz1.c
    public String p() {
        return this.f284868f;
    }
}
