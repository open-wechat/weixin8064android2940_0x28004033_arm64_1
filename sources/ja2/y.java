package ja2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f278916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(h0 h0Var) {
        super(0);
        this.f278916d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f278916d;
        tb2.e eVar = h0Var.f278839d;
        n92.c cVar = h0Var.f278841f.F;
        Context context = h0Var.f278840e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ba2.v(eVar, cVar, context, h0Var.I);
    }
}
