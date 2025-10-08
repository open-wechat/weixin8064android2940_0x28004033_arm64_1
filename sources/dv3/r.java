package dv3;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class r implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ t f216515d;

    public r(t tVar) {
        this.f216515d = tVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewB;
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$setClickEvent$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        t tVar = this.f216515d;
        if (action == 0) {
            View viewB2 = t.B(tVar);
            if (viewB2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewB2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewB2, "com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if ((action == 1 || action == 3) && (viewB = t.B(tVar)) != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(viewB, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$setClickEvent$2");
        return false;
    }
}
