package jy3;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f284710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f284711e;

    public d(f fVar, boolean z16) {
        this.f284711e = fVar;
        this.f284710d = z16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation$1");
        SnsMethodCalculate.markStartTimeMs("access$008", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
        f fVar = this.f284711e;
        fVar.f284714o++;
        SnsMethodCalculate.markEndTimeMs("access$008", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = fVar.f284697b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f - fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeEnterAnimation$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeEnterAnimation$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (fFloatValue != 1.0f) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fVar.f284697b.getLayoutParams();
            layoutParams.leftMargin = (int) (fVar.f284700e * fFloatValue);
            layoutParams.topMargin = (int) (fVar.f284701f * fFloatValue);
            ViewGroup viewGroup = (ViewGroup) fVar.f284697b.getParent();
            if (this.f284710d) {
                layoutParams.rightMargin = (int) ((viewGroup.getWidth() - (fVar.f284707l - (fVar.f284705j * fFloatValue))) - layoutParams.leftMargin);
                layoutParams.bottomMargin = (int) ((viewGroup.getHeight() - (fVar.f284706k - (fVar.f284704i * fFloatValue))) - layoutParams.topMargin);
            } else {
                layoutParams.rightMargin = (int) (((viewGroup.getWidth() * fFloatValue) - (fVar.f284702g * fFloatValue)) - layoutParams.leftMargin);
                layoutParams.bottomMargin = (int) (((viewGroup.getHeight() * fFloatValue) - (fVar.f284703h * fFloatValue)) - layoutParams.topMargin);
            }
            fVar.f284697b.setLayoutParams(layoutParams);
        }
        c cVar = fVar.f284699d;
        if (cVar != null) {
            cVar.b(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation$1");
    }
}
