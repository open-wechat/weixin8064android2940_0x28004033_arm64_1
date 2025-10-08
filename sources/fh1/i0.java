package fh1;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;

/* loaded from: classes6.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoamLiteTaskDetailUI f229258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(RoamLiteTaskDetailUI roamLiteTaskDetailUI) {
        super(0);
        this.f229258d = roamLiteTaskDetailUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f229258d.getContext(), R.anim.fw);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        return animationLoadAnimation;
    }
}
