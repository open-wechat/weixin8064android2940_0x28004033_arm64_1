package eh3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes7.dex */
public class g implements u0 {

    /* renamed from: d */
    public final /* synthetic */ h f221335d;

    public g(h hVar) {
        this.f221335d = hVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.i();
        if (x8.q1((Integer) j1.u().d().l(15, null)) != 0) {
            h.aa(this.f221335d);
            j1.d().s(138, this);
        }
    }
}
