package wk2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import qb2.dd;
import qb2.nc;
import wq4.ms0;

/* loaded from: classes3.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h4 f392882d;

    public f4(h4 h4Var) {
        this.f392882d = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelEmptyHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        uk2.h1 h1Var = this.f392882d.f392903b;
        h1Var.getClass();
        nc ncVar = nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var != null) {
            ms0 ms0Var = new ms0();
            ms0Var.set(0, 110);
            qp2.c cVar = qp2.f.f338740d;
            ViewGroup viewGroup = h1Var.f373696d;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qp2.f fVarA = qp2.c.a(cVar, context, viewGroup.getContext().getString(R.string.zq), 500L, null, 8, null);
            fVarA.a();
            dd ddVar = h1Var.f373699g;
            if (ddVar != null) {
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                MMActivity mMActivity = (MMActivity) context2;
                long j16 = x0Var.f444317q.getLong(0);
                long j17 = x0Var.f444313m;
                zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                if (v0Var == null || (str = v0Var.f444185n) == null) {
                    str = "";
                }
                ((qb2.e4) ddVar).W(mMActivity, j16, j17, str, ms0Var, new uk2.d(fVarA, h1Var));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelEmptyHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
