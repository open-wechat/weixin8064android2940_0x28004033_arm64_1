package jz1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import wq4.v13;
import wq4.w13;
import wq4.x13;

/* loaded from: classes11.dex */
public class a0 extends a implements l0, b {

    /* renamed from: d */
    public u0 f284816d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f284817e;

    /* renamed from: f */
    public long f284818f = -1;

    /* renamed from: g */
    public float f284819g = 0.5f;

    /* renamed from: h */
    public byte[] f284820h = null;

    /* renamed from: i */
    public byte[] f284821i = null;

    public a0(int i16, int i17, String str, String str2, byte[] bArr, v13 v13Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new w13();
        lVar.f66575b = new x13();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getbioconfig";
        lVar.f66577d = TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284817e = oVarA;
        w13 w13Var = (w13) oVarA.f66620a.f66594a;
        w13Var.f413059d = 1;
        w13Var.f413060e = i16;
        w13Var.f413063h = i17;
        w13Var.f413064i = str;
        w13Var.f413065m = str2;
        w13Var.f413066n = com.tencent.mm.protobuf.g.b(bArr);
        w13Var.f413067o = com.tencent.mm.protobuf.g.b(v13Var.toByteArrayOrNull());
    }

    @Override // jz1.b
    public float c() {
        float f16 = this.f284819g;
        if (f16 <= 0.0f || f16 > 1.0f) {
            this.f284819g = 0.5f;
        }
        return this.f284819g;
    }

    @Override // jz1.b
    public byte[] d() {
        return this.f284820h;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284816d = u0Var;
        return dispatch(sVar, this.f284817e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION;
    }

    @Override // jz1.b
    public long h() {
        return this.f284818f;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        x13 x13Var = (x13) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            long j16 = x13Var.f413910d;
            this.f284818f = j16;
            com.tencent.mm.protobuf.g gVar = x13Var.f413911e;
            if (gVar != null) {
                this.f284820h = gVar.f181696a;
            }
            this.f284819g = x13Var.f413915i;
            com.tencent.mm.protobuf.g gVar2 = x13Var.f413914h;
            if (gVar2 != null) {
                this.f284821i = gVar2.f181696a;
            }
            m2.j("MicroMsg.NetSceneGetBioConfig", "carson logic bioId:%s Config is:%s ratio:%s", Long.valueOf(j16), this.f284820h, Float.valueOf(this.f284819g));
        }
        u0 u0Var = this.f284816d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // jz1.b
    public byte[] r() {
        return this.f284821i;
    }
}
