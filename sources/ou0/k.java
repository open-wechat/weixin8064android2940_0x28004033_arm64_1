package ou0;

import com.tencent.mm.feature.emoji.api.w6;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.dt3;
import wq4.et3;

/* loaded from: classes2.dex */
public class k extends n1 implements l0, w6 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f322477d;

    /* renamed from: e, reason: collision with root package name */
    public final o f322478e;

    /* renamed from: f, reason: collision with root package name */
    public Object f322479f;

    public k(String str) {
        l lVar = new l();
        lVar.f66574a = new dt3();
        lVar.f66575b = new et3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/jumpemotiondetail";
        lVar.f66577d = i31.i.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f322478e = oVarA;
        ((dt3) oVarA.f66620a.f66594a).f397622d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f322477d = u0Var;
        return dispatch(sVar, this.f322478e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i31.i.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f322477d.onSceneEnd(i17, i18, str, this);
    }
}
