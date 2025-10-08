package t42;

import android.content.Context;
import android.view.ViewGroup;
import java.util.Map;

/* loaded from: classes2.dex */
public final class a0 implements oq1.b {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f360744a;

    /* renamed from: b */
    public final /* synthetic */ f1 f360745b;

    public a0(ViewGroup viewGroup, f1 f1Var) {
        this.f360744a = viewGroup;
        this.f360745b = f1Var;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context = this.f360744a.getContext();
        f1 f1Var = this.f360745b;
        fk2.d3 d3VarK = f1Var.K();
        fk2.a3 a3Var = kotlin.jvm.internal.o.b(str, "view_exp") ? fk2.a3.f230201e : fk2.a3.f230202f;
        fk2.b3 b3Var = fk2.b3.f230220e;
        fk2.z2 z2Var = f1Var.f360898s1;
        kotlin.jvm.internal.o.d(f3Var);
        kotlin.jvm.internal.o.d(context);
        fk2.f3.sg(f3Var, context, d3VarK, b3Var, a3Var, null, z2Var, 16, null);
    }
}
