package wb4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.vq2;
import wq4.wq2;

/* loaded from: classes2.dex */
public final class k extends n1 implements l0 {

    /* renamed from: d */
    public final String f390409d;

    /* renamed from: e */
    public final o f390410e;

    /* renamed from: f */
    public u0 f390411f;

    /* renamed from: g */
    public int f390412g;

    /* renamed from: h */
    public byte[] f390413h;

    /* renamed from: i */
    public long f390414i;

    public k(String finderUserName, String inputText) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(inputText, "inputText");
        this.f390409d = inputText;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findertexttospeech";
        lVar.f66577d = 5207;
        vq2 vq2Var = new vq2();
        vq2Var.set(2, finderUserName);
        vq2Var.set(3, inputText);
        lVar.f66574a = vq2Var;
        lVar.f66575b = new wq2();
        this.f390410e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.NetSceneFinderTextToSpeech", "doScene", null);
        this.f390411f = u0Var;
        return dispatch(sVar, this.f390410e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5207;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneFinderTextToSpeech", "onGYNetEnd, errType:" + i17 + ", errCode:" + i18, null);
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneFinderTextToSpeech", "onGYNetEnd error", null);
        }
        com.tencent.mm.protobuf.f fVar = this.f390410e.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderTextToSpeechResp");
        wq2 wq2Var = (wq2) fVar;
        com.tencent.mm.protobuf.g byteString = wq2Var.getByteString(1);
        this.f390413h = byteString != null ? byteString.f181696a : null;
        this.f390414i = wq2Var.getLong(2);
        u0 u0Var = this.f390411f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
