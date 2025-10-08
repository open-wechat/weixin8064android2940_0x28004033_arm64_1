package kb1;

import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f288041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(1);
        this.f288041d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        lifecycle.c(new a(this.f288041d));
        return f0.f319900a;
    }
}
