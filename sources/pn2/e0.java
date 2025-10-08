package pn2;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public final class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f329004d;

    /* renamed from: e */
    public final /* synthetic */ float f329005e;

    /* renamed from: f */
    public final /* synthetic */ MotionEvent f329006f;

    /* renamed from: g */
    public final /* synthetic */ boolean f329007g;

    /* renamed from: h */
    public final /* synthetic */ float f329008h;

    /* renamed from: i */
    public final /* synthetic */ long f329009i;

    public e0(View view, float f16, MotionEvent motionEvent, boolean z16, float f17, long j16) {
        this.f329004d = view;
        this.f329005e = f16;
        this.f329006f = motionEvent;
        this.f329007g = z16;
        this.f329008h = f17;
        this.f329009i = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0.f329013a.f(this.f329004d, this.f329005e, this.f329006f, this.f329007g, this.f329008h, this.f329009i).start();
    }
}
