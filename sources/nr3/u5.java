package nr3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class u5 {

    /* renamed from: a, reason: collision with root package name */
    public final View f313874a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f313875b;

    /* renamed from: c, reason: collision with root package name */
    public AnimatorSet f313876c;

    /* renamed from: d, reason: collision with root package name */
    public AnimatorSet f313877d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f313878e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f313879f = false;

    /* renamed from: g, reason: collision with root package name */
    public final Context f313880g;

    /* renamed from: h, reason: collision with root package name */
    public t5 f313881h;

    public u5(View view, Object obj, Context context, boolean z16, int i16, int i17) {
        int i18;
        Object obj2;
        ObjectAnimator objectAnimatorOfFloat;
        this.f313874a = view;
        this.f313875b = obj;
        this.f313880g = context;
        SnsMethodCalculate.markStartTimeMs("initAnimators", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        SnsMethodCalculate.markStartTimeMs("getRoateInAnim", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(0L);
        ObjectAnimator objectAnimatorOfFloat3 = z16 ? ObjectAnimator.ofFloat((Object) null, "rotationY", -180.0f, 0.0f) : ObjectAnimator.ofFloat((Object) null, "rotationY", 180.0f, 0.0f);
        long j16 = i16;
        objectAnimatorOfFloat3.setDuration(j16);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(0L);
        long j17 = i16 / 2;
        objectAnimatorOfFloat4.setStartDelay(j17);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        SnsMethodCalculate.markEndTimeMs("getRoateInAnim", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        this.f313876c = animatorSet;
        SnsMethodCalculate.markStartTimeMs("getRoateOutAnim", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        if (z16) {
            i18 = 2;
            obj2 = null;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "rotationY", 0.0f, 180.0f);
        } else {
            i18 = 2;
            obj2 = null;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "rotationY", 0.0f, -180.0f);
        }
        objectAnimatorOfFloat.setDuration(j16);
        float[] fArr = new float[i18];
        // fill-array-data instruction
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(obj2, "alpha", fArr);
        objectAnimatorOfFloat5.setDuration(0L);
        objectAnimatorOfFloat5.setStartDelay(j17);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat5);
        SnsMethodCalculate.markEndTimeMs("getRoateOutAnim", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        this.f313877d = animatorSet2;
        this.f313876c.addListener(new r5(this));
        this.f313877d.addListener(new s5(this));
        SnsMethodCalculate.markEndTimeMs("initAnimators", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        SnsMethodCalculate.markStartTimeMs("setCameraDistance", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        float f16 = view.getContext().getResources().getDisplayMetrics().density * i17;
        view.setCameraDistance(f16);
        if (obj instanceof View) {
            ((View) obj).setCameraDistance(f16);
        }
        SnsMethodCalculate.markEndTimeMs("setCameraDistance", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
    }

    public static /* synthetic */ t5 a(u5 u5Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        t5 t5Var = u5Var.f313881h;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        return t5Var;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        if (!this.f313879f) {
            SnsMethodCalculate.markStartTimeMs("flipCard", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
            boolean z16 = this.f313878e;
            View view = this.f313874a;
            Object obj = this.f313875b;
            if (z16) {
                this.f313876c.setTarget(obj);
                this.f313877d.setTarget(view);
                this.f313876c.start();
                this.f313877d.start();
                this.f313878e = false;
            } else {
                this.f313876c.setTarget(view);
                this.f313877d.setTarget(obj);
                this.f313876c.start();
                this.f313877d.start();
                this.f313878e = true;
            }
            SnsMethodCalculate.markEndTimeMs("flipCard", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
        }
        SnsMethodCalculate.markEndTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
    }
}
