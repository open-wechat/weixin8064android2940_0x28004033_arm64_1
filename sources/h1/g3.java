package h1;

import j1.d5;

/* loaded from: classes12.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f257451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(d5 d5Var) {
        super(1);
        this.f257451d = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i3.f offset = (i3.f) obj;
        kotlin.jvm.internal.o.g(offset, "$this$offset");
        return new i3.m(i3.n.a(fi5.d.b(((Number) this.f257451d.getValue()).floatValue()), 0));
    }
}
