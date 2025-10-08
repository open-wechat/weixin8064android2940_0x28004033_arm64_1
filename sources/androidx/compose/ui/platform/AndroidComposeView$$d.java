package androidx.compose.ui.platform;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public final /* synthetic */ class AndroidComposeView$$d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6172d;

    @Override // java.lang.Runnable
    public final void run() {
        Class cls = AndroidComposeView.J1;
        AndroidComposeView this$0 = this.f6172d;
        kotlin.jvm.internal.o.g(this$0, "this$0");
        this$0.D1 = false;
        MotionEvent motionEvent = this$0.f6163x1;
        kotlin.jvm.internal.o.d(motionEvent);
        if (!(motionEvent.getActionMasked() == 10)) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
        }
        this$0.u(motionEvent);
    }
}
