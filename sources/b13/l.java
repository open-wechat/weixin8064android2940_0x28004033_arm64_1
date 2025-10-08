package b13;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.location.ui.PoiPoint;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ PoiPoint f11019d;

    public l(PoiPoint poiPoint) {
        this.f11019d = poiPoint;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        PoiPoint poiPoint = this.f11019d;
        if (valueAnimator == poiPoint.f135969q) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            m2.j("MicroMsg.PoiPoint", "greenRadiusChangeAnim, val: %s.", Integer.valueOf(iIntValue));
            poiPoint.f135964i = iIntValue;
        } else if (valueAnimator == poiPoint.f135970r) {
            int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            m2.j("MicroMsg.PoiPoint", "whiteRadiusChangeAnim, val: %s.", Integer.valueOf(iIntValue2));
            poiPoint.f135966n = iIntValue2;
        } else if (valueAnimator == poiPoint.f135971s) {
            int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            m2.j("MicroMsg.PoiPoint", "greenLineChangeAnim, val: %s.", Integer.valueOf(iIntValue3));
            poiPoint.f135968p = iIntValue3;
        }
        if (poiPoint.f135972t) {
            poiPoint.f135960e.updateMarkerView(poiPoint);
        }
    }
}
