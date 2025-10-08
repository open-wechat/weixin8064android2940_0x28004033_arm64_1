package iv3;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class h4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdSocialAttitudeView f272819d;

    public h4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272819d = adSocialAttitudeView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int i16 = AdSocialAttitudeView.f153652w1;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        AdSocialAttitudeView adSocialAttitudeView = this.f272819d;
        GestureDetector gestureDetector = adSocialAttitudeView.f153670r1;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (gestureDetector == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$2");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        GestureDetector gestureDetector2 = adSocialAttitudeView.f153670r1;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector2.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(gestureDetector2, zOnTouchEvent, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialAttitudeView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$2");
        return zOnTouchEvent;
    }
}
