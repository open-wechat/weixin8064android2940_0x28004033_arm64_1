package nt0;

import wq4.qy;
import wq4.ry;

/* loaded from: classes4.dex */
public class w9 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f314519d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f314520e;

    /* renamed from: f */
    public int f314521f = 0;

    /* renamed from: g */
    public int f314522g = 0;

    /* renamed from: i */
    public int f314524i = 0;

    /* renamed from: h */
    public int f314523h = 0;

    public w9(int i16, String str, String str2, String str3, String str4, String str5) {
        qy qyVar = new qy();
        qyVar.f408576d = i16;
        qyVar.f408578f = str;
        qyVar.f408580h = str2;
        qyVar.f408579g = str3;
        qyVar.f408584o = str4;
        qyVar.f408583n = str5;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = qyVar;
        lVar.f66575b = new ry();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkmobilesimtype";
        lVar.f66577d = c61.j.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f314519d = oVarA;
        oVarA.f66624e = 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetMobileSIMType", "Check scene[%d] IP[%s] IMEI[%s] IMSI[%s] uuid[%s] adid[%s]", Integer.valueOf(i16), qyVar.f408578f, qyVar.f408580h, qyVar.f408579g, qyVar.f408584o, qyVar.f408583n);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f314520e = u0Var;
        return dispatch(sVar, this.f314519d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return c61.j.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetMobileSIMType", "summerdiz NetSceneGetMobileSIMType onGYNetEnd netId[%d], errType[%d], errCode[%d], errMsg[%s]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            ry ryVar = (ry) this.f314519d.f66621b.f66604a;
            this.f314521f = ryVar.f409394g;
            int i19 = ryVar.f409393f;
            this.f314522g = i19;
            this.f314523h = ryVar.f409391d;
            this.f314524i = ryVar.f409392e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetMobileSIMType", "CheckMobileSIMTypeResp ProductType[%d] expiredTime[%d] flag[%d]", Integer.valueOf(i19), Integer.valueOf(ryVar.f409392e), Integer.valueOf(ryVar.f409394g));
        }
        this.f314520e.onSceneEnd(i17, i18, str, this);
    }
}
