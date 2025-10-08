package a25;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k extends k53.e {

    /* renamed from: c */
    public final GestureDetector f836c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super("double-tap");
        kotlin.jvm.internal.o.g(context, "context");
        this.f836c = new GestureDetector(context, new j(this));
    }

    @Override // k53.e
    public boolean b(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((ArrayList) this.f286350b).clear();
        GestureDetector gestureDetector = this.f836c;
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/media/chat/legacy/DoubleTapController", "handleSyncTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/media/chat/legacy/DoubleTapController", "handleSyncTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
