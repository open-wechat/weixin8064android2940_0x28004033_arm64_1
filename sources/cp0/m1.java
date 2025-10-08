package cp0;

import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ip0.g f204914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f204916f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(ip0.g gVar, i1 i1Var, ClipSegment clipSegment) {
        super(0);
        this.f204914d = gVar;
        this.f204915e = i1Var;
        this.f204916f = clipSegment;
    }

    @Override // di5.a
    public Object invoke() {
        ip0.g gVar = this.f204914d;
        gVar.J();
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(gVar.getContext());
        f0Var.d(R.string.lkp);
        f0Var.f(R.string.lkq);
        f0Var.f198396b.E = new l1(this.f204915e, this.f204916f, gVar);
        f0Var.e(R.string.apj);
        f0Var.h();
        return oh5.f0.f319900a;
    }
}
