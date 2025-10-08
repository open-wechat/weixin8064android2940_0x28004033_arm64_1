package uk2;

import android.content.Context;
import qb2.d4;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(h1 h1Var) {
        super(1);
        this.f373826d = h1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws NumberFormatException {
        long jLongValue = ((Number) obj).longValue();
        h1 h1Var = this.f373826d;
        if (!h1Var.v()) {
            d4 d4Var = d4.f334257a;
            Context context = h1Var.f373696d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d4Var.b(context, h1Var.f373698f, jLongValue);
        }
        return oh5.f0.f319900a;
    }
}
