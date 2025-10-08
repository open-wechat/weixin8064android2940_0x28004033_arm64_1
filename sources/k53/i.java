package k53;

import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;

/* loaded from: classes3.dex */
public final class i implements f {

    /* renamed from: a */
    public final t f286351a;

    /* renamed from: b */
    public final MotionEvent f286352b;

    public i(t trigger, MotionEvent e16) {
        kotlin.jvm.internal.o.g(trigger, "trigger");
        kotlin.jvm.internal.o.g(e16, "e");
        this.f286351a = trigger;
        this.f286352b = e16;
    }

    @Override // k53.h
    public t a() {
        return this.f286351a;
    }

    @Override // k53.h
    public void b(j53.b gesture, j53.e pageGesture) {
        kotlin.jvm.internal.o.g(gesture, "gesture");
        kotlin.jvm.internal.o.g(pageGesture, "pageGesture");
        if (this.f286351a == t.f286391q) {
            ((PreviewGestureContainer) gesture).f139821w1.onLongPress(this.f286352b);
        }
    }
}
