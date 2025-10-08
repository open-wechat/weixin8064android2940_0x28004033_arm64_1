package fe2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import qb2.dd;

/* loaded from: classes.dex */
public final class r4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228304d;

    public r4(l5 l5Var) {
        this.f228304d = l5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l5 l5Var = this.f228304d;
        dd ddVarH = l5Var.h();
        if (ddVarH != null) {
            AppCompatActivity appCompatActivity = l5Var.f389182b;
            kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type android.app.Activity");
            ((qb2.e4) ddVarH).q(appCompatActivity, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
