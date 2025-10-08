package et0;

import j1.u2;
import o2.m1;
import o2.q0;
import o2.u0;
import o2.w0;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f223756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u2 u2Var, float f16) {
        super(3);
        this.f223756d = u2Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        w0 layout = (w0) obj;
        q0 measurable = (q0) obj2;
        long j16 = ((i3.c) obj3).f266494a;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        m1 m1VarP = measurable.p(j16);
        this.f223756d.setValue(Integer.valueOf(m1VarP.f316012d));
        return u0.b(layout, m1VarP.f316012d, m1VarP.f316013e, null, new m(m1VarP), 4, null);
    }
}
