package iv3;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class g4 implements GestureDetector.OnDoubleTapListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdSocialAttitudeView f272808d;

    public g4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272808d = adSocialAttitudeView;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$1", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        AdSocialAttitudeView adSocialAttitudeView = this.f272808d;
        String strA = AdSocialAttitudeView.a(adSocialAttitudeView);
        StringBuilder sb6 = new StringBuilder("onDoubleTap, mSupportDoubleTap is ");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        boolean z16 = adSocialAttitudeView.f153672s1;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j(strA, sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        boolean z17 = adSocialAttitudeView.f153672s1;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (!z17) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$1", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
            return false;
        }
        if (adSocialAttitudeView.m()) {
            com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "onDoubleTap, do liked", null);
            boolean zB = AdSocialAttitudeView.b(adSocialAttitudeView, false);
            ie0.a.i(zB, this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$1", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
            return zB;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        long j16 = adSocialAttitudeView.N;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (jCurrentTimeMillis - j16 > 800) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            adSocialAttitudeView.N = jCurrentTimeMillis2;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            nr3.z2 z2Var = nr3.z2.f313937a;
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            SnsInfo snsInfo = adSocialAttitudeView.f153675u;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            SnsMethodCalculate.markStartTimeMs("onAdLikedStateDoubleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            StringBuilder sb7 = new StringBuilder("onAdLikedStateDoubleTap() called with: snsInfo = ");
            sb7.append(snsInfo);
            sb7.append(", model snsId is ");
            sb7.append(snsInfo != null ? snsInfo.getSnsId() : null);
            sb7.append(", snsIdStr is ");
            sb7.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
            com.tencent.mm.sdk.platformtools.m2.j("AdInteractHelper", sb7.toString(), null);
            ((kotlinx.coroutines.flow.p2) nr3.z2.f313945i).e(snsInfo);
            SnsMethodCalculate.markEndTimeMs("onAdLikedStateDoubleTap", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "already liked and double tap", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(AdSocialAttitudeView.a(adSocialAttitudeView), "already liked and double tap, you must click button slowly", null);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$1", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
        SnsMethodCalculate.markEndTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
        AdSocialAttitudeView adSocialAttitudeView = this.f272808d;
        com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "onSingleTapConfirmed", null);
        boolean zB = AdSocialAttitudeView.b(adSocialAttitudeView, true);
        SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$1");
        return zB;
    }
}
