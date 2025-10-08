package a25;

import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import k53.t;

/* loaded from: classes3.dex */
public final class r implements k53.h {

    /* renamed from: a */
    public final t f851a;

    /* renamed from: b */
    public final MotionEvent f852b;

    public r(t trigger, MotionEvent e16) {
        kotlin.jvm.internal.o.g(trigger, "trigger");
        kotlin.jvm.internal.o.g(e16, "e");
        this.f851a = trigger;
        this.f852b = e16;
    }

    @Override // k53.h
    public t a() {
        return this.f851a;
    }

    @Override // k53.h
    public void b(j53.b gesture, j53.e pageGesture) {
        kotlin.jvm.internal.o.g(gesture, "gesture");
        kotlin.jvm.internal.o.g(pageGesture, "pageGesture");
        if (this.f851a == t.f286393s) {
            ((PreviewGestureContainer) gesture).f139821w1.onDoubleTap(this.f852b);
        }
    }
}
