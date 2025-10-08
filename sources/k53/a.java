package k53;

import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;

/* loaded from: classes3.dex */
public final class a implements h {

    /* renamed from: a */
    public final t f286335a;

    /* renamed from: b */
    public final MotionEvent f286336b;

    public a(t trigger, MotionEvent e16) {
        kotlin.jvm.internal.o.g(trigger, "trigger");
        kotlin.jvm.internal.o.g(e16, "e");
        this.f286335a = trigger;
        this.f286336b = e16;
    }

    @Override // k53.h
    public t a() {
        return this.f286335a;
    }

    @Override // k53.h
    public void b(j53.b gesture, j53.e pageGesture) {
        kotlin.jvm.internal.o.g(gesture, "gesture");
        kotlin.jvm.internal.o.g(pageGesture, "pageGesture");
        t tVar = t.f286393s;
        MotionEvent motionEvent = this.f286336b;
        t tVar2 = this.f286335a;
        if (tVar2 == tVar) {
            ((PreviewGestureContainer) gesture).f139821w1.onDoubleTap(motionEvent);
        } else if (tVar2 == t.f286392r) {
            pageGesture.d(motionEvent);
        }
    }
}
