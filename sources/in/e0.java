package in;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e0 implements yw0.n {

    /* renamed from: a */
    public hl.n0 f271144a;

    /* renamed from: b */
    public kz4.a f271145b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.n0 n0Var = this.f271144a;
        View view = n0Var != null ? n0Var.f262810a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8v, (ViewGroup) null);
        this.f271144a = new hl.n0(viewInflate);
        c(null, this.f271145b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        kz4.a aVar = (kz4.a) pVar;
        kz4.a aVar2 = this.f271145b;
        this.f271145b = aVar;
        c(aVar2, aVar);
    }

    public final void c(kz4.a aVar, kz4.a aVar2) {
        hl.n0 n0Var = this.f271144a;
        if (aVar2 == null || n0Var == null) {
            return;
        }
        View view = n0Var.f262810a;
        Context context = view.getContext();
        Spanned spannedFromHtml = Html.fromHtml(aVar2.k());
        if (n0Var.f262812c == null) {
            n0Var.f262812c = (TextView) view.findViewById(R.id.ci2);
        }
        TextView textView = n0Var.f262812c;
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, spannedFromHtml));
        if (n0Var.f262811b == null) {
            n0Var.f262811b = (TextView) view.findViewById(R.id.cwk);
        }
        n0Var.f262811b.setOnClickListener(new d0(n0Var, aVar2));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271145b;
    }
}
