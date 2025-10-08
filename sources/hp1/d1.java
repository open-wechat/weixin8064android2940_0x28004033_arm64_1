package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import java.util.ArrayList;
import wq4.pl3;
import wq4.w35;

/* loaded from: classes10.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pl3 f263890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263891e;

    public d1(CollectMainUI collectMainUI, pl3 pl3Var) {
        this.f263891e = collectMainUI;
        this.f263890d = pl3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/CollectMainUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w35 w35Var = this.f263890d.f407442g;
        CollectMainUI collectMainUI = this.f263891e;
        CollectMainUI.O6(collectMainUI, w35Var);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = collectMainUI.Q1;
        if (v1Var != null && v1Var.f()) {
            collectMainUI.Q1.o();
            collectMainUI.Q1 = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectMainUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
