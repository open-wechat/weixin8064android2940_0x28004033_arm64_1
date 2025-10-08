package o2;

import java.util.List;

/* loaded from: classes12.dex */
public final class m0 extends q2.d0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f316010b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.p f316011c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(p0 p0Var, di5.p pVar, String str) {
        super(str);
        this.f316010b = p0Var;
        this.f316011c = pVar;
    }

    @Override // o2.s0
    public t0 b(w0 measure, List measurables, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        p0 p0Var = this.f316010b;
        k0 k0Var = p0Var.f316034g;
        i3.s layoutDirection = measure.getLayoutDirection();
        k0Var.getClass();
        kotlin.jvm.internal.o.g(layoutDirection, "<set-?>");
        k0Var.f315999d = layoutDirection;
        p0Var.f316034g.f316000e = measure.getDensity();
        p0Var.f316034g.f316001f = measure.getFontScale();
        p0Var.f316031d = 0;
        return new l0((t0) this.f316011c.invoke(p0Var.f316034g, new i3.c(j16)), p0Var, p0Var.f316031d);
    }
}
