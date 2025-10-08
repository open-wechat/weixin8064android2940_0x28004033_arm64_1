package gt1;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureDetector f255729d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(GestureDetector gestureDetector) {
        super(1);
        this.f255729d = gestureDetector;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent event = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(event, "event");
        GestureDetector gestureDetector = this.f255729d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$1", "invoke", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$1", "invoke", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return f0.f319900a;
    }
}
