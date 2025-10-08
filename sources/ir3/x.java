package ir3;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ AdGalleryOpenAppHalfScreenHelper f272215d;

    public x(AdGalleryOpenAppHalfScreenHelper adGalleryOpenAppHalfScreenHelper) {
        this.f272215d = adGalleryOpenAppHalfScreenHelper;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$showBottomSheet$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdGalleryOpenAppHalfScreenHelper$showBottomSheet$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        AdGalleryOpenAppHalfScreenHelper adGalleryOpenAppHalfScreenHelper = this.f272215d;
        if (action == 0) {
            SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaBottomBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            FrameLayout frameLayout = adGalleryOpenAppHalfScreenHelper.f152920v;
            SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaBottomBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        } else if (action == 1 || action == 3) {
            SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaBottomBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            FrameLayout frameLayout2 = adGalleryOpenAppHalfScreenHelper.f152920v;
            SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaBottomBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(4);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdGalleryOpenAppHalfScreenHelper$showBottomSheet$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$showBottomSheet$2");
        return false;
    }
}
