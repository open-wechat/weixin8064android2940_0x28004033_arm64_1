package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes9.dex */
public class r0 extends js2.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f349147b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var) {
        super(s0Var);
        this.f349147b = s0Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        q0 q0Var = (q0) eVar;
        e3.g(q0Var.f349136a, this.f349147b.f283906d);
        q0Var.f349137b.setText(((s0) gVar).f349150q);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bch, viewGroup, false);
        q0 q0Var = new q0(this.f349147b);
        q0Var.f349137b = (TextView) viewInflate.findViewById(R.id.o_q);
        q0Var.f349136a = viewInflate.findViewById(R.id.mem);
        viewInflate.setTag(q0Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) throws ClassNotFoundException {
        Intent intent = new Intent();
        s0 s0Var = this.f349147b;
        intent.putExtra("detail_query", s0Var.g());
        intent.putExtra("detail_type", s0Var.f283909g);
        intent.putExtra("Search_Scene", s0Var.f283910h);
        es2.n.p(context, ".ui.FTSDetailUI", intent);
        return true;
    }
}
