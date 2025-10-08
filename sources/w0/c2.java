package w0;

/* loaded from: classes9.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h2 f387852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(kotlinx.coroutines.flow.h2 h2Var) {
        super(1);
        this.f387852d = h2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i drawBehind = (c2.i) obj;
        kotlin.jvm.internal.o.g(drawBehind, "$this$drawBehind");
        oh5.f0 f0Var = oh5.f0.f319900a;
        this.f387852d.e(f0Var);
        return f0Var;
    }
}
