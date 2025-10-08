package gz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.qu3;
import wq4.ru3;

/* loaded from: classes2.dex */
public class i extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f257167d;

    /* renamed from: e, reason: collision with root package name */
    public final o f257168e;

    public i(String str) {
        l lVar = new l();
        qu3 qu3Var = new qu3();
        ru3 ru3Var = new ru3();
        lVar.f66574a = qu3Var;
        lVar.f66575b = ru3Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/extdeviceloginconfirmcancel";
        lVar.f66577d = 973;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        qu3Var.f408500d = str;
        this.f257168e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f257167d = u0Var;
        return dispatch(sVar, this.f257168e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 973;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f257167d.onSceneEnd(i17, i18, str, this);
    }
}
