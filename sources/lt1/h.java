package lt1;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class h implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300340d;

    public h(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300340d = springLuckyEggActivity;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        boolean zB = kotlin.jvm.internal.o.b((Boolean) obj, Boolean.TRUE);
        SpringLuckyEggActivity springLuckyEggActivity = this.f300340d;
        if (zB) {
            z zVar = springLuckyEggActivity.f92064g;
            if (zVar == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar.f300399l.setVisibility(4);
            z zVar2 = springLuckyEggActivity.f92064g;
            if (zVar2 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar2.f300389b.x();
            z zVar3 = springLuckyEggActivity.f92064g;
            if (zVar3 != null) {
                zVar3.f300389b.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
        }
        long j16 = springLuckyEggActivity.f92066i;
        springLuckyEggActivity.getClass();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(View.ROTATION_X, Keyframe.ofFloat(0.0f, 90.0f), Keyframe.ofFloat(1.0f, 0.0f));
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(1.0f, 1.0f);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(View.SCALE_X, keyframeOfFloat, keyframeOfFloat2);
        PropertyValuesHolder propertyValuesHolderOfKeyframe3 = PropertyValuesHolder.ofKeyframe(View.SCALE_Y, keyframeOfFloat, keyframeOfFloat2);
        PropertyValuesHolder propertyValuesHolderOfKeyframe4 = PropertyValuesHolder.ofKeyframe(View.ALPHA, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(1.0f, 1.0f));
        PropertyValuesHolder propertyValuesHolderOfKeyframe5 = PropertyValuesHolder.ofKeyframe(View.Y, Keyframe.ofFloat(0.0f, -50.0f), Keyframe.ofFloat(0.5f, -610.0f), Keyframe.ofFloat(1.0f, 0.0f));
        z zVar4 = springLuckyEggActivity.f92064g;
        if (zVar4 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(zVar4.f300399l, propertyValuesHolderOfKeyframe, propertyValuesHolderOfKeyframe2, propertyValuesHolderOfKeyframe3, propertyValuesHolderOfKeyframe4, propertyValuesHolderOfKeyframe5);
        kotlin.jvm.internal.o.f(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        if (jCurrentTimeMillis < 2000) {
            objectAnimatorOfPropertyValuesHolder.setStartDelay(2000 - jCurrentTimeMillis);
            m2.s("MicroMsg.SpringLuckyEggActivity", "animator start delay " + objectAnimatorOfPropertyValuesHolder.getStartDelay(), null);
        }
        objectAnimatorOfPropertyValuesHolder.setDuration(550L);
        objectAnimatorOfPropertyValuesHolder.addListener(new e(springLuckyEggActivity, j16));
        objectAnimatorOfPropertyValuesHolder.start();
        pp.n nVar = (pp.n) springLuckyEggActivity.P6().f300336q.getValue();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18916, ht1.k.f264786e, "", 1, "", "", "", "", "", ht1.k.f264788g, Long.valueOf(nVar != null ? nVar.f329329u : 0L));
    }
}
