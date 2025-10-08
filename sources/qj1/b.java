package qj1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import org.json.JSONException;
import rg0.j1;

/* loaded from: classes2.dex */
public class b implements u0, g {

    /* renamed from: d */
    public final pj1.d f337595d;

    /* renamed from: e */
    public oj1.a f337596e;

    public b(pj1.d dVar) {
        this.f337595d = dVar;
        j1.d().a(1869, this);
    }

    @Override // qj1.g
    public void a(String str, String str2) {
        if (this.f337596e != null) {
            j1.d().d(this.f337596e);
        }
        this.f337596e = new oj1.a(str, str2);
        j1.d().g(this.f337596e);
        lj1.a.a(2);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (n1Var.equals(this.f337596e)) {
            f fVarM = this.f337595d.M();
            oj1.a aVar = this.f337596e;
            fVarM.a(aVar.f320220g, i17, str, aVar.f320221h.f398218d);
            if (i17 == 0 && i17 == 0) {
                lj1.a.a(3);
            } else {
                lj1.a.a(4);
            }
        }
    }
}
