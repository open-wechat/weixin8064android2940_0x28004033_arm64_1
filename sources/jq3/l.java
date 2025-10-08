package jq3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.o64;
import wq4.p64;
import wq4.yf5;

/* loaded from: classes8.dex */
public class l extends j {

    /* renamed from: f, reason: collision with root package name */
    public u0 f282269f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f282270g;

    public l(byte[] bArr, int i16, int i17, int i18, long j16, int i19, boolean z16, int i26) {
        super(bArr, i18, j16, i19, z16, i26);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o64();
        lVar.f66575b = new p64();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmqqshakemusic";
        lVar.f66577d = 5245;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f282270g = oVarA;
        o64 o64Var = (o64) oVarA.f66620a.f66594a;
        o64Var.f406339f = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        o64Var.f406337d = 0;
        o64Var.f406342i = z16 ? 1 : 0;
        o64Var.f406340g = i17;
        o64Var.f406341h = i16;
        o64Var.f406338e = i19 + "";
    }

    @Override // jq3.j
    public yf5 K() {
        return (p64) this.f282270g.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f282270g;
        o64 o64Var = (o64) oVar.f66620a.f66594a;
        m2.j("MicroMsg.NetSceneShakeMusicAndSing", "doScene id: %s, offset: %d, endFlag: %d\uff0c seq: %d\uff0c data length: %d", o64Var.f406338e, Integer.valueOf(o64Var.f406341h), Integer.valueOf(o64Var.f406342i), Integer.valueOf(o64Var.f406340g), Integer.valueOf(o64Var.f406339f.g().length));
        this.f282269f = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5245;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        p64 p64Var = (p64) this.f282270g.f66621b.f66604a;
        m2.j("MicroMsg.NetSceneShakeMusicAndSing", "errType: %d, errCode: %d, errMsg: %s, rep: appId: %s\uff0c endFlag: %d, maxPacketSize: %d, interval: %d, music size: %d", Integer.valueOf(i17), Integer.valueOf(i18), str, p64Var.f407152h, Integer.valueOf(p64Var.f407151g), Integer.valueOf(p64Var.f407150f), Integer.valueOf(p64Var.f407149e), Integer.valueOf(p64Var.f407153i.size()));
        if (i17 == 0 && i18 == 0 && p64Var.f407151g == 1) {
            this.f282265d = true;
        }
        this.f282269f.onSceneEnd(i17, i18, str, this);
    }
}
