package b54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class h0 implements u0 {

    /* renamed from: d */
    public final /* synthetic */ w44.b f12698d;

    /* renamed from: e */
    public final /* synthetic */ s44.u0 f12699e;

    public h0(w44.b bVar, s44.u0 u0Var) {
        this.f12698d = bVar;
        this.f12699e = u0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        s1 s1VarD = j1.d();
        this.f12698d.getClass();
        s1VarD.r(5907, this);
        j1.d().s(5907, this);
        s44.u0 u0Var = this.f12699e;
        if (i16 != 0 || i17 != 0) {
            u0Var.getClass();
            return;
        }
        v vVar = (v) u0Var;
        x.aa(vVar.f12720a, new oh5.l(vVar.f12721b, vVar.f12722c.field_userName), null, null, false, 14, null);
    }
}
