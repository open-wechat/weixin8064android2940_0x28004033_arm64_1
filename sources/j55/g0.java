package j55;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.tencent.mm.ui.widget.cropview.RoundCropLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g0 implements View.OnTouchListener {

    /* renamed from: d */
    public boolean f277370d;

    /* renamed from: e */
    public final /* synthetic */ RoundCropLayout f277371e;

    public g0(RoundCropLayout roundCropLayout) {
        this.f277371e = roundCropLayout;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/cropview/RoundCropLayout$SimpleTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        RoundCropLayout roundCropLayout = this.f277371e;
        String str = roundCropLayout.f198275d;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f277370d = false;
        } else if (numValueOf != null && numValueOf.intValue() == 5 && motionEvent.getPointerCount() == 2) {
            this.f277370d = true;
        }
        ScaleGestureDetector scaleGestureDetector = roundCropLayout.f198286r;
        kotlin.jvm.internal.o.d(motionEvent);
        scaleGestureDetector.onTouchEvent(motionEvent);
        if (!this.f277370d) {
            GestureDetector gestureDetector = roundCropLayout.f198285q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(motionEvent);
            Collections.reverse(arrayList2);
            ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/ui/widget/cropview/RoundCropLayout$SimpleTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/ui/widget/cropview/RoundCropLayout$SimpleTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/cropview/RoundCropLayout$SimpleTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
