package ha1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.auth.i3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import wq4.is3;
import wq4.j17;

/* loaded from: classes8.dex */
public final class g extends n1 implements l0 {

    /* renamed from: d */
    public final o f260230d;

    /* renamed from: e */
    public u0 f260231e;

    /* renamed from: f */
    public final f f260232f;

    public g(String str, String str2, String str3, int i16, int i17, int i18, int i19, c cVar, String str4, int i26, boolean z16, boolean z17, f fVar) {
        long jC;
        m2.j("MicroMsg.NetSceneJSOperateWxData", "<init> hash[%d] appId [%s], data [%s], grantScope [%s], versionType [%d], opt [%d], extScene [%d]  sessionId [%s]  avatarOpt [%d] routeType[%s]", Integer.valueOf(hashCode()), str, str2, str3, Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i19), str4, Integer.valueOf(i26), cVar);
        o oVarA = d.a(cVar).a();
        this.f260230d = oVarA;
        is3 is3Var = (is3) oVarA.f66620a.f66594a;
        is3Var.f401843d = str;
        is3Var.f401844e = new com.tencent.mm.protobuf.g(str2.getBytes() == null ? new byte[0] : str2.getBytes());
        is3Var.f401845f = str3;
        is3Var.f401847h = i16;
        is3Var.f401846g = i18;
        is3Var.f401849m = i17;
        is3Var.f401851o = i26;
        is3Var.f401850n = str4;
        is3Var.f401852p = z16;
        is3Var.f401853q = z17;
        j17 j17Var = new j17();
        is3Var.f401848i = j17Var;
        if (a3.q()) {
            try {
                jC = kc.c();
            } catch (Exception unused) {
                jC = -1;
            }
        } else {
            jC = kc.b();
        }
        j17Var.f402038g = jC;
        if (i19 > 0) {
            is3Var.f401848i.f402036e = i19;
        }
        this.f260232f = fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        Integer numValueOf = Integer.valueOf(hashCode());
        o oVar = this.f260230d;
        m2.j("MicroMsg.NetSceneJSOperateWxData", "doScene hash=%d, funcid=%d", numValueOf, Integer.valueOf(oVar.f66623d));
        this.f260231e = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1133;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneJSOperateWxData", "onGYNetEnd, hash[%d] errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(hashCode()), Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f260231e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        f fVar = this.f260232f;
        if (fVar != null) {
            ((i3) fVar).a(i17, i18, str, this);
        }
    }
}
