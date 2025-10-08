package l52;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f295993d;

    public u0(View.OnClickListener onClickListener) {
        this.f295993d = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/floatball/FinderVideoPassiveMiniViewHelper$generateCloseClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = p1.L;
        o0Var.a().G2().b();
        q0 q0Var = o0Var.a().f295939w;
        if (q0Var != null && q0Var.f295959h != null) {
            o0Var.a().S2(1);
        }
        this.f295993d.onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/floatball/FinderVideoPassiveMiniViewHelper$generateCloseClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
