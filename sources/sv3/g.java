package sv3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import bv3.p0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class g extends a {
    @Override // sv3.c
    public Rect d() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.RoateScene2");
        Rect rect = new Rect();
        int i16 = 0;
        do {
            b bVar = this.f359369a;
            int iA = (int) p0.a(bVar.f359363b, bVar.f359364c);
            float f16 = iA / 2;
            e(rect, (int) p0.a(f16, bVar.f359366e - r7), (int) p0.a(f16, bVar.f359367f - r7), iA);
            int i17 = 0;
            while (true) {
                ArrayList arrayList = this.f359373e;
                if (i17 >= arrayList.size()) {
                    z16 = false;
                    break;
                }
                if (Rect.intersects((Rect) arrayList.get(i17), rect)) {
                    z16 = true;
                    break;
                }
                i17++;
            }
            if (!z16) {
                SnsMethodCalculate.markEndTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.RoateScene2");
                return rect;
            }
            i16++;
        } while (i16 <= 30);
        SnsMethodCalculate.markEndTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.RoateScene2");
        return rect;
    }

    @Override // sv3.a
    public void f(View view, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("startSpriteAnim", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.RoateScene2");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 0.0f);
        int iA = (int) p0.a(0.0f, 2000.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setDuration(iA);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.setDuration(3000L);
        objectAnimatorOfFloat2.start();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat5.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat6.setDuration(500L);
        objectAnimatorOfFloat6.setStartDelay(2600L);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat7.setStartDelay(2600L);
        objectAnimatorOfFloat7.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat8.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat8.setDuration(500L);
        int i26 = this.f359369a.f359365d;
        if ((i26 - 3000) - iA > 0) {
            objectAnimatorOfFloat8.setStartDelay(2500L);
        } else {
            int i27 = (i26 - iA) - 500;
            if (i27 < 0) {
                i27 = 0;
            }
            objectAnimatorOfFloat8.setStartDelay(i27);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8).after(objectAnimatorOfFloat);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("startSpriteAnim", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.RoateScene2");
    }
}
