package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.bc3;
import wq4.cc3;

/* loaded from: classes7.dex */
public class o0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f67243d;

    /* renamed from: e */
    public final String f67244e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f67245f;

    public o0(String str) {
        this.f67244e = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bc3();
        lVar.f66575b = new cc3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getprofile";
        lVar.f66577d = 302;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67243d = oVarA;
        ((bc3) oVarA.f66620a.f66594a).f395450d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        if (x8.K0(this.f67244e)) {
            m2.e("MicroMsg.NetSceneGetProfile", "null or empty username", null);
            return -1;
        }
        this.f67245f = u0Var;
        return dispatch(sVar, this.f67243d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 302;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05b7  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r23, int r24, int r25, java.lang.String r26, com.tencent.mm.network.v0 r27, byte[] r28) {
        /*
            Method dump skipped, instructions count: 1503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelsimple.o0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
