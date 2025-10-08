package y62;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ce implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge f430370d;

    public ce(ge geVar) {
        this.f430370d = geVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController$onViewMount$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ge geVar = this.f430370d;
        GestureDetector gestureDetector = geVar.f430732s;
        boolean zOnTouchEvent = false;
        if (gestureDetector != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(motionEvent);
            Collections.reverse(arrayList2);
            ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController$onViewMount$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
            ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController$onViewMount$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        boolean z16 = zOnTouchEvent;
        com.tencent.mm.sdk.platformtools.m2.j(geVar.f430726m, "[setOnTouchListener] consumed = " + z16, null);
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController$onViewMount$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
