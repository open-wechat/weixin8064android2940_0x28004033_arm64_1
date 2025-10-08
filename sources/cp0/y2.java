package cp0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f205118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205119e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205120f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i1 f205121g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(f7 f7Var, pq0.r rVar, pq0.a0 a0Var, i1 i1Var) {
        super(0);
        this.f205118d = f7Var;
        this.f205119e = rVar;
        this.f205120f = a0Var;
        this.f205121g = i1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f7 f7Var = this.f205118d;
        f7Var.J();
        pq0.r rVar = this.f205119e;
        pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
        if (cVar != null) {
            boolean zA = cVar.A();
            float fZ = cVar.z();
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(f7Var.getContext());
            f0Var.d(R.string.lkp);
            f0Var.f(R.string.lkq);
            f0Var.f198396b.E = new x2(this.f205120f, this.f205121g, this.f205118d, fZ, zA);
            f0Var.e(R.string.apj);
            f0Var.h();
        }
        return oh5.f0.f319900a;
    }
}
