package ag4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.jg;
import wq4.kg;

/* loaded from: classes4.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f3184d;

    /* renamed from: e, reason: collision with root package name */
    public final o f3185e;

    /* renamed from: f, reason: collision with root package name */
    public kg f3186f;

    public g(String str, String str2, String str3, String str4, String str5, int i16) {
        l lVar = new l();
        lVar.f66574a = new jg();
        lVar.f66575b = new kg();
        lVar.f66577d = 1986;
        lVar.f66576c = "/cgi-bin/mmpay-bin/bindecard";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f3185e = oVarA;
        jg jgVar = (jg) oVarA.f66620a.f66594a;
        jgVar.f402346d = str;
        jgVar.f402347e = str2;
        jgVar.f402348f = str3;
        jgVar.f402349g = str4;
        jgVar.f402350h = i16;
        m2.j("MicroMsg.NetSceneBindECard", "cardType: %s, reqSerial: %s, openScene: %s, verifyCode: %s, bindToken: %s", str, str2, Integer.valueOf(i16), str3, str4);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f3184d = u0Var;
        return dispatch(sVar, this.f3185e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1986;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBindECard", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        kg kgVar = (kg) ((o) v0Var).f66621b.f66604a;
        this.f3186f = kgVar;
        m2.j("MicroMsg.NetSceneBindECard", "ret_code: %d, ret_msg: %s", Integer.valueOf(kgVar.f403089d), this.f3186f.f403090e);
        u0 u0Var = this.f3184d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
