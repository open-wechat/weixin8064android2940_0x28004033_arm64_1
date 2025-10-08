package dv0;

import com.tencent.mm.sdk.platformtools.x8;
import tq4.oh;

/* loaded from: classes11.dex */
public final class p0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f216398d;

    /* renamed from: e */
    public com.tencent.mm.network.v0 f216399e;

    /* renamed from: f */
    public final long f216400f;

    /* renamed from: g */
    public final byte[] f216401g;

    /* renamed from: h */
    public final int f216402h;

    public p0(long j16, byte[] bArr) {
        this.f216400f = -1L;
        this.f216402h = 0;
        this.f216400f = j16;
        this.f216401g = bArr;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        byte[] bArr = this.f216401g;
        if (x8.M0(bArr)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneNotifyData", "dkpush %s", "get keyBuf failed");
            return -1;
        }
        int i16 = this.f216402h;
        if (i16 == 0) {
            this.f216399e = new n0();
        } else {
            o0 o0Var = new o0();
            this.f216399e = o0Var;
            o0Var.f216393c = i16;
        }
        long j16 = this.f216400f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNotifyData", "doScene now:%d buf:%s", Long.valueOf(j16), x8.k(bArr, 0, 0));
        ((oh) this.f216399e.getReqObj()).f366648b = j16;
        ((oh) this.f216399e.getReqObj()).f366647a = bArr;
        this.f216398d = u0Var;
        return dispatch(sVar, this.f216399e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 268369922;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNotifyData", "onGYNetEnd [%d,%d] %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f216398d.onSceneEnd(i17, i18, str, this);
    }

    public p0(long j16, byte[] bArr, int i16) {
        this.f216400f = -1L;
        this.f216402h = 0;
        this.f216400f = j16;
        this.f216401g = bArr;
        this.f216402h = i16;
    }
}
