package t42;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.autogen.events.FinderJumperDescTopLeftStateEvent;
import dl.mb;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f4 extends e4 {

    /* renamed from: f */
    public final /* synthetic */ View f360916f;

    /* renamed from: g */
    public final /* synthetic */ g4 f360917g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(View view, g4 g4Var, long j16, int i16) {
        super(j16, i16);
        this.f360916f = view;
        this.f360917g = g4Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f360916f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver$transformView$1$scaleYAnimator$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver$transformView$1$scaleYAnimator$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        g4 g4Var = this.f360917g;
        g4Var.getClass();
        g4Var.G(19, y42.i0.f429557v.a(this.f360874d, this.f360875e));
        y42.o0[] o0VarArr = y42.o0.f429658d;
        FinderJumperDescTopLeftStateEvent finderJumperDescTopLeftStateEvent = new FinderJumperDescTopLeftStateEvent();
        long j16 = g4Var.f12657f;
        mb mbVar = finderJumperDescTopLeftStateEvent.f51628g;
        mbVar.f213582a = j16;
        mbVar.f213583b = 1;
        finderJumperDescTopLeftStateEvent.e();
        g4Var.f360938z = false;
    }
}
