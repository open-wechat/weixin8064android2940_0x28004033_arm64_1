package o2;

import j1.d5;

/* loaded from: classes12.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f315967d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(d5 d5Var) {
        super(1);
        this.f315967d = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new a2(this.f315967d);
    }
}
