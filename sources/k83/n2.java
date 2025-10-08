package k83;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class n2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g3 f287527d;

    public n2(g3 g3Var) {
        this.f287527d = g3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic$initButtonSplit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g3 g3Var = this.f287527d;
        o55.r rVar = new o55.r(g3Var.f287392a, view);
        rVar.F = true;
        rVar.G = true;
        rVar.f316732J = g3Var.f287392a.getContext().getString(R.string.k28);
        rVar.f316751y = new l2(g3Var);
        rVar.f316750x = new m2(g3Var);
        rVar.m();
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic$initButtonSplit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
