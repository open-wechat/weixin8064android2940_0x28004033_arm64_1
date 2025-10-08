package cm2;

import android.view.View;
import com.tencent.mm.plugin.finder.uniComments.g2;
import com.tencent.mm.plugin.finder.uniComments.h3;
import com.tencent.mm.plugin.finder.uniComments.q3;
import com.tencent.mm.plugin.finder.uniComments.q4;
import com.tencent.mm.plugin.finder.uniComments.t4;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n0 f25249d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f25250e;

    /* renamed from: f */
    public final /* synthetic */ fm2.i f25251f;

    public z(n0 n0Var, c75.s0 s0Var, fm2.i iVar) {
        this.f25249d = n0Var;
        this.f25250e = s0Var;
        this.f25251f = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$13$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g2 g2Var = this.f25249d.f25192e;
        View itemView = this.f25250e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        q3 q3Var = (q3) g2Var;
        q3Var.getClass();
        fm2.i item = this.f25251f;
        kotlin.jvm.internal.o.g(item, "item");
        i1 i1Var = new i1(itemView.getContext(), 1, false);
        em2.b bVar = q3Var.f122595h;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        i1Var.f198461i = new q4(item, bVar.f222084e);
        i1Var.f198469q = new t4(item, q3Var.f122592e, new h3(q3Var));
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$13$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
