package pm3;

import android.util.Base64;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.e10;
import wq4.j10;
import wq4.l10;
import wq4.mm;
import wq4.nm;

/* loaded from: classes9.dex */
public final class c extends n1 implements l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final b f328895f = new b(null);

    /* renamed from: d, reason: collision with root package name */
    public u0 f328896d;

    /* renamed from: e, reason: collision with root package name */
    public final o f328897e;

    public c() {
        l lVar = new l();
        lVar.f66574a = new mm();
        lVar.f66575b = new nm();
        lVar.f66576c = "/cgi-bin/mmiot-bin/mmiot/mmiot_build_device_secure_channel";
        lVar.f66577d = 5043;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f328897e = lVar.a();
    }

    public final com.tencent.mm.protobuf.g K(String base64) {
        kotlin.jvm.internal.o.g(base64, "base64");
        try {
            return new com.tencent.mm.protobuf.g(Base64.decode(base64, 0));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.Rtos.NetSceneBuildDeviceSecureChannel", "decodeBase64.:%s", c4.c(e16));
            return null;
        }
    }

    public final nm L() {
        o oVar = this.f328897e;
        if (oVar != null) {
            kotlin.jvm.internal.o.d(oVar);
            if (oVar.f66621b.f66604a != null) {
                kotlin.jvm.internal.o.d(oVar);
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BuildDeviceSecureChannelResp");
                return (nm) fVar;
            }
        }
        return null;
    }

    public final void M(a handShakeBody) {
        kotlin.jvm.internal.o.g(handShakeBody, "handShakeBody");
        o oVar = this.f328897e;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66620a.f66594a : null;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BuildDeviceSecureChannelReq");
        mm mmVar = (mm) fVar;
        mmVar.f405018g = handShakeBody.f328885a;
        j10 j10Var = new j10();
        j10Var.f402028d = K(handShakeBody.f328886b);
        j10Var.f402030f = K(handShakeBody.f328887c);
        j10Var.f402031g = K(handShakeBody.f328888d);
        mmVar.f405015d = j10Var;
        l10 l10Var = new l10();
        l10Var.f403648d = K(handShakeBody.f328889e);
        mmVar.f405016e = l10Var;
        e10 e10Var = new e10();
        e10Var.f397829d = K(handShakeBody.f328890f);
        e10Var.f397830e = K(handShakeBody.f328891g);
        e10Var.f397831f = handShakeBody.f328892h;
        e10Var.f397833h = handShakeBody.f328894j;
        e10Var.f397832g = handShakeBody.f328893i;
        mmVar.f405017f = e10Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f328896d = u0Var;
        return dispatch(sVar, this.f328897e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5043;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Rtos.NetSceneBuildDeviceSecureChannel", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + ' ' + str, null);
        u0 u0Var = this.f328896d;
        kotlin.jvm.internal.o.d(u0Var);
        u0Var.onSceneEnd(i17, i18, str, this);
    }
}
