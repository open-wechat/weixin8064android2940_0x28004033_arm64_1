package i44;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f266782d;

    public g0(i0 i0Var) {
        this.f266782d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppRecyclerView$ItemAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f266782d.f266796d.p1();
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppRecyclerView$ItemAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
