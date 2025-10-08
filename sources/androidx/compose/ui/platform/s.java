package androidx.compose.ui.platform;

import android.os.SystemClock;
import android.view.MotionEvent;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AndroidComposeView androidComposeView) {
        super(0);
        this.f6410d = androidComposeView;
    }

    @Override // di5.a
    public Object invoke() {
        int actionMasked;
        AndroidComposeView androidComposeView = this.f6410d;
        MotionEvent motionEvent = androidComposeView.f6163x1;
        if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
            androidComposeView.f6166y1 = SystemClock.uptimeMillis();
            androidComposeView.post(androidComposeView.B1);
        }
        return oh5.f0.f319900a;
    }
}
