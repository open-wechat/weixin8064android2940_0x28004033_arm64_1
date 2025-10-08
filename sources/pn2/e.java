package pn2;

import android.animation.Animator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jm2.g1;
import jm2.m1;

/* loaded from: classes2.dex */
public final class e extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public boolean f328998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundLinearLayout f328999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f329000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f329001g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s0 f329002h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f329003i;

    public e(RoundLinearLayout roundLinearLayout, List list, BaseFinderFeed baseFinderFeed, s0 s0Var, ViewGroup viewGroup) {
        this.f328999e = roundLinearLayout;
        this.f329000f = list;
        this.f329001g = baseFinderFeed;
        this.f329002h = s0Var;
        this.f329003i = viewGroup;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f328998d = true;
        f0.f329014b = null;
        s0 s0Var = this.f329002h;
        View view = s0Var.itemView;
        di5.a aVar = f0.f329015c;
        view.removeCallbacks(aVar != null ? new a0(aVar) : null);
        View viewN = s0Var.n(R.id.lkg);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$avatarAnimator$4", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$avatarAnimator$4", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f328999e.setVisibility(8);
        View view2 = (View) this.f329000f.get(0);
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$avatarAnimator$4", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$avatarAnimator$4", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
        int i16;
        kotlin.jvm.internal.o.g(animation, "animation");
        f0.f329014b = null;
        this.f328999e.setVisibility(8);
        List list = this.f329000f;
        View view = (View) list.get(0);
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$avatarAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$avatarAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        f0 f0Var = f0.f329013a;
        if (f0Var.i() == 0 || this.f328998d) {
            return;
        }
        g1 g1Var = m1.f281150g;
        int size = m1.f281151h.h(this.f329001g.getFeedObject().getFeedObject()).size();
        int i17 = f0Var.i();
        if (i17 == 0) {
            m2.j("LikeIconAnimationHelper", "use normal like animator", null);
            return;
        }
        s0 s0Var = this.f329002h;
        if (i17 == 1) {
            if (size == 0) {
                m2.j("LikeIconAnimationHelper", "no avatar view", null);
                return;
            }
            if (size == 1) {
                m2.j("LikeIconAnimationHelper", "one avatar view", null);
                return;
            }
            if (size == 2) {
                View view2 = (View) list.get(1);
                if (view2 != null) {
                    f0Var.d(view2);
                }
                View view3 = (View) list.get(0);
                if (view3 != null) {
                    f0Var.b(view3, (4 & 2) != 0 ? 150L : 150L, (4 & 4) != 0 ? 150L : 0L);
                }
                f0Var.o(s0Var);
                return;
            }
            ViewGroup viewGroup = this.f329003i;
            if (size != 3) {
                ah0.v.T(50L, new w(list, viewGroup, s0Var));
                return;
            }
            View view4 = (View) list.get(2);
            if (view4 != null) {
                viewGroup.getGlobalVisibleRect(new Rect());
                f0Var.d(view4);
            }
            View view5 = (View) list.get(1);
            if (view5 != null) {
                f0Var.b(view5, (4 & 2) != 0 ? 150L : 150L, (4 & 4) != 0 ? 150L : 0L);
            }
            View view6 = (View) list.get(0);
            if (view6 != null) {
                ah0.v.T(30L, new v(view6));
            }
            f0Var.o(s0Var);
            return;
        }
        if (i17 == 2) {
            if (size == 0) {
                m2.j("LikeIconAnimationHelper", "no avatar view", null);
                return;
            }
            if (size == 1) {
                m2.j("LikeIconAnimationHelper", "one avatar view", null);
                return;
            }
            if (size == 2) {
                View view7 = (View) list.get(1);
                if (view7 != null) {
                    f0.e(f0Var, view7, 0L, 0L, s0Var.f20431e.getResources().getDimension(R.dimen.f36506cn), null, 22, null);
                }
                View view8 = (View) list.get(0);
                if (view8 != null) {
                    ah0.v.T(100L, new x(view8, s0Var));
                }
                f0Var.o(s0Var);
                return;
            }
            View view9 = (View) list.get(2);
            if (view9 != null) {
                i16 = 1;
                f0.e(f0Var, view9, 0L, 0L, s0Var.f20431e.getResources().getDimension(R.dimen.f36506cn), null, 22, null);
            } else {
                i16 = 1;
            }
            View view10 = (View) list.get(i16);
            if (view10 != null) {
                ah0.v.T(75L, new y(view10, s0Var));
            }
            View view11 = (View) list.get(0);
            if (view11 != null) {
                ah0.v.T(150L, new z(view11, s0Var));
            }
            f0Var.o(s0Var);
        }
    }
}
