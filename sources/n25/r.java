package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.ah;
import com.tencent.mm.plugin.finder.view.zg;
import dz0.w6;
import pp2.f5;
import s65.n6;
import wq4.vi2;

/* loaded from: classes7.dex */
public final class r implements yw0.n {

    /* renamed from: a */
    public hl.f0 f308511a;

    /* renamed from: b */
    public ux4.f f308512b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.f0 f0Var = this.f308511a;
        View view = f0Var != null ? f0Var.f262612a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8p, (ViewGroup) null);
        this.f308511a = new hl.f0(viewInflate);
        c(null, this.f308512b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.f fVar = (ux4.f) pVar;
        ux4.f fVar2 = this.f308512b;
        this.f308512b = fVar;
        c(fVar2, fVar);
    }

    public final void c(ux4.f fVar, ux4.f fVar2) {
        hl.f0 f0Var = this.f308511a;
        View viewInflate = null;
        String strK = fVar2 != null ? fVar2.k() : null;
        if (fVar2 == null || f0Var == null || strK == null) {
            return;
        }
        View view = f0Var.f262612a;
        Context context = view.getContext();
        pp2.l lVar = (pp2.l) rn0.q.u(strK).x(pp2.l.class);
        if (lVar != null) {
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            kotlin.jvm.internal.o.d(context);
            vi2 vi2Var = lVar.f329499b;
            ((w6) f5Var).getClass();
            zg zgVar = ah.f123806a;
            if (vi2Var != null) {
                viewInflate = View.inflate(context, R.layout.cn6, null);
                kotlin.jvm.internal.o.d(viewInflate);
                zgVar.b(viewInflate, vi2Var);
            }
            if (viewInflate != null) {
                viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                n6.b(view, viewInflate);
                view.setOnClickListener(new q(fVar2, context));
            }
        }
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308512b;
    }
}
