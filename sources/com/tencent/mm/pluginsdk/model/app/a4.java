package com.tencent.mm.pluginsdk.model.app;

import wq4.cp5;
import wq4.dp5;

/* loaded from: classes4.dex */
public class a4 extends p3 {
    public a4(String str, int i16, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cp5();
        lVar.f66575b = new dp5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/setappsetting";
        lVar.f66577d = 396;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f178777d = oVarA;
        cp5 cp5Var = (cp5) oVarA.f66620a.f66594a;
        cp5Var.f396634d = str;
        cp5Var.f396635e = i16;
        cp5Var.f396636f = str2;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public void a(byte[] bArr) {
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSetAppSetting", "buf is null", null);
            return;
        }
        try {
            this.f178777d.f66621b.fromProtoBuf(bArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSetAppSetting", "parse error: " + e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSetAppSetting", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public int b() {
        return 2;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public byte[] c() {
        try {
            return ((com.tencent.mm.modelbase.m) this.f178777d.getReqObj()).toProtoBuf();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSetAppSetting", "toProtBuf failed: " + e16.getMessage(), null);
            return null;
        }
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        dp5 dp5Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSetAppSetting", "errType = " + i17 + ", errCode = " + i18, null);
        if (i17 == 0 && i17 == 0 && (dp5Var = (dp5) this.f178777d.f66621b.f66604a) != null) {
            ((cs.a) rd3.e.a()).getClass();
            z zVarSa = qd3.p.sa();
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str2 = dp5Var.f397480d;
            ((cs.c) i0Var).getClass();
            m mVarI = w.i(str2, false, false);
            if (mVarI != null) {
                mVarI.field_authFlag = dp5Var.f397481e;
                zVarSa.update(mVarI, new String[0]);
            }
        }
    }
}
