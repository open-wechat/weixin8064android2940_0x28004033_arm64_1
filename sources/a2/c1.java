package a2;

import o2.l1;
import o2.m1;

/* loaded from: classes12.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f692e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(m1 m1Var, d1 d1Var) {
        super(1);
        this.f691d = m1Var;
        this.f692e = d1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l1 layout = (l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        l1.h(layout, this.f691d, 0, 0, 0.0f, this.f692e.f709v, 4, null);
        return oh5.f0.f319900a;
    }
}
