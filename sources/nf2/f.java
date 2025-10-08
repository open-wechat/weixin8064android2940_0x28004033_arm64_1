package nf2;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f310851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f310852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f310853f;

    public f(View view, BaseFinderFeed baseFinderFeed, int i16) {
        this.f310851d = view;
        this.f310852e = baseFinderFeed;
        this.f310853f = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f310851d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshItemBlink$1", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshItemBlink$1", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        BaseFinderFeed baseFinderFeed = this.f310852e;
        baseFinderFeed.O0(false);
        baseFinderFeed.N0(false);
        m2.j("MemberCommonConvert.kt", "blinkView cancel, gone " + this.f310853f, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f310851d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshItemBlink$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshItemBlink$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        BaseFinderFeed baseFinderFeed = this.f310852e;
        baseFinderFeed.O0(false);
        baseFinderFeed.N0(false);
        m2.j("MemberCommonConvert.kt", "blinkView end, gone " + this.f310853f, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MemberCommonConvert.kt", "blinkView start, gone " + this.f310853f, null);
    }
}
