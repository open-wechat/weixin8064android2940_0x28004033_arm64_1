package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class n0 extends m2 implements s2 {
    public static final int[] I = {R.attr.state_pressed};

    /* renamed from: J, reason: collision with root package name */
    public static final int[] f7835J = new int[0];
    public final ValueAnimator F;
    public int G;
    public final Runnable H;

    /* renamed from: d, reason: collision with root package name */
    public final int f7836d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7837e;

    /* renamed from: f, reason: collision with root package name */
    public final StateListDrawable f7838f;

    /* renamed from: g, reason: collision with root package name */
    public final Drawable f7839g;

    /* renamed from: h, reason: collision with root package name */
    public final int f7840h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7841i;

    /* renamed from: m, reason: collision with root package name */
    public final StateListDrawable f7842m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f7843n;

    /* renamed from: o, reason: collision with root package name */
    public final int f7844o;

    /* renamed from: p, reason: collision with root package name */
    public final int f7845p;

    /* renamed from: q, reason: collision with root package name */
    public int f7846q;

    /* renamed from: r, reason: collision with root package name */
    public int f7847r;

    /* renamed from: s, reason: collision with root package name */
    public float f7848s;

    /* renamed from: t, reason: collision with root package name */
    public int f7849t;

    /* renamed from: u, reason: collision with root package name */
    public int f7850u;

    /* renamed from: v, reason: collision with root package name */
    public float f7851v;

    /* renamed from: y, reason: collision with root package name */
    public RecyclerView f7854y;

    /* renamed from: w, reason: collision with root package name */
    public int f7852w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f7853x = 0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f7855z = false;
    public boolean A = false;
    public int B = 0;
    public int C = 0;
    public final int[] D = new int[2];
    public final int[] E = new int[2];

    public n0(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i16, int i17, int i18) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F = valueAnimatorOfFloat;
        this.G = 0;
        j0 j0Var = new j0(this);
        this.H = j0Var;
        k0 k0Var = new k0(this);
        this.f7838f = stateListDrawable;
        this.f7839g = drawable;
        this.f7842m = stateListDrawable2;
        this.f7843n = drawable2;
        this.f7840h = Math.max(i16, stateListDrawable.getIntrinsicWidth());
        this.f7841i = Math.max(i16, drawable.getIntrinsicWidth());
        this.f7844o = Math.max(i16, stateListDrawable2.getIntrinsicWidth());
        this.f7845p = Math.max(i16, drawable2.getIntrinsicWidth());
        this.f7836d = i17;
        this.f7837e = i18;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new l0(this));
        valueAnimatorOfFloat.addUpdateListener(new m0(this));
        RecyclerView recyclerView2 = this.f7854y;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.R0(this);
            this.f7854y.T0(this);
            this.f7854y.U0(k0Var);
            this.f7854y.removeCallbacks(j0Var);
        }
        this.f7854y = recyclerView;
        if (recyclerView != null) {
            recyclerView.N(this);
            this.f7854y.P(this);
            this.f7854y.f(k0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    @Override // androidx.recyclerview.widget.s2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.recyclerview.widget.RecyclerView r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.n0.a(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):void");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i16 = this.B;
        if (i16 == 1) {
            boolean zI = i(motionEvent.getX(), motionEvent.getY());
            boolean zH = h(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zI && !zH) {
                return false;
            }
            if (zH) {
                this.C = 1;
                this.f7851v = (int) motionEvent.getX();
            } else if (zI) {
                this.C = 2;
                this.f7848s = (int) motionEvent.getY();
            }
            j(2);
        } else if (i16 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        if (this.f7852w != this.f7854y.getWidth() || this.f7853x != this.f7854y.getHeight()) {
            this.f7852w = this.f7854y.getWidth();
            this.f7853x = this.f7854y.getHeight();
            j(0);
            return;
        }
        if (this.G != 0) {
            if (this.f7855z) {
                int i16 = this.f7852w;
                int i17 = this.f7840h;
                int i18 = i16 - i17;
                int i19 = this.f7847r;
                int i26 = this.f7846q;
                int i27 = i19 - (i26 / 2);
                StateListDrawable stateListDrawable = this.f7838f;
                stateListDrawable.setBounds(0, 0, i17, i26);
                int i28 = this.f7853x;
                int i29 = this.f7841i;
                Drawable drawable = this.f7839g;
                drawable.setBounds(0, 0, i29, i28);
                RecyclerView recyclerView2 = this.f7854y;
                WeakHashMap weakHashMap = g4.o1.f235921a;
                if (g4.y0.d(recyclerView2) == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i17, i27);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate(-i17, -i27);
                } else {
                    canvas.translate(i18, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i27);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i18, -i27);
                }
            }
            if (this.A) {
                int i36 = this.f7853x;
                int i37 = this.f7844o;
                int i38 = i36 - i37;
                int i39 = this.f7850u;
                int i46 = this.f7849t;
                int i47 = i39 - (i46 / 2);
                StateListDrawable stateListDrawable2 = this.f7842m;
                stateListDrawable2.setBounds(0, 0, i46, i37);
                int i48 = this.f7852w;
                int i49 = this.f7845p;
                Drawable drawable2 = this.f7843n;
                drawable2.setBounds(0, 0, i48, i49);
                canvas.translate(0.0f, i38);
                drawable2.draw(canvas);
                canvas.translate(i47, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i47, -i38);
            }
        }
    }

    public boolean h(float f16, float f17) {
        if (f17 >= this.f7853x - this.f7844o) {
            int i16 = this.f7850u;
            int i17 = this.f7849t;
            if (f16 >= i16 - (i17 / 2) && f16 <= i16 + (i17 / 2)) {
                return true;
            }
        }
        return false;
    }

    public boolean i(float f16, float f17) {
        RecyclerView recyclerView = this.f7854y;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        boolean z16 = g4.y0.d(recyclerView) == 1;
        int i16 = this.f7840h;
        if (z16) {
            if (f16 > i16 / 2) {
                return false;
            }
        } else if (f16 < this.f7852w - i16) {
            return false;
        }
        int i17 = this.f7847r;
        int i18 = this.f7846q / 2;
        return f17 >= ((float) (i17 - i18)) && f17 <= ((float) (i17 + i18));
    }

    public void j(int i16) {
        Runnable runnable = this.H;
        StateListDrawable stateListDrawable = this.f7838f;
        if (i16 == 2 && this.B != 2) {
            stateListDrawable.setState(I);
            this.f7854y.removeCallbacks(runnable);
        }
        if (i16 == 0) {
            this.f7854y.invalidate();
        } else {
            k();
        }
        if (this.B == 2 && i16 != 2) {
            stateListDrawable.setState(f7835J);
            this.f7854y.removeCallbacks(runnable);
            this.f7854y.postDelayed(runnable, 1200);
        } else if (i16 == 1) {
            this.f7854y.removeCallbacks(runnable);
            this.f7854y.postDelayed(runnable, 1500);
        }
        this.B = i16;
    }

    public void k() {
        int i16 = this.G;
        ValueAnimator valueAnimator = this.F;
        if (i16 != 0) {
            if (i16 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.G = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
