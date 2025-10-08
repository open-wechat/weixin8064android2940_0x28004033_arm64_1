package cp0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f205007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f205009f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205010g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(a7 a7Var, pq0.a0 a0Var, i1 i1Var, pq0.r rVar) {
        super(0);
        this.f205007d = a7Var;
        this.f205008e = a0Var;
        this.f205009f = i1Var;
        this.f205010g = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        a7 a7Var = this.f205007d;
        a7Var.J();
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(a7Var.getContext());
        f0Var.d(R.string.llr);
        f0Var.f(R.string.llq);
        f0Var.f198396b.E = new q2(this.f205008e, a7Var, this.f205009f, this.f205010g);
        f0Var.e(R.string.apj);
        f0Var.h();
        return oh5.f0.f319900a;
    }
}
