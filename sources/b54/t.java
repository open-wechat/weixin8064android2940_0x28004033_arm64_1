package b54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import rg0.j1;
import s44.v0;

/* loaded from: classes7.dex */
public final class t implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w44.a f12715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f12716e;

    public t(w44.a aVar, v0 v0Var) {
        this.f12715d = aVar;
        this.f12716e = v0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        s1 s1VarD = j1.d();
        w44.a aVar = this.f12715d;
        aVar.getClass();
        s1VarD.r(5829, this);
        s1 s1VarD2 = j1.d();
        aVar.getClass();
        s1VarD2.s(5829, this);
        v0 v0Var = this.f12716e;
        if (i16 != 0 || i17 != 0) {
            if (v0Var != null) {
                v0Var.a(false, null);
            }
        } else {
            e64.i iVar = aVar.f388904i;
            if (iVar == null || v0Var == null) {
                return;
            }
            v0Var.a(true, iVar.f219159d);
        }
    }
}
