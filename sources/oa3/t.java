package oa3;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class t implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ GestureDetector f317542d;

    public t(GestureDetector gestureDetector) {
        this.f317542d = gestureDetector;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/view/WxMaxSizeRecyclerView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnTouchEvent = false;
        if (view instanceof WxRecyclerView) {
            GestureDetector gestureDetector = this.f317542d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(motionEvent);
            Collections.reverse(arrayList2);
            ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/music/ui/view/WxMaxSizeRecyclerView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
            ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/music/ui/view/WxMaxSizeRecyclerView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/music/ui/view/WxMaxSizeRecyclerView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}
