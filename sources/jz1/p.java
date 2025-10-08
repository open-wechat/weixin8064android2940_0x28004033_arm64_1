package jz1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.c25;
import wq4.hs6;
import wq4.kk0;
import wq4.lk0;
import wq4.nh5;
import wq4.v13;

/* loaded from: classes7.dex */
public class p extends a implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f284848d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f284849e;

    /* renamed from: h, reason: collision with root package name */
    public String f284852h;

    /* renamed from: i, reason: collision with root package name */
    public String f284853i;

    /* renamed from: p, reason: collision with root package name */
    public float f284857p;

    /* renamed from: q, reason: collision with root package name */
    public int f284858q;

    /* renamed from: r, reason: collision with root package name */
    public String f284859r;

    /* renamed from: s, reason: collision with root package name */
    public String f284860s;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f284850f = null;

    /* renamed from: g, reason: collision with root package name */
    public c25 f284851g = null;

    /* renamed from: m, reason: collision with root package name */
    public String f284854m = null;

    /* renamed from: n, reason: collision with root package name */
    public String f284855n = null;

    /* renamed from: o, reason: collision with root package name */
    public String f284856o = null;

    /* renamed from: t, reason: collision with root package name */
    public float f284861t = 0.0f;

    /* renamed from: u, reason: collision with root package name */
    public String f284862u = "";

    /* renamed from: v, reason: collision with root package name */
    public String f284863v = "";

    /* renamed from: w, reason: collision with root package name */
    public c25 f284864w = null;

    /* renamed from: x, reason: collision with root package name */
    public String f284865x = "";

    public p(String str, String str2, int i16, boolean z16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kk0();
        lVar.f66575b = new lk0();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/faceidentifyprepage";
        lVar.f66577d = 1147;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284849e = oVarA;
        v13 v13Var = new v13();
        v13Var.f412153d = i17;
        kk0 kk0Var = (kk0) oVarA.f66620a.f66594a;
        kk0Var.f403192d = str;
        kk0Var.f403193e = str2;
        kk0Var.f403195g = i16;
        kk0Var.f403197i = com.tencent.mm.protobuf.g.b(v13Var.toByteArrayOrNull());
        if (!z16) {
            kk0Var.f403194f = 7;
        }
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            kk0Var.f403196h = new com.tencent.mm.protobuf.g(hs6Var.toByteArray());
        } catch (Throwable unused) {
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284848d = u0Var;
        return dispatch(sVar, this.f284849e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1147;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneFaceGetConfirmPageInfo", "errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        lk0 lk0Var = (lk0) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (lk0Var != null) {
            this.f284850f = lk0Var.f404117d;
            this.f284851g = lk0Var.f404118e;
            this.f284854m = lk0Var.f404120g;
            this.f284855n = lk0Var.f404121h;
            this.f284856o = lk0Var.f404122i;
            float f16 = lk0Var.f404123m;
            this.f284857p = f16;
            this.f284858q = lk0Var.f404124n;
            this.f284859r = lk0Var.f404125o;
            this.f284852h = lk0Var.f404126p;
            this.f284853i = lk0Var.f404119f;
            this.f284861t = lk0Var.f404127q;
            this.f284862u = lk0Var.f404128r;
            this.f284863v = lk0Var.f404129s;
            this.f284865x = lk0Var.f404131u;
            this.f284864w = lk0Var.f404132v;
            this.f284860s = lk0Var.f404133w;
            m2.j("MicroMsg.NetSceneFaceGetConfirmPageInfo", "Light threshold is %f check_alive_type:%d faceRatio:%f errorTip:%s identifyId:%s", Float.valueOf(f16), Integer.valueOf(this.f284858q), Float.valueOf(this.f284861t), this.f284862u, this.f284863v);
            u0 u0Var = this.f284848d;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
            }
        }
    }

    public String toString() {
        return "NetSceneFaceGetConfirmPageInfo{callback=" + this.f284848d + ", rr=" + this.f284849e + ", mFaceConfirmInfoList=" + this.f284850f + ", mPromptButtonInfo=" + this.f284851g + ", bizHeadUrl='" + this.f284852h + "', bizNickName='" + this.f284853i + "', mHeaderPrompt='" + this.f284854m + "', mFeedbackUrl='" + this.f284855n + "', mComplainUrl='" + this.f284856o + "', mLight_threshold=" + this.f284857p + ", check_alive_type=" + this.f284858q + ", business_tips='" + this.f284859r + "', faceRatio=" + this.f284861t + ", errorTip='" + this.f284862u + "', identifyId='" + this.f284863v + "'}";
    }
}
