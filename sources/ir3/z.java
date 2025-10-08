package ir3;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdOpenAppHalfScreenHelper f272217d;

    public z(AdOpenAppHalfScreenHelper adOpenAppHalfScreenHelper) {
        this.f272217d = adOpenAppHalfScreenHelper;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        FrameLayout frameLayoutQ;
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper$showBottomSheet$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdOpenAppHalfScreenHelper$showBottomSheet$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        AdOpenAppHalfScreenHelper adOpenAppHalfScreenHelper = this.f272217d;
        if (action == 0) {
            FrameLayout frameLayoutQ2 = AdOpenAppHalfScreenHelper.q(adOpenAppHalfScreenHelper);
            if (frameLayoutQ2 != null) {
                frameLayoutQ2.setVisibility(0);
            }
        } else if ((action == 1 || action == 3) && (frameLayoutQ = AdOpenAppHalfScreenHelper.q(adOpenAppHalfScreenHelper)) != null) {
            frameLayoutQ.setVisibility(4);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdOpenAppHalfScreenHelper$showBottomSheet$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper$showBottomSheet$2");
        return false;
    }
}
