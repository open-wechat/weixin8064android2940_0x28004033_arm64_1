package cp0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f204952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204953e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204954f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204955g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(a7 a7Var, pq0.a0 a0Var, i1 i1Var, pq0.r rVar) {
        super(0);
        this.f204952d = a7Var;
        this.f204953e = a0Var;
        this.f204954f = i1Var;
        this.f204955g = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        a7 a7Var = this.f204952d;
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(a7Var.getContext());
        f0Var.d(R.string.lkp);
        f0Var.f(R.string.lkq);
        f0Var.f198396b.E = new n2(a7Var, this.f204953e, this.f204954f, this.f204955g);
        f0Var.e(R.string.apj);
        f0Var.h();
        return oh5.f0.f319900a;
    }
}
