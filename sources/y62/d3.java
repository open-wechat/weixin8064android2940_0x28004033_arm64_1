package y62;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f430435d;

    public d3(h3 h3Var) {
        this.f430435d = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h3 h3Var = this.f430435d;
        CheckBox checkBoxO3 = h3Var.O3();
        boolean z16 = !(checkBoxO3 != null ? checkBoxO3.isChecked() : false);
        CheckBox checkBoxO32 = h3Var.O3();
        if (checkBoxO32 != null) {
            checkBoxO32.setChecked(z16);
        }
        zt ztVar = ju.f431037w;
        if (z16) {
            View viewP3 = h3Var.P3();
            if (viewP3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewP3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewP3, "com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ztVar.a(1, ph5.b1.d(new oh5.l("result", "1")));
        } else {
            View viewP32 = h3Var.P3();
            if (viewP32 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewP32, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP32.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewP32, "com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ztVar.a(1, ph5.b1.d(new oh5.l("result", "0")));
        }
        h3Var.f430797p.setValue(Boolean.valueOf(z16));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
