package i44;

import android.view.View;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import com.tencent.mm.sdk.platformtools.i9;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ td1.a f266787d;

    /* renamed from: e */
    public final /* synthetic */ td1.n0 f266788e;

    /* renamed from: f */
    public final /* synthetic */ i0 f266789f;

    public h0(i0 i0Var, td1.a aVar, td1.n0 n0Var) {
        this.f266789f = i0Var;
        this.f266787d = aVar;
        this.f266788e = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppRecyclerView$ItemAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f266789f;
        if (i0Var.f266796d.f162808c2 != null) {
            if (!i9.HomeAppbrandDrawer.k(view.getContext(), null)) {
                ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppRecyclerView$ItemAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else if (i0Var.f266796d.s1()) {
                TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = i0Var.f266796d;
                td1.n0 n0Var = this.f266788e;
                td1.a aVar = this.f266787d;
                taskBarSectionWeAppRecyclerView.m1(aVar, view, n0Var, aVar.getAdapterPosition());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppRecyclerView$ItemAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
