package te2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import md2.k4;

/* loaded from: classes.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363874d;

    public b1(o2 o2Var) {
        this.f363874d = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initGiftPrizeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f363874d.W;
        if (wVar != null) {
            o2 o2Var = wVar.f364094a;
            com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(o2Var.f363996e);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(o2Var.f363996e);
            View view2 = v1Var.f198618f;
            kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewInflate = layoutInflaterFrom.inflate(R.layout.deo, (ViewGroup) view2, false);
            viewInflate.findViewById(R.id.bys).setOnClickListener(new j(v1Var));
            viewInflate.findViewById(R.id.q4h).setOnClickListener(new k(v1Var, wVar));
            viewInflate.findViewById(R.id.q4f).setOnClickListener(new l(v1Var, wVar));
            k4.f304092a.Q2(viewInflate);
            v1Var.k(viewInflate);
            v1Var.q();
            v1Var.f198628s = m.f363975a;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initGiftPrizeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
