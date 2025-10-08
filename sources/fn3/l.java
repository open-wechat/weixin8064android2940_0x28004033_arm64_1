package fn3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.ak;
import wq4.zj;

/* loaded from: classes4.dex */
public class l extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f232228d;

    /* renamed from: e */
    public final String f232229e;

    /* renamed from: f */
    public u0 f232230f;

    public l(int i16, int i17, String str, byte[] bArr, int i18) {
        this.f232229e = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 2693;
        zj zjVar = new zj();
        zjVar.f416048d = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        zjVar.f416051g = str;
        zjVar.f416050f = i16;
        zjVar.f416049e = i17;
        zjVar.f416052h = i18;
        lVar.f66574a = zjVar;
        lVar.f66576c = "/cgi-bin/mmpay-bin/ocrgetbankcardinfo";
        lVar.f66575b = new ak();
        lVar.f66588o = 2;
        this.f232228d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f232230f = u0Var;
        return dispatch(sVar, this.f232228d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2693;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f232230f.onSceneEnd(i17, i18, str, this);
    }
}
