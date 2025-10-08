package k53;

import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;

/* loaded from: classes3.dex */
public final class d implements f {

    /* renamed from: a, reason: collision with root package name */
    public final t f286344a;

    /* renamed from: b, reason: collision with root package name */
    public final MotionEvent f286345b;

    /* renamed from: c, reason: collision with root package name */
    public final MotionEvent f286346c;

    /* renamed from: d, reason: collision with root package name */
    public final float f286347d;

    /* renamed from: e, reason: collision with root package name */
    public final float f286348e;

    public d(t trigger, MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(trigger, "trigger");
        kotlin.jvm.internal.o.g(e26, "e2");
        this.f286344a = trigger;
        this.f286345b = motionEvent;
        this.f286346c = e26;
        this.f286347d = f16;
        this.f286348e = f17;
    }

    @Override // k53.h
    public t a() {
        return this.f286344a;
    }

    @Override // k53.h
    public void b(j53.b gesture, j53.e pageGesture) {
        kotlin.jvm.internal.o.g(gesture, "gesture");
        kotlin.jvm.internal.o.g(pageGesture, "pageGesture");
        if (this.f286344a == t.f286388n) {
            StringBuilder sb6 = new StringBuilder("MoveEvent: into dispatcher.onFling ");
            float f16 = this.f286347d;
            sb6.append(f16);
            sb6.append(' ');
            float f17 = this.f286348e;
            sb6.append(f17);
            String content = sb6.toString();
            kotlin.jvm.internal.o.g(content, "content");
            ((PreviewGestureContainer) gesture).f139821w1.onFling(this.f286345b, this.f286346c, f16, f17);
        }
    }
}
