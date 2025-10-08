package cb5;

import android.view.View;
import android.view.animation.Interpolator;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a */
    public final View f21934a;

    /* renamed from: b */
    public final float f21935b;

    /* renamed from: c */
    public final float f21936c;

    /* renamed from: d */
    public final int f21937d;

    /* renamed from: e */
    public final Interpolator f21938e;

    /* renamed from: f */
    public final di5.l f21939f;

    /* renamed from: g */
    public final di5.a f21940g;

    /* renamed from: h */
    public final Runnable f21941h;

    /* renamed from: i */
    public long f21942i;

    /* renamed from: j */
    public boolean f21943j;

    public j(View view, float f16, float f17, int i16, Interpolator interpolator, di5.l onUpdateValue, di5.a onEnd) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(interpolator, "interpolator");
        kotlin.jvm.internal.o.g(onUpdateValue, "onUpdateValue");
        kotlin.jvm.internal.o.g(onEnd, "onEnd");
        this.f21934a = view;
        this.f21935b = f16;
        this.f21936c = f17;
        this.f21937d = i16;
        this.f21938e = interpolator;
        this.f21939f = onUpdateValue;
        this.f21940g = onEnd;
        this.f21941h = new i(this);
    }

    public final void a() {
        if (this.f21943j) {
            this.f21943j = false;
            this.f21934a.removeCallbacks(this.f21941h);
            this.f21940g.invoke();
        }
    }
}
