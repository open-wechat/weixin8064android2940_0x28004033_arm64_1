package nz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.he4;
import wq4.ie4;

/* loaded from: classes.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public final o f315594d;

    /* renamed from: e */
    public u0 f315595e;

    /* renamed from: f */
    public final LinkedList f315596f;

    public e(LinkedList linkedList) {
        this.f315596f = new LinkedList();
        l lVar = new l();
        lVar.f66574a = new he4();
        lVar.f66575b = new ie4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/modifycontactlabellist";
        lVar.f66577d = 638;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f315594d = lVar.a();
        this.f315596f = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f315595e = u0Var;
        o oVar = this.f315594d;
        he4 he4Var = (he4) oVar.f66620a.f66594a;
        LinkedList linkedList = this.f315596f;
        he4Var.f400749e = linkedList;
        he4Var.f400748d = linkedList.size();
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 638;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f315595e.onSceneEnd(i17, i18, str, this);
    }
}
