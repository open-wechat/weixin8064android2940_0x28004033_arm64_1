package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.ih;
import dz0.w6;
import pp2.f5;
import s65.n6;

/* loaded from: classes3.dex */
public final class u implements yw0.n {

    /* renamed from: a */
    public hl.g0 f308523a;

    /* renamed from: b */
    public ux4.g f308524b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.g0 g0Var = this.f308523a;
        View view = g0Var != null ? g0Var.f262636a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8q, (ViewGroup) null);
        this.f308523a = new hl.g0(viewInflate);
        c(null, this.f308524b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.g gVar = (ux4.g) pVar;
        ux4.g gVar2 = this.f308524b;
        this.f308524b = gVar;
        c(gVar2, gVar);
    }

    public final void c(ux4.g gVar, ux4.g gVar2) {
        pp2.m mVar;
        hl.g0 g0Var = this.f308523a;
        String strK = gVar2 != null ? gVar2.k() : null;
        if (gVar2 == null || g0Var == null || strK == null) {
            return;
        }
        View view = g0Var.f262636a;
        Context context = view.getContext();
        rn0.q qVarU = rn0.q.u(strK);
        if (qVarU == null || (mVar = (pp2.m) qVarU.x(pp2.m.class)) == null) {
            return;
        }
        f5 f5Var = (f5) bv4.n0.c(f5.class);
        kotlin.jvm.internal.o.d(context);
        ((w6) f5Var).getClass();
        View viewA = ih.f124358a.a(context, mVar);
        viewA.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        n6.b(view, viewA);
        view.setOnClickListener(new t(gVar2, mVar, context));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308524b;
    }
}
