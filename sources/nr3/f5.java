package nr3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f5 {

    /* renamed from: a, reason: collision with root package name */
    public final View f313632a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f313633b;

    /* renamed from: c, reason: collision with root package name */
    public AnimatorSet f313634c;

    /* renamed from: d, reason: collision with root package name */
    public AnimatorSet f313635d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f313636e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f313637f = false;

    /* renamed from: g, reason: collision with root package name */
    public final Context f313638g;

    public f5(View view, Object obj, Context context, boolean z16, int i16, int i17) {
        int i18;
        Object obj2;
        ObjectAnimator objectAnimatorOfFloat;
        this.f313632a = view;
        this.f313633b = obj;
        this.f313638g = context;
        SnsMethodCalculate.markStartTimeMs("initAnimators", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        SnsMethodCalculate.markStartTimeMs("getRoateInAnim", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(0L);
        ObjectAnimator objectAnimatorOfFloat3 = z16 ? ObjectAnimator.ofFloat((Object) null, "rotationY", -180.0f, 10.0f) : ObjectAnimator.ofFloat((Object) null, "rotationY", 180.0f, -10.0f);
        long j16 = i16;
        objectAnimatorOfFloat3.setDuration(j16);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(0L);
        long j17 = i16 / 2;
        objectAnimatorOfFloat4.setStartDelay(j17);
        ObjectAnimator objectAnimatorOfFloat5 = z16 ? ObjectAnimator.ofFloat((Object) null, "rotationY", 10.0f, 0.0f) : ObjectAnimator.ofFloat((Object) null, "rotationY", -10.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(j16);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        animatorSet.play(objectAnimatorOfFloat5).after(objectAnimatorOfFloat3);
        SnsMethodCalculate.markEndTimeMs("getRoateInAnim", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        this.f313634c = animatorSet;
        SnsMethodCalculate.markStartTimeMs("getRoateOutAnim", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        if (z16) {
            i18 = 2;
            obj2 = null;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "rotationY", 0.0f, 190.0f);
        } else {
            i18 = 2;
            obj2 = null;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "rotationY", 0.0f, -190.0f);
        }
        objectAnimatorOfFloat.setDuration(j16);
        float[] fArr = new float[i18];
        // fill-array-data instruction
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(obj2, "alpha", fArr);
        objectAnimatorOfFloat6.setDuration(0L);
        objectAnimatorOfFloat6.setStartDelay(j17);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat6);
        SnsMethodCalculate.markEndTimeMs("getRoateOutAnim", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        this.f313635d = animatorSet2;
        this.f313634c.addListener(new d5(this));
        this.f313635d.addListener(new e5(this));
        SnsMethodCalculate.markEndTimeMs("initAnimators", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        SnsMethodCalculate.markStartTimeMs("setCameraDistance", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        float f16 = view.getContext().getResources().getDisplayMetrics().density * i17;
        view.setCameraDistance(f16);
        if (obj instanceof View) {
            ((View) obj).setCameraDistance(f16);
        }
        SnsMethodCalculate.markEndTimeMs("setCameraDistance", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        if (!this.f313637f) {
            SnsMethodCalculate.markStartTimeMs("flipCard", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
            boolean z16 = this.f313636e;
            View view = this.f313632a;
            Object obj = this.f313633b;
            if (z16) {
                this.f313634c.setTarget(obj);
                this.f313635d.setTarget(view);
                this.f313634c.start();
                this.f313635d.start();
                this.f313636e = false;
            } else {
                this.f313634c.setTarget(view);
                this.f313635d.setTarget(obj);
                this.f313634c.start();
                this.f313635d.start();
                this.f313636e = true;
            }
            SnsMethodCalculate.markEndTimeMs("flipCard", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        }
        SnsMethodCalculate.markEndTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
    }
}
