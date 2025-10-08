package a2;

import o2.l1;
import o2.m1;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f741e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m1 m1Var, p pVar) {
        super(1);
        this.f740d = m1Var;
        this.f741e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l1 layout = (l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        l1.h(layout, this.f740d, 0, 0, 0.0f, this.f741e.f742d, 4, null);
        return oh5.f0.f319900a;
    }
}
