package y62;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class x8 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f432138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b9 f432139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f432140f;

    public x8(boolean z16, b9 b9Var, di5.a aVar) {
        this.f432138d = z16;
        this.f432139e = b9Var;
        this.f432140f = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b9 b9Var = this.f432139e;
        View viewF3 = b9Var.F3(R.id.tcu);
        boolean z16 = this.f432138d;
        if (viewF3 != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorAiAssistantBannerController$startAnimation$1$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorAiAssistantBannerController$startAnimation$1$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewF32 = b9Var.F3(R.id.f41987td3);
        if (viewF32 != null) {
            int i17 = z16 ? 8 : 0;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(viewF32, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorAiAssistantBannerController$startAnimation$1$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF32.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewF32, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorAiAssistantBannerController$startAnimation$1$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewP3 = b9Var.P3();
        if (viewP3 != null) {
            viewP3.requestLayout();
        }
        di5.a aVar = this.f432140f;
        if (aVar != null) {
            aVar.invoke();
        }
        if (!z16) {
            b9.N3(b9Var, true);
            return;
        }
        kotlinx.coroutines.q2 q2Var = b9Var.f430286p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        b9 b9Var2 = this.f432139e;
        b9Var2.f430286p = ld2.u.d(b9Var2, null, null, new w8(b9Var2, null), 3, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f432138d) {
            b9.N3(this.f432139e, false);
        }
    }
}
