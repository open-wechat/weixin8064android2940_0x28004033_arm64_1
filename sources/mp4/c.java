package mp4;

import ap4.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.et4;
import wq4.ft4;
import wq4.gt4;
import wq4.kd;

/* loaded from: classes7.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f306159d;

    /* renamed from: e, reason: collision with root package name */
    public final o f306160e;

    /* renamed from: f, reason: collision with root package name */
    public final b f306161f;

    public c(String str, gt4 gt4Var, int i16, byte[] bArr, b bVar, int i17) {
        l lVar = new l();
        lVar.f66574a = new et4();
        lVar.f66575b = new ft4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/parallelupload";
        lVar.f66577d = 3784;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        if (i17 > 0) {
            lVar.f66582i = i17;
            m2.j("MicroMsg.NetSceneCGIParallelUpload", "set timeout %s", Integer.valueOf(i17));
        }
        o oVarA = lVar.a();
        this.f306160e = oVarA;
        et4 et4Var = (et4) oVarA.f66620a.f66594a;
        et4Var.f398501d = str;
        et4Var.f398502e = gt4Var;
        et4Var.f398503f = i16;
        et4Var.f398504g = new g(bArr, 0, bArr.length);
        this.f306161f = bVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f306159d = u0Var;
        return dispatch(sVar, this.f306160e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3784;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f306159d.onSceneEnd(i17, i18, str, this);
        b bVar = this.f306161f;
        if (4 != i17 && (i17 != 0 || i18 != 0)) {
            m2.e("MicroMsg.NetSceneCGIParallelUpload", "onSceneEnd errType = " + i17 + ", errCode = " + i18 + ", errMsg:" + str, null);
            ((i) bVar).a(false, i18, null);
            return;
        }
        ft4 ft4Var = (ft4) ((o) v0Var).f66621b.f66604a;
        kd baseResponse = ft4Var.getBaseResponse();
        if (baseResponse != null && baseResponse.f403044d == 0) {
            ((i) bVar).a(true, 0, ft4Var);
            return;
        }
        if (baseResponse != null) {
            i18 = baseResponse.f403044d;
        }
        ((i) bVar).a(false, i18, null);
    }
}
