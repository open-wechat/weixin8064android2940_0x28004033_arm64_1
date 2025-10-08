package m83;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f303415d;

    public e1(f1 f1Var) {
        this.f303415d = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Resources resources;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectTopUI$applyClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f1 f1Var = this.f303415d;
        Integer numValueOf = null;
        if (f1Var.f303419b.getCurrentStatus()) {
            Context context = f1Var.f303418a;
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            Resources resources2 = f1Var.f303418a.getResources();
            aVar.f198335s = resources2 != null ? resources2.getString(R.string.ibt) : null;
            aVar.f198338v = c05.b.a(context).getString(R.string.ibs);
            aVar.E = new c1(f1Var);
            Context context2 = f1Var.f303418a;
            if (context2 != null && (resources = context2.getResources()) != null) {
                numValueOf = Integer.valueOf(resources.getColor(R.color.ac));
            }
            kotlin.jvm.internal.o.d(numValueOf);
            aVar.W = numValueOf.intValue();
            aVar.f198339w = c05.b.a(context).getString(R.string.sg);
            aVar.F = d1.f303412d;
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
        } else {
            f1Var.getClass();
            View view2 = f1Var.f303421d;
            if (view2 != null) {
                view2.setBackground(gk.e(f1Var.f303418a, R.drawable.aft, Color.parseColor("#FA5151")));
            }
            TextView textView = f1Var.f303422e;
            if (textView != null) {
                textView.setText(R.string.ibl);
            }
            b.c(f1Var.f303419b, a.f303347d, null, 2, null);
            f1Var.getClass();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectTopUI$applyClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
