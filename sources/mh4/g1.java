package mh4;

import android.graphics.Bitmap;
import wq4.ae3;
import wq4.be3;

/* loaded from: classes9.dex */
public class g1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f305152d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f305153e;

    /* renamed from: f */
    public final ae3 f305154f;

    /* renamed from: g */
    public be3 f305155g;

    /* renamed from: h */
    public final int f305156h;

    /* renamed from: i */
    public Bitmap f305157i = null;

    public g1(ae3 ae3Var, int i16) {
        this.f305156h = -1;
        this.f305154f = ae3Var;
        this.f305156h = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4614;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchshare";
        lVar.f66574a = ae3Var;
        lVar.f66575b = new be3();
        this.f305153e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305152d = u0Var;
        return dispatch(sVar, this.f305153e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4614;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneGetSearchShare", "onGYNetEnd errType:%s errCode:%s errMsg:%s", objArr);
        this.f305155g = (be3) this.f305153e.f66621b.f66604a;
        com.tencent.mm.modelbase.u0 u0Var = this.f305152d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
