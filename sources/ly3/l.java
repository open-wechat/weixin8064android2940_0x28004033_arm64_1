package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class l extends y {

    /* renamed from: c, reason: collision with root package name */
    public final AnimatorSet f301366c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f301367d;

    public l(MMActivity mMActivity, au3.x jumpAnimInfo) {
        kotlin.jvm.internal.o.g(jumpAnimInfo, "jumpAnimInfo");
        this.f301409a = mMActivity;
        View viewC = jumpAnimInfo.c();
        ArrayList arrayList = new ArrayList();
        List listH = jumpAnimInfo.h();
        List list = ph5.p0.f327427d;
        arrayList.addAll(listH == null ? list : listH);
        List listK = jumpAnimInfo.k();
        arrayList.addAll(listK != null ? listK : list);
        if (viewC == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new g(viewC));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addListener(new h(this, jumpAnimInfo));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new i(arrayList));
        valueAnimatorOfFloat2.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f301366c = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new j(this, viewC, arrayList, jumpAnimInfo));
    }

    @Override // ly3.y
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        boolean z16 = false;
        AnimatorSet animatorSet = this.f301366c;
        if (animatorSet != null && animatorSet.isStarted()) {
            z16 = true;
        }
        if (!z16) {
            if (animatorSet != null) {
                animatorSet.setStartDelay(j16);
            }
            if (animatorSet != null) {
                animatorSet.start();
            }
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
    }
}
