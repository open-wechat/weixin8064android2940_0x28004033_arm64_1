package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes9.dex */
public class k1 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ l1 f349080b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l1 l1Var) {
        super(l1Var);
        this.f349080b = l1Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        i1 i1Var = (i1) eVar;
        l1 l1Var = this.f349080b;
        String string = context.getString(R.string.idw, l1Var.f283907e.f233099a);
        TextView textView = i1Var.f349067a;
        fs2.q qVar = l1Var.f283907e;
        fs2.i iVar = new fs2.i();
        iVar.f233066a = string;
        iVar.f233067b = qVar;
        iVar.f233068c = false;
        iVar.f233069d = false;
        iVar.f233073h = textView.getPaint();
        e3.a(es2.q.d(iVar).f233078a, i1Var.f349067a);
        if (((l1) gVar).f349084v > 3) {
            i1Var.f349068b.setVisibility(0);
            i1Var.f349068b.setOnClickListener(new j1(this, context));
        } else {
            i1Var.f349068b.setVisibility(8);
            i1Var.f349068b.setOnClickListener(null);
        }
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bd4, viewGroup, false);
        i1 i1Var = this.f349080b.f349086x;
        i1Var.f349067a = (TextView) viewInflate.findViewById(R.id.odf);
        i1Var.f349068b = (TextView) viewInflate.findViewById(R.id.jrw);
        viewInflate.setTag(i1Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return false;
    }
}
