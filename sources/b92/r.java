package b92;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureDetector f13350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13351e;

    public r(GestureDetector gestureDetector, KTVInteractiveWidget kTVInteractiveWidget) {
        this.f13350d = gestureDetector;
        this.f13351e = kTVInteractiveWidget;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$setupTouchAnimation$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GestureDetector gestureDetector = this.f13350d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$setupTouchAnimation$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$setupTouchAnimation$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        int action = motionEvent.getAction();
        KTVInteractiveWidget kTVInteractiveWidget = this.f13351e;
        if (action == 0) {
            kotlin.jvm.internal.o.d(view);
            float f16 = kTVInteractiveWidget.f105778m;
            view.animate().setDuration(kTVInteractiveWidget.f105780o).scaleX(f16).scaleY(f16).start();
        } else {
            if (action != 1 && action != 3) {
                z16 = false;
                ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$setupTouchAnimation$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return z16;
            }
            kotlin.jvm.internal.o.d(view);
            float f17 = kTVInteractiveWidget.f105779n;
            view.animate().setDuration(kTVInteractiveWidget.f105780o).scaleX(f17).scaleY(f17).start();
        }
        z16 = true;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$setupTouchAnimation$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
