package androidx.compose.ui.platform;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6418d;

    public t(AndroidComposeView androidComposeView) {
        this.f6418d = androidComposeView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AndroidComposeView androidComposeView = this.f6418d;
        androidComposeView.removeCallbacks(this);
        MotionEvent motionEvent = androidComposeView.f6163x1;
        if (motionEvent != null) {
            boolean z16 = false;
            boolean z17 = motionEvent.getToolType(0) == 3;
            int actionMasked = motionEvent.getActionMasked();
            if (!z17 ? actionMasked != 1 : !(actionMasked == 10 || actionMasked == 1)) {
                z16 = true;
            }
            if (z16) {
                int i16 = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i16 = 2;
                }
                AndroidComposeView androidComposeView2 = this.f6418d;
                androidComposeView2.v(motionEvent, i16, androidComposeView2.f6166y1, false);
            }
        }
    }
}
