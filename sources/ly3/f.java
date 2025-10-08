package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class f extends w {

    /* renamed from: c, reason: collision with root package name */
    public final AnimatorSet f301340c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f301341d;

    public f(MMActivity mMActivity, au3.x jumpAnimInfo) {
        kotlin.jvm.internal.o.g(jumpAnimInfo, "jumpAnimInfo");
        this.f301405a = mMActivity;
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
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(viewC));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addListener(new b(this, jumpAnimInfo));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new c(arrayList));
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.setStartDelay(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f301340c = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new d(arrayList, jumpAnimInfo, this, viewC));
    }

    @Override // ly3.w
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        boolean z16 = false;
        AnimatorSet animatorSet = this.f301340c;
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
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
    }
}
