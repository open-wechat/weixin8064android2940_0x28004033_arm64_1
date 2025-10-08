package pd2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kr.k;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes3.dex */
public final class d extends k {

    /* renamed from: t, reason: collision with root package name */
    public final g f326647t = h.a(c.f326646d);

    @Override // kr.k
    public void D(h3 holder) {
        o.g(holder, "holder");
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition < 1) {
            adapterPosition = 1;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(itemView, "translationY", (adapterPosition - 1) * ((Number) ((n) this.f326647t).getValue()).floatValue(), 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(itemView, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(500L);
        animatorSet.addListener(new a(this, holder, itemView, animatorSet));
        this.f293698o.add(holder);
        animatorSet.start();
    }

    @Override // kr.k
    public void E(h3 holder) {
        o.g(holder, "holder");
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        Object tag = holder.itemView.getTag();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(itemView, "translationY", 0.0f, ((tag instanceof Integer ? (Integer) tag : null) != null ? r1.intValue() : 0) * ((Number) ((n) this.f326647t).getValue()).floatValue());
        objectAnimatorOfFloat.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(itemView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new b(this, holder, itemView, animatorSet));
        animatorSet.start();
        this.f293700q.add(holder);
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
        return 260L;
    }

    @Override // kr.k, androidx.recyclerview.widget.l3
    public boolean t(h3 holder) {
        o.g(holder, "holder");
        J(holder);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition < 1) {
            adapterPosition = 1;
        }
        holder.itemView.setTranslationY((adapterPosition - 1) * ((Number) ((n) this.f326647t).getValue()).floatValue());
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/anim/FinderLiveMentionItemAnim", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/anim/FinderLiveMentionItemAnim", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f293692i.add(holder);
        return true;
    }

    @Override // kr.k, androidx.recyclerview.widget.l3
    public boolean w(h3 holder) {
        o.g(holder, "holder");
        J(holder);
        holder.itemView.setTranslationY(0.0f);
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/anim/FinderLiveMentionItemAnim", "animateRemove", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/anim/FinderLiveMentionItemAnim", "animateRemove", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f293691h.add(holder);
        return true;
    }
}
