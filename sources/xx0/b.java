package xx0;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.y9;
import mx0.i0;
import ox0.c1;
import rd5.t0;
import rd5.u0;

/* loaded from: classes7.dex */
public final class b extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void h(b bVar) {
        bVar.g(0, "");
    }

    @Override // xx0.c, xx0.s
    public void a() {
        super.a();
    }

    @Override // xx0.s
    public void b() {
        u0 u0Var = t0.f344539d;
        a aVar = new a(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(aVar, 400L, false);
    }

    @Override // xx0.c, xx0.s
    public void c(int i16, int i17, i0 confirmData) {
        kotlin.jvm.internal.o.g(confirmData, "confirmData");
        super.c(i16, i17, confirmData);
        ox0.m mVar = this.f428175e;
        if (mVar != null) {
            ((c1) mVar).c(i16);
        }
    }

    @Override // xx0.c, xx0.s
    public void f(ox0.m confirmController) {
        kotlin.jvm.internal.o.g(confirmController, "confirmController");
        super.f(confirmController);
        Activity activity = this.f428174d;
        if (activity instanceof MMActivity) {
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            y9 controller = ((MMActivity) activity).getController();
            Activity activity2 = this.f428174d;
            kotlin.jvm.internal.o.d(activity2);
            controller.H0(gk.a(activity2.getResources().getColor(R.color.aaw), 0));
        }
    }
}
