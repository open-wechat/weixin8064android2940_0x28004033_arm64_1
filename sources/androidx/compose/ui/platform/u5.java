package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WrappedComposition f6431d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f6432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(WrappedComposition wrappedComposition, di5.p pVar) {
        super(1);
        this.f6431d = wrappedComposition;
        this.f6432e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m it = (m) obj;
        kotlin.jvm.internal.o.g(it, "it");
        WrappedComposition wrappedComposition = this.f6431d;
        if (!wrappedComposition.f6182f) {
            androidx.lifecycle.o lifecycle = it.f6312a.getLifecycle();
            kotlin.jvm.internal.o.f(lifecycle, "it.lifecycleOwner.lifecycle");
            di5.p pVar = this.f6432e;
            wrappedComposition.f6184h = pVar;
            if (wrappedComposition.f6183g == null) {
                wrappedComposition.f6183g = lifecycle;
                lifecycle.a(wrappedComposition);
            } else if (lifecycle.b().a(androidx.lifecycle.n.CREATED)) {
                wrappedComposition.f6181e.b(q1.i.c(-2000640158, true, new t5(wrappedComposition, pVar)));
            }
        }
        return oh5.f0.f319900a;
    }
}
