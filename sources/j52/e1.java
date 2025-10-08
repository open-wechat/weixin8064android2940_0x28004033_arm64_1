package j52;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f276976d;

    public e1(v1 v1Var) {
        this.f276976d = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshEditLevelView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v1 v1Var = this.f276976d;
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(v1Var.getActivity(), new ArrayList(v1Var.I3().keySet()));
        ArrayList arrayList2 = v1Var.C;
        b0Var.i(arrayList2.indexOf(Integer.valueOf(v1Var.L)));
        b0Var.B = new s1(v1Var);
        b0Var.f198850t = new t1(v1Var, b0Var);
        View viewInflate = LayoutInflater.from(v1Var.getActivity()).inflate(R.layout.ary, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        int color = v1Var.getActivity().getResources().getColor(R.color.f35895oq);
        Button button = b0Var.f198843m;
        if (button != null) {
            button.setTextColor(color);
        }
        b0Var.h(2);
        Button button2 = b0Var.f198842i;
        if (button2 != null) {
            button2.setBackgroundResource(R.drawable.f38499a12);
        }
        String string = v1Var.getActivity().getResources().getString(R.string.diq);
        Button button3 = b0Var.f198842i;
        if (button3 != null) {
            button3.setText(string);
        }
        b0Var.g(viewInflate);
        o9.i iVar = b0Var.f198837d;
        if (iVar != null) {
            iVar.getWindow().setDimAmount(0.0f);
        }
        b0Var.l();
        md2.k4.f304092a.S2(2);
        View view2 = (View) ((oh5.n) v1Var.f277259q).getValue();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "showChooseTargetLevelDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "showChooseTargetLevelDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewF3 = v1Var.F3();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(4);
        Collections.reverse(arrayList4);
        ie0.a.d(viewF3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "showChooseTargetLevelDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "showChooseTargetLevelDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        v1Var.K3((Integer) arrayList2.get(b0Var.b()));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshEditLevelView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
