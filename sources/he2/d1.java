package he2;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f260776a;

    /* renamed from: b, reason: collision with root package name */
    public final String f260777b;

    /* renamed from: c, reason: collision with root package name */
    public final float f260778c;

    /* renamed from: d, reason: collision with root package name */
    public final double f260779d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f260780e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f260781f;

    /* renamed from: g, reason: collision with root package name */
    public float f260782g;

    /* renamed from: h, reason: collision with root package name */
    public float f260783h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f260784i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f260785j;

    /* renamed from: k, reason: collision with root package name */
    public float f260786k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f260787l;

    public d1(View container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f260776a = container;
        this.f260777b = "FlashLightProxy";
        this.f260778c = 1.0f;
        this.f260779d = 1.0f * 0.95d;
        this.f260784i = oh5.h.a(c1.f260774d);
        this.f260785j = oh5.h.a(b1.f260767d);
        ud2.c1 c1Var = ud2.c1.f372194a;
        this.f260786k = ((Number) ((oh5.n) ud2.c1.f372213t).getValue()).intValue();
        this.f260787l = oh5.h.a(new a1(this));
    }

    public final ValueAnimator a() {
        Object value = ((oh5.n) this.f260787l).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final void b(int i16) {
        m2.j(this.f260777b, "stop source:" + i16 + '!', null);
        this.f260780e = false;
        if (a().isRunning()) {
            a().cancel();
        }
    }
}
