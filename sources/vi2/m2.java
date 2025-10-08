package vi2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f382308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f382309e;

    public m2(com.tencent.mm.ui.widget.dialog.v1 v1Var, p2 p2Var) {
        this.f382308d = v1Var;
        this.f382309e = p2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostLocationUIC$showGroupPurchaseSharePlanDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f382308d.o();
        p2 p2Var = this.f382309e;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(p2Var.getActivity());
        View viewInflate = ad.b(p2Var.getActivity()).inflate(R.layout.axh, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(R.id.qxg);
        if (textView != null) {
            sj.a(textView);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.pnq);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new n2(v1Var));
        }
        v1Var.k(viewInflate);
        v1Var.q();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostLocationUIC$showGroupPurchaseSharePlanDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
