package pn2;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l0 extends kr.k {
    @Override // kr.k
    public void D(h3 h3Var) {
        kotlin.jvm.internal.o.d(h3Var);
        View itemView = h3Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
        this.f293698o.add(h3Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).translationY(0.0f).setStartDelay(0L).setDuration(260L).setListener(new j0(this, h3Var, itemView, viewPropertyAnimatorAnimate)).start();
    }

    @Override // kr.k
    public void E(h3 h3Var) {
        kotlin.jvm.internal.o.d(h3Var);
        View itemView = h3Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.3f));
        Collections.reverse(arrayList);
        ie0.a.d(itemView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/RefreshItemAnimation", "animateRemoveImpl", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        itemView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(itemView, "com/tencent/mm/plugin/finder/view/animation/RefreshItemAnimation", "animateRemoveImpl", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
        this.f293700q.add(h3Var);
        viewPropertyAnimatorAnimate.setDuration(200L).alpha(0.0f).translationY(h3Var.itemView.getContext().getResources().getDimension(R.dimen.f36535df)).setStartDelay(0L).setListener(new k0(this, h3Var, itemView, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.k2
    public long l() {
        return 0L;
    }

    @Override // androidx.recyclerview.widget.k2
    public long m() {
        return 260L;
    }

    @Override // androidx.recyclerview.widget.k2
    public long n() {
        return 200L;
    }

    @Override // kr.k, androidx.recyclerview.widget.l3
    public boolean t(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        J(holder);
        if (holder.getItemViewType() == -3) {
            return true;
        }
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.56f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/RefreshItemAnimation", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/animation/RefreshItemAnimation", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = holder.itemView;
        view2.setTranslationY(-view2.getContext().getResources().getDimension(R.dimen.f36535df));
        this.f293692i.add(holder);
        return true;
    }

    @Override // kr.k, androidx.recyclerview.widget.l3
    public boolean w(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        J(holder);
        this.f293691h.add(holder);
        return true;
    }
}
