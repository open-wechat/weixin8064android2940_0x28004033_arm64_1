package cp0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ip0.g f204950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204951e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(ip0.g gVar, i1 i1Var) {
        super(0);
        this.f204950d = gVar;
        this.f204951e = i1Var;
    }

    @Override // di5.a
    public Object invoke() {
        ip0.g gVar = this.f204950d;
        gVar.J();
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(gVar.getContext());
        f0Var.d(R.string.llr);
        f0Var.f(R.string.llq);
        f0Var.f198396b.E = new n1(this.f204951e, gVar);
        f0Var.e(R.string.apj);
        f0Var.h();
        return oh5.f0.f319900a;
    }
}
