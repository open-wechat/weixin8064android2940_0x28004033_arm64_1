package k53;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r extends e {

    /* renamed from: c */
    public final GestureDetector f286372c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context) {
        super("tap");
        kotlin.jvm.internal.o.g(context, "context");
        this.f286372c = new GestureDetector(context, new q(this));
    }

    @Override // k53.e
    public boolean b(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((ArrayList) this.f286350b).clear();
        GestureDetector gestureDetector = this.f286372c;
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/media/view/gesture/controller/TapController", "handleSyncTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/media/view/gesture/controller/TapController", "handleSyncTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
