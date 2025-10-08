package k83;

import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class w2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f287662d;

    public w2(g3 g3Var) {
        this.f287662d = g3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m83.b0 b0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic$openScreenCastBigVideo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g3 g3Var = this.f287662d;
        g3Var.f287409r = "";
        g3Var.l().f141456p.removeObserver((androidx.lifecycle.k0) ((oh5.n) g3Var.f287414w).getValue());
        g3Var.i().f();
        g3Var.d().setVisibility(0);
        g3Var.d().a();
        g3Var.i().setVisibility(8);
        o83.a aVar = g3Var.f287411t;
        if (aVar != null && (b0Var = aVar.f317321f) != null) {
            b0Var.g();
        }
        o83.a aVar2 = g3Var.f287411t;
        if (aVar2 != null) {
            RelativeLayout relativeLayout = (RelativeLayout) ((oh5.n) g3Var.f287406o).getValue();
            kotlin.jvm.internal.o.f(relativeLayout, "<get-screenCasePluginLayout>(...)");
            aVar2.g(relativeLayout);
        }
        g3Var.f287411t = null;
        g3Var.f().setOnClickListener(new h2(g3Var));
        g3Var.r(false);
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic$openScreenCastBigVideo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
