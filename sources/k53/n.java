package k53;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n extends e {

    /* renamed from: c, reason: collision with root package name */
    public final ScaleGestureDetector f286362c;

    /* renamed from: d, reason: collision with root package name */
    public MotionEvent f286363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context) {
        super("scale");
        kotlin.jvm.internal.o.g(context, "context");
        this.f286362c = new ScaleGestureDetector(context, new m(this));
    }

    @Override // k53.e
    public boolean b(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((ArrayList) this.f286350b).clear();
        if ((event.getAction() & 255) == 5 && event.getPointerCount() == 2) {
            c("onScalePrepare pointerCount:" + event.getPointerCount());
            a(new o(t.f286381d, 0.0f, 0.0f, 0.0f, event, 14, null));
        }
        if ((event.getAction() & 255) == 6 && event.getPointerCount() == 1) {
            c("onScaleReset pointerCount:" + event.getPointerCount());
            a(new o(t.f286384g, 0.0f, 0.0f, 0.0f, event, 14, null));
        } else if ((event.getAction() & 255) == 1) {
            a(new o(t.f286384g, 0.0f, 0.0f, 0.0f, event, 14, null));
        }
        this.f286363d = event;
        ScaleGestureDetector scaleGestureDetector = this.f286362c;
        scaleGestureDetector.isQuickScaleEnabled();
        scaleGestureDetector.onTouchEvent(event);
        return false;
    }

    @Override // k53.e
    public void e() {
        this.f286363d = null;
    }
}
