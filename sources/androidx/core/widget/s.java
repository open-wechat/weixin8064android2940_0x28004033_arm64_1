package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* loaded from: classes12.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final OverScroller f6779a;

    public s(Context context, Interpolator interpolator) {
        this.f6779a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    public void a() {
        this.f6779a.abortAnimation();
    }

    public int b() {
        return this.f6779a.getCurrY();
    }

    public boolean c() {
        return this.f6779a.isFinished();
    }

    public void d(int i16, int i17, int i18, int i19, int i26) {
        this.f6779a.startScroll(i16, i17, i18, i19, i26);
    }
}
