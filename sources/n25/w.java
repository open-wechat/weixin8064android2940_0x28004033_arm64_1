package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import wq4.wm2;

/* loaded from: classes7.dex */
public final class w implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.h0 f308529a;

    /* renamed from: b, reason: collision with root package name */
    public final ij0.i f308530b;

    /* renamed from: c, reason: collision with root package name */
    public ux4.h f308531c;

    public w() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f308530b = fVar.a();
    }

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.h0 h0Var = this.f308529a;
        View view = h0Var != null ? h0Var.f262654a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8r, (ViewGroup) null);
        this.f308529a = new hl.h0(viewInflate);
        c(null, this.f308531c);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.h hVar = (ux4.h) pVar;
        ux4.h hVar2 = this.f308531c;
        this.f308531c = hVar;
        c(hVar2, hVar);
    }

    public final void c(ux4.h hVar, ux4.h hVar2) {
        hl.h0 h0Var = this.f308529a;
        String strK = hVar2 != null ? hVar2.k() : null;
        if (hVar2 == null || h0Var == null || strK == null) {
            return;
        }
        View view = h0Var.f262654a;
        Context context = view.getContext();
        rn0.q qVarU = rn0.q.u(strK);
        if (qVarU != null) {
            pp2.n nVar = (pp2.n) qVarU.x(pp2.n.class);
            wm2 wm2Var = nVar != null ? nVar.f329516b : null;
            if (wm2Var != null) {
                String string = wm2Var.getInteger(1) == 1 ? a3.f181960a.getString(R.string.f8m, wm2Var.getString(0)) : wm2Var.getString(0);
                TextView textViewA = h0Var.a();
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                textViewA.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
                fj0.a aVar = fj0.e.f229622b;
                String string2 = wm2Var.getString(2);
                kotlin.jvm.internal.o.d(string2);
                ImageView imageViewB = h0Var.b();
                kotlin.jvm.internal.o.f(imageViewB, "getFinderTopicIcon(...)");
                aVar.c(string2, imageViewB, this.f308530b);
                if (h0Var.f262656c == null) {
                    h0Var.f262656c = (TextView) view.findViewById(R.id.t5t);
                }
                h0Var.f262656c.setText(wm2Var.getString(3));
                view.setOnClickListener(new v(this, context, hVar2, wm2Var));
            }
        }
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308531c;
    }
}
