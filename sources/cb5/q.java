package cb5;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes14.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final View f21977a;

    /* renamed from: b, reason: collision with root package name */
    public final bb5.c f21978b;

    /* renamed from: c, reason: collision with root package name */
    public final bb5.g f21979c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21980d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21981e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f21982f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f21983g;

    /* renamed from: h, reason: collision with root package name */
    public final j f21984h;

    public q(View view, bb5.c scrollBarSpec, bb5.g zoomableEngine) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(scrollBarSpec, "scrollBarSpec");
        kotlin.jvm.internal.o.g(zoomableEngine, "zoomableEngine");
        this.f21977a = view;
        this.f21978b = scrollBarSpec;
        this.f21979c = zoomableEngine;
        this.f21980d = 255;
        this.f21981e = fi5.d.b(scrollBarSpec.f14098b / 2);
        this.f21983g = new RectF();
        Paint paint = new Paint();
        paint.setColor(scrollBarSpec.f14097a);
        paint.setAlpha(255);
        this.f21982f = paint;
        this.f21984h = new j(view, 255, 0.0f, 300, new DecelerateInterpolator(), new n(this), o.f21971d);
        view.addOnAttachStateChangeListener(new p(this));
    }
}
