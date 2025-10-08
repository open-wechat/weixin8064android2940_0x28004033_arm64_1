package cn2;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsView;
import com.tencent.mm.plugin.finder.live.view.u2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb5.o f25462d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(vb5.o oVar) {
        super(1);
        this.f25462d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        vb5.o oVar = this.f25462d;
        if (zBooleanValue) {
            if (oVar != null) {
                ((FinderLiveCameraOptBeautyPowerfulDetailsView) oVar).b(true);
            }
        } else if (oVar != null) {
            FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = (FinderLiveCameraOptBeautyPowerfulDetailsView) oVar;
            m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#showSelf", null);
            Animator animator = finderLiveCameraOptBeautyPowerfulDetailsView.f109412e;
            if (animator != null && animator.isRunning()) {
                m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#showSelf visibilityAnimator isRunning", null);
            } else {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(finderLiveCameraOptBeautyPowerfulDetailsView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.addListener(new u2(finderLiveCameraOptBeautyPowerfulDetailsView));
                objectAnimatorOfFloat.start();
                finderLiveCameraOptBeautyPowerfulDetailsView.f109412e = objectAnimatorOfFloat;
            }
        }
        return oh5.f0.f319900a;
    }
}
