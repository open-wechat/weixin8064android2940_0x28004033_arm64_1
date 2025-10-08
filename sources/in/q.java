package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.j0 f271188a;

    /* renamed from: b, reason: collision with root package name */
    public final ij0.i f271189b;

    /* renamed from: c, reason: collision with root package name */
    public a05.c f271190c;

    public q() {
        ij0.f fVar = new ij0.f();
        fVar.f270467a = true;
        fVar.f270468b = true;
        this.f271189b = fVar.a();
    }

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f271188a == null) {
            this.f271188a = new hl.j0(LayoutInflater.from(context).inflate(R.layout.dp6, (ViewGroup) null));
            c(null, this.f271190c);
        }
        hl.j0 j0Var = this.f271188a;
        kotlin.jvm.internal.o.d(j0Var);
        View view = j0Var.f262710a;
        kotlin.jvm.internal.o.f(view, "getInflateRootView(...)");
        return view;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        a05.c cVar = (a05.c) pVar;
        a05.c cVar2 = this.f271190c;
        this.f271190c = cVar;
        c(cVar2, cVar);
    }

    public final void c(a05.c cVar, a05.c cVar2) {
        hl.j0 j0Var;
        if (cVar2 == null || (j0Var = this.f271188a) == null) {
            return;
        }
        p pVar = new p(cVar2, j0Var);
        View view = j0Var.f262710a;
        view.setOnClickListener(pVar);
        if (j0Var.f262711b == null) {
            j0Var.f262711b = (TextView) view.findViewById(R.id.okp);
        }
        j0Var.f262711b.setText(cVar2.f102d);
        String str = cVar2.f103e;
        oh5.f0 f0Var = null;
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                j0Var.a().setVisibility(0);
                fj0.e eVar = fj0.e.f229621a;
                fj0.a aVar = fj0.e.f229622b;
                ImageView imageViewA = j0Var.a();
                kotlin.jvm.internal.o.f(imageViewA, "getIvLogo(...)");
                aVar.c(str, imageViewA, this.f271189b);
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            j0Var.a().setVisibility(8);
        }
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271190c;
    }
}
