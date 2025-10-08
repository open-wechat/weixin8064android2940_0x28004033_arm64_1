package vz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.ac;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import tq4.bi;
import wq4.j86;
import wq4.k86;
import yy0.j1;

/* loaded from: classes4.dex */
public class e0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f387235d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f387236e;

    public e0(int i16, int i17, String str) throws IOException {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new j86();
        lVar.f66575b = new k86();
        lVar.f66576c = "/cgi-bin/micromsg-bin/thirdappverify";
        lVar.f66577d = ac.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f387236e = oVarA;
        com.tencent.mm.modelbase.m mVar = oVarA.f66620a;
        com.tencent.mm.protobuf.f fVar = mVar.f66594a;
        ((j86) fVar).f402181d = str;
        ((j86) fVar).f402182e = i17;
        ((j86) fVar).f402183f = k2.d();
        byte[] bArrR0 = x8.r0();
        ((j86) mVar.f66594a).f402184g = j1.a(bArrR0);
        oVarA.setRsaInfo(bi.a());
        oVarA.f66624e = 1;
        oVarA.getReqObj().setPassKey(bArrR0);
        oVarA.getReqObj().setSceneStatus(i16);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f387235d = u0Var;
        return dispatch(sVar, this.f387236e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return ac.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneVerifyThirdApp", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f387235d.onSceneEnd(i17, i18, str, this);
    }
}
