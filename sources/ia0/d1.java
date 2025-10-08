package ia0;

import com.tencent.mm.ui.chatting.viewitems.tn;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public final class d1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t54.c f268614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ja0.j0 f268615e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r3 f268616f;

    public d1(t54.c cVar, ja0.j0 j0Var, r3 r3Var) {
        this.f268614d = cVar;
        this.f268615e = j0Var;
        this.f268616f = r3Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        t54.c cVar = this.f268614d;
        cVar.getClass();
        s1VarD.r(4301, this);
        com.tencent.mm.modelbase.s1 s1VarD2 = rg0.j1.d();
        cVar.getClass();
        s1VarD2.s(4301, this);
        ja0.j0 j0Var = this.f268615e;
        if (i16 == 0 && i17 == 0) {
            e64.f fVar = cVar.f361610f;
            if (fVar != null) {
                ((tn) j0Var).a(true, fVar.f219079d);
            }
        } else {
            ((tn) j0Var).a(false, null);
        }
        this.f268616f.dismiss();
    }
}
