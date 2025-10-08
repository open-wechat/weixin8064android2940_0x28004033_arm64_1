package aw3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TwistDegreeView f10187d;

    public x(TwistDegreeView twistDegreeView) {
        this.f10187d = twistDegreeView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView$1");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f10187d.f154161t, 0.9f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new w(this));
        valueAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView$1");
    }
}
