package j24;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class q extends o35.y {

    /* renamed from: a, reason: collision with root package name */
    public final View f276392a;

    /* renamed from: b, reason: collision with root package name */
    public final r0 f276393b;

    /* renamed from: c, reason: collision with root package name */
    public VelocityTracker f276394c;

    /* renamed from: d, reason: collision with root package name */
    public final int f276395d;

    /* renamed from: e, reason: collision with root package name */
    public final int f276396e;

    /* renamed from: f, reason: collision with root package name */
    public float f276397f;

    /* renamed from: g, reason: collision with root package name */
    public float f276398g;

    /* renamed from: h, reason: collision with root package name */
    public float f276399h;

    /* renamed from: i, reason: collision with root package name */
    public float f276400i;

    /* renamed from: j, reason: collision with root package name */
    public int f276401j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f276402k;

    public q(View galleryView, r0 galleryScaleListener) {
        kotlin.jvm.internal.o.g(galleryView, "galleryView");
        kotlin.jvm.internal.o.g(galleryScaleListener, "galleryScaleListener");
        this.f276392a = galleryView;
        this.f276393b = galleryScaleListener;
        this.f276395d = is4.a.b(a3.f181960a, 32);
        this.f276396e = is4.a.b(a3.f181960a, 96);
    }

    @Override // o35.y
    public boolean a(MotionEvent event, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(event, "event");
        if (this.f276394c == null) {
            this.f276394c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f276394c;
        if (velocityTracker != null) {
            velocityTracker.addMovement(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            r0 r0Var = this.f276393b;
            View view = this.f276392a;
            boolean z17 = true;
            if (actionMasked == 1) {
                if (this.f276402k) {
                    VelocityTracker velocityTracker2 = this.f276394c;
                    if (velocityTracker2 != null) {
                        velocityTracker2.computeCurrentVelocity(1000);
                    }
                    VelocityTracker velocityTracker3 = this.f276394c;
                    float xVelocity = velocityTracker3 != null ? velocityTracker3.getXVelocity() : 0.0f;
                    VelocityTracker velocityTracker4 = this.f276394c;
                    float yVelocity = velocityTracker4 != null ? velocityTracker4.getYVelocity() : 0.0f;
                    if (this.f276401j != 2 ? !(this.f276399h > view.getWidth() / 2 || xVelocity > 50.0f) : !(this.f276400i > this.f276396e || yVelocity > 0.0f)) {
                        z17 = false;
                    }
                    if (z17) {
                        d24.d.f207627a.a(13);
                        ((f24.c) r0Var).a();
                    } else {
                        view.animate().translationY(0.0f).start();
                    }
                }
                this.f276401j = 0;
                this.f276399h = 0.0f;
                this.f276400i = 0.0f;
                this.f276402k = false;
                VelocityTracker velocityTracker5 = this.f276394c;
                if (velocityTracker5 != null) {
                    velocityTracker5.clear();
                }
                VelocityTracker velocityTracker6 = this.f276394c;
                if (velocityTracker6 != null) {
                    velocityTracker6.recycle();
                }
                this.f276394c = null;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.f276401j = 0;
                    view.setTranslationY(0.0f);
                    this.f276399h = 0.0f;
                    this.f276400i = 0.0f;
                    this.f276402k = false;
                    VelocityTracker velocityTracker7 = this.f276394c;
                    if (velocityTracker7 != null) {
                        velocityTracker7.clear();
                    }
                    VelocityTracker velocityTracker8 = this.f276394c;
                    if (velocityTracker8 != null) {
                        velocityTracker8.recycle();
                    }
                    this.f276394c = null;
                }
            } else if (z16) {
                this.f276401j = i16;
                if ((i16 != 8 || this.f276397f >= this.f276395d) && i16 != 2) {
                    z17 = false;
                }
                this.f276402k = z17;
                float rawX = event.getRawX();
                float rawY = event.getRawY();
                this.f276399h = rawX - this.f276397f;
                this.f276400i = rawY - this.f276398g;
                if (this.f276402k) {
                    view.animate().cancel();
                    float height = this.f276401j == 2 ? this.f276400i : (this.f276399h * view.getHeight()) / view.getWidth();
                    float f16 = height >= 0.0f ? height : 0.0f;
                    view.setTranslationY(f16);
                    float height2 = 0.8f - (f16 / view.getHeight());
                    ImageView imageView = ((f24.c) r0Var).f225736a.f161978h;
                    if (imageView != null) {
                        imageView.setAlpha(height2);
                    }
                }
            }
        } else {
            this.f276397f = event.getRawX();
            this.f276398g = event.getRawY();
        }
        return this.f276402k;
    }

    @Override // o35.y
    public int b() {
        return 10;
    }
}
