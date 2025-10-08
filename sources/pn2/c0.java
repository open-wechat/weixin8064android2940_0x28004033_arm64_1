package pn2;

import android.animation.Animator;
import android.view.View;
import android.widget.ImageView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import jm2.g1;
import jm2.m1;
import ph5.n0;

/* loaded from: classes2.dex */
public final class c0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f328991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f328992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f328993f;

    public c0(s0 s0Var, List list, kotlin.jvm.internal.h0 h0Var) {
        this.f328991d = s0Var;
        this.f328992e = list;
        this.f328993f = h0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) this.f328991d.f20435i;
        g1 g1Var = m1.f281150g;
        LinkedList linkedListH = m1.f281151h.h(baseFinderFeed.getFeedObject().getFeedObject());
        List<View> list = this.f328992e;
        for (View view : list) {
            if (view != null) {
                view.setTranslationX(0.0f);
            }
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$startAvatarAnimator$10", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$startAvatarAnimator$10", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        kotlin.jvm.internal.h0 h0Var = this.f328993f;
        View view2 = (View) h0Var.f292782d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$startAvatarAnimator$10", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$startAvatarAnimator$10", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((View) h0Var.f292782d).setTranslationX(0.0f);
        View view3 = (View) h0Var.f292782d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$startAvatarAnimator$10", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$startAvatarAnimator$10", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) n0.Y(linkedListH, 0);
        f0 f0Var = f0.f329013a;
        if (finderCommentInfo != null) {
            Object obj = list.get(2);
            kotlin.jvm.internal.o.d(obj);
            View viewFindViewById = ((View) obj).findViewById(R.id.ge9);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            f0Var.l(finderCommentInfo, (ImageView) viewFindViewById);
        }
        FinderCommentInfo finderCommentInfo2 = (FinderCommentInfo) n0.Y(linkedListH, 1);
        if (finderCommentInfo2 != null) {
            Object obj2 = list.get(1);
            kotlin.jvm.internal.o.d(obj2);
            View viewFindViewById2 = ((View) obj2).findViewById(R.id.ge7);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            f0Var.l(finderCommentInfo2, (ImageView) viewFindViewById2);
        }
        FinderCommentInfo finderCommentInfo3 = (FinderCommentInfo) n0.Y(linkedListH, 2);
        if (finderCommentInfo3 != null) {
            Object obj3 = list.get(0);
            kotlin.jvm.internal.o.d(obj3);
            View viewFindViewById3 = ((View) obj3).findViewById(R.id.f41552ge5);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            f0Var.l(finderCommentInfo3, (ImageView) viewFindViewById3);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
