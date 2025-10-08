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
public class b extends a {
    @Override // sv3.c
    public Rect d() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FallDownGLScene");
        Rect rect = new Rect();
        int i16 = 0;
        do {
            sv3.b bVar = this.f359369a;
            int iA = (int) p0.a(bVar.f359363b, bVar.f359364c);
            e(rect, (int) p0.a(iA / 2, bVar.f359366e - r8), (int) p0.a(bVar.f359367f / 2, (-bVar.f359364c) * 4), iA);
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
                SnsMethodCalculate.markEndTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FallDownGLScene");
                return rect;
            }
            i16++;
        } while (i16 <= 30);
        SnsMethodCalculate.markEndTimeMs("genSpritePosition", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FallDownGLScene");
        return rect;
    }

    @Override // tv3.a
    public void f(qv3.c cVar, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("startSpriteAnim", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FallDownGLScene");
        int iA = (int) p0.a(this.f359370b, this.f359371c);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cVar, "alpha", 0.0f, 0.0f);
        int iA2 = (int) p0.a(0.0f, 2000.0f);
        objectAnimatorOfFloat.setDuration(iA2);
        int i26 = this.f359369a.f359365d - iA2;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cVar, "translationY", 0.0f, (int) ((iA * i26) / 1000.0f));
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.setDuration(i26 + 100);
        int iAbs = i17 < 0 ? (Math.abs(i17 + (i19 / 2)) * 1000) / iA : 0;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cVar, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat3.setDuration(400L);
        if (iAbs > 0) {
            objectAnimatorOfFloat3.setStartDelay(iAbs);
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cVar, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setStartDelay(i26 - 300);
        objectAnimatorOfFloat4.setDuration(300);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).after(objectAnimatorOfFloat);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("startSpriteAnim", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.FallDownGLScene");
    }
}
