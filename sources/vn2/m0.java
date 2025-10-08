package vn2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.y55;

/* loaded from: classes.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritDoingView f385060d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f385061e;

    public m0(LivePkCritDoingView livePkCritDoingView, LinkedList linkedList) {
        this.f385060d = livePkCritDoingView;
        this.f385061e = linkedList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView$setGiftPeopleCntTaskContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f385060d.f123996v;
        if (lVar != null) {
            y55 y55Var = (y55) ph5.n0.X(this.f385061e);
            if (y55Var == null || (string = y55Var.getString(3)) == null) {
                string = "";
            }
            lVar.invoke(string);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView$setGiftPeopleCntTaskContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
