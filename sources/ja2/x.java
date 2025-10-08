package ja2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f278915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(h0 h0Var) {
        super(0);
        this.f278915d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f278915d;
        Context context = h0Var.f278840e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new c(context, new w(h0Var));
    }
}
