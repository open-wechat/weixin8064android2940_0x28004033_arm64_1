package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382722d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382722d = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f382722d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t0 t0Var = (t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382722d;
        s sVar = professionalCameraKitPluginLayout.H;
        if (sVar.d().getVisibility() == 0) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(sVar.d(), "scaleX", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(sVar.d(), "alpha", 1.0f, 0.0f);
            sVar.d().setPivotX(sVar.f382710y);
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.addListener(new b(sVar));
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
        }
        if (professionalCameraKitPluginLayout.getKitContext().A3(10) == 0) {
            li3.a.I3(professionalCameraKitPluginLayout.getKitContext(), 10, 4, null, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
