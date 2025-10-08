package tv3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import bv3.p0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c extends a {
    @Override // sv3.c
    public Rect d() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FloatUpGLScene");
        Rect rect = new Rect();
        int i16 = 0;
        do {
            sv3.b bVar = this.f359369a;
            int iA = (int) p0.a(bVar.f359363b, bVar.f359364c);
            int i17 = bVar.f359367f;
            e(rect, (int) p0.a(iA / 2, bVar.f359366e - r8), (int) p0.a(i17 / 2, i17 + (bVar.f359364c * 4)), iA);
            int i18 = 0;
            while (true) {
                ArrayList arrayList = this.f359373e;
                if (i18 >= arrayList.size()) {
                    z16 = false;
                    break;
                }
                if (Rect.intersects((Rect) arrayList.get(i18), rect)) {
                    z16 = true;
                    break;
                }
                i18++;
            }
            if (!z16) {
                SnsMethodCalculate.markEndTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FloatUpGLScene");
                return rect;
            }
            i16++;
        } while (i16 <= 30);
        SnsMethodCalculate.markEndTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FloatUpGLScene");
        return rect;
    }

    @Override // tv3.a
    public void f(qv3.c cVar, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("startSpriteAnim", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FloatUpGLScene");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cVar, "alpha", 0.0f, 0.0f);
        int iA = (int) p0.a(0.0f, 2000.0f);
        objectAnimatorOfFloat.setDuration(iA);
        int iA2 = (int) p0.a(this.f359370b, this.f359371c);
        sv3.b bVar = this.f359369a;
        int i26 = bVar.f359365d - iA;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cVar, "translationY", 0.0f, -((int) ((iA2 * i26) / 1000.0f)));
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.setDuration(i26 + 100);
        int i27 = (i17 - bVar.f359367f) - (i19 / 2);
        int i28 = i27 > 0 ? (i27 * 1000) / iA2 : 0;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cVar, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
        if (i28 > 0) {
            objectAnimatorOfFloat3.setStartDelay(i28);
        }
        objectAnimatorOfFloat3.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cVar, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setStartDelay(i26 - 300);
        objectAnimatorOfFloat4.setDuration(300);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).after(objectAnimatorOfFloat);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("startSpriteAnim", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FloatUpGLScene");
    }
}
