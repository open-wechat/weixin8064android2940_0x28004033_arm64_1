package com.tencent.mm.live.core.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/live/core/view/LiveCameraFocusView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveCameraFocusView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f64586d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f64587e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f64588f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f64589g;

    /* renamed from: h, reason: collision with root package name */
    public long f64590h;

    /* renamed from: i, reason: collision with root package name */
    public final int f64591i;

    /* renamed from: m, reason: collision with root package name */
    public final int f64592m;

    /* renamed from: n, reason: collision with root package name */
    public final int f64593n;

    /* renamed from: o, reason: collision with root package name */
    public final int f64594o;

    /* renamed from: p, reason: collision with root package name */
    public final int f64595p;

    /* renamed from: q, reason: collision with root package name */
    public int f64596q;

    /* renamed from: r, reason: collision with root package name */
    public int f64597r;

    /* renamed from: s, reason: collision with root package name */
    public int f64598s;

    /* renamed from: t, reason: collision with root package name */
    public int f64599t;

    /* renamed from: u, reason: collision with root package name */
    public int f64600u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCameraFocusView(Context context) {
        super(context);
        o.g(context, "context");
        this.f64586d = new Paint();
        this.f64591i = 200;
        this.f64592m = 200;
        this.f64593n = 3;
        this.f64594o = 300;
        this.f64595p = 200;
        setVisibility(4);
    }

    public final void a(int i16, int i17, int i18) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = i17;
        }
        this.f64596q = i16;
        this.f64597r = i17;
        this.f64598s = i16 / 2;
        this.f64599t = i17 / 2;
        this.f64600u = a.b(getContext(), 1);
        Paint paint = this.f64586d;
        paint.setColor(i18);
        paint.setStrokeWidth(this.f64600u);
        setLayerType(1, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.draw(canvas);
        canvas.translate(this.f64598s / 2, this.f64599t / 2);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f64590h;
        int i16 = this.f64591i;
        if (jCurrentTimeMillis > i16) {
            this.f64587e = false;
            this.f64588f = true;
        }
        int i17 = this.f64592m;
        int i18 = this.f64593n;
        if (jCurrentTimeMillis > (i17 * i18) + i16) {
            this.f64588f = false;
        }
        int i19 = this.f64594o;
        if (jCurrentTimeMillis > (i17 * i18) + i16 + i19) {
            this.f64589g = true;
        }
        int i26 = this.f64595p;
        if (jCurrentTimeMillis > (i17 * i18) + i16 + i19 + i26) {
            this.f64589g = false;
            canvas.drawColor(0);
            return;
        }
        boolean z16 = this.f64587e;
        Paint paint = this.f64586d;
        if (z16) {
            float f16 = ((i16 - jCurrentTimeMillis) / (i16 * 1.0f)) + 1.0f;
            canvas.scale(f16, f16, this.f64598s / 2, this.f64599t / 2);
            paint.setAlpha((int) (255 * (2.0f - f16)));
        } else {
            canvas.scale(1.0f, 1.0f);
        }
        if (this.f64588f) {
            float f17 = (((jCurrentTimeMillis - i16) % i17) / (i17 * 1.0f)) * 2.0f;
            paint.setAlpha((int) (127 + (128 * (f17 > 1.0f ? f17 - 1.0f : 1.0f - f17))));
        } else {
            paint.setAlpha(255);
        }
        if (this.f64589g) {
            paint.setAlpha((int) (255 * (1.0f - ((jCurrentTimeMillis - ((i16 + (i17 * i18)) + i19)) / (i26 * 1.0f)))));
        }
        canvas.drawLine(0.0f, 0.0f, this.f64598s, 0.0f, paint);
        canvas.drawLine(0.0f, 0.0f, 0.0f, this.f64599t, paint);
        int i27 = this.f64598s;
        canvas.drawLine(i27, 0.0f, i27, this.f64599t, paint);
        int i28 = this.f64599t;
        canvas.drawLine(0.0f, i28, this.f64598s, i28, paint);
        int i29 = this.f64599t;
        canvas.drawLine(0.0f, i29 / 2, this.f64598s / 10, i29 / 2, paint);
        int i36 = this.f64598s;
        int i37 = this.f64599t;
        canvas.drawLine(i36, i37 / 2, (i36 * 9) / 10, i37 / 2, paint);
        int i38 = this.f64598s;
        canvas.drawLine(i38 / 2, 0.0f, i38 / 2, this.f64599t / 10, paint);
        int i39 = this.f64598s;
        canvas.drawLine(i39 / 2, this.f64599t, i39 / 2, (r3 * 9) / 10, paint);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCameraFocusView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f64586d = new Paint();
        this.f64591i = 200;
        this.f64592m = 200;
        this.f64593n = 3;
        this.f64594o = 300;
        this.f64595p = 200;
        setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCameraFocusView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f64586d = new Paint();
        this.f64591i = 200;
        this.f64592m = 200;
        this.f64593n = 3;
        this.f64594o = 300;
        this.f64595p = 200;
        setVisibility(4);
    }
}
