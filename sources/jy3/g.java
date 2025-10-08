package jy3;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f284717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f284718e;

    public g(i iVar, boolean z16) {
        this.f284718e = iVar;
        this.f284717d = z16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeExitAnimation$1");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        i iVar = this.f284718e;
        boolean z16 = this.f284717d;
        if (z16) {
            View view = iVar.f284697b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f - (0.2f * fFloatValue)));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeExitAnimation$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeExitAnimation$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            View view2 = iVar.f284697b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f - fFloatValue));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeExitAnimation$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeExitAnimation$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (fFloatValue != 0.0f) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iVar.f284697b.getLayoutParams();
            layoutParams.leftMargin = (int) (iVar.f284700e * fFloatValue);
            layoutParams.topMargin = (int) (iVar.f284701f * fFloatValue);
            ViewGroup viewGroup = (ViewGroup) iVar.f284697b.getParent();
            if (z16) {
                layoutParams.rightMargin = (int) ((viewGroup.getWidth() - (iVar.f284707l - (iVar.f284705j * fFloatValue))) - layoutParams.leftMargin);
                layoutParams.bottomMargin = (int) ((viewGroup.getHeight() - (iVar.f284706k - (iVar.f284704i * fFloatValue))) - layoutParams.topMargin);
            } else {
                layoutParams.rightMargin = (int) (((viewGroup.getWidth() * fFloatValue) - (iVar.f284702g * fFloatValue)) - layoutParams.leftMargin);
                layoutParams.bottomMargin = (int) (((viewGroup.getHeight() * fFloatValue) - (iVar.f284703h * fFloatValue)) - layoutParams.topMargin);
            }
            iVar.f284697b.setLayoutParams(layoutParams);
        }
        c cVar = iVar.f284699d;
        if (cVar != null) {
            cVar.b(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeExitAnimation$1");
    }
}
