package uc3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.e60;
import wq4.f60;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f372116d;

    /* renamed from: e, reason: collision with root package name */
    public final o f372117e;

    public a(int i16) {
        l lVar = new l();
        lVar.f66574a = new e60();
        lVar.f66575b = new f60();
        lVar.f66576c = "/cgi-bin/mmpay-bin/cpucardgetconfig2";
        lVar.f66577d = 1561;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f372117e = oVarA;
        ((e60) oVarA.f66620a.f66594a).f397960d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f372116d = u0Var;
        return dispatch(sVar, this.f372117e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1561;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f372116d.onSceneEnd(i17, i18, str, this);
    }
}
