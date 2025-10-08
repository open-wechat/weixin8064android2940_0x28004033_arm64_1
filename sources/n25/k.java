package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import oe2.o1;
import pp2.f5;
import wq4.om2;

/* loaded from: classes7.dex */
public final class k implements yw0.n {

    /* renamed from: a */
    public hl.d0 f308474a;

    /* renamed from: b */
    public ux4.b f308475b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.d0 d0Var = this.f308474a;
        View view = d0Var != null ? d0Var.f262553a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8o, (ViewGroup) null);
        this.f308474a = new hl.d0(viewInflate);
        c(null, this.f308475b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.b bVar = (ux4.b) pVar;
        ux4.b bVar2 = this.f308475b;
        this.f308475b = bVar;
        c(bVar2, bVar);
    }

    public final void c(ux4.b bVar, ux4.b bVar2) {
        pp2.g gVar;
        om2 om2Var;
        hl.d0 d0Var = this.f308474a;
        String strK = bVar2 != null ? bVar2.k() : null;
        if (bVar2 == null || d0Var == null || strK == null) {
            return;
        }
        View view = d0Var.f262553a;
        Context context = view.getContext();
        rn0.q qVarU = rn0.q.u(strK);
        if (qVarU == null || (gVar = (pp2.g) qVarU.x(pp2.g.class)) == null || (om2Var = gVar.f329451b) == null) {
            return;
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.l lVar = b32.l.f11570a;
        String string = om2Var.getString(3);
        if (d0Var.f262556d == null) {
            d0Var.f262556d = (ImageView) view.findViewById(R.id.swi);
        }
        lVar.d(string, d0Var.f262556d, o1.C);
        if (d0Var.f262554b == null) {
            d0Var.f262554b = (TextView) view.findViewById(R.id.t5k);
        }
        d0Var.f262554b.setText(om2Var.getString(1));
        if (d0Var.f262557e == null) {
            d0Var.f262557e = (TextView) view.findViewById(R.id.sw3);
        }
        d0Var.f262557e.setText(context.getString(R.string.etp, Integer.valueOf(om2Var.getInteger(4))));
        if (d0Var.f262555c == null) {
            d0Var.f262555c = (TextView) view.findViewById(R.id.sye);
        }
        d0Var.f262555c.setText(qVarU.f347435i == 119 ? context.getString(R.string.nq0) : context.getString(R.string.nec));
        view.setOnClickListener(new j(om2Var, bVar2, qVarU, context));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308475b;
    }
}
