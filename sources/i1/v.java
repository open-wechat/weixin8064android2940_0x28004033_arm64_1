package i1;

import a2.t0;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* loaded from: classes12.dex */
public final class v extends View {

    /* renamed from: i */
    public static final int[] f266164i = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: m */
    public static final int[] f266165m = new int[0];

    /* renamed from: d */
    public f0 f266166d;

    /* renamed from: e */
    public Boolean f266167e;

    /* renamed from: f */
    public Long f266168f;

    /* renamed from: g */
    public Runnable f266169g;

    /* renamed from: h */
    public di5.a f266170h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void setRippleState(boolean z16) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f266169g;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l16 = this.f266168f;
        long jLongValue = jCurrentAnimationTimeMillis - (l16 != null ? l16.longValue() : 0L);
        if (z16 || jLongValue >= 5) {
            int[] iArr = z16 ? f266164i : f266165m;
            f0 f0Var = this.f266166d;
            if (f0Var != null) {
                f0Var.setState(iArr);
            }
        } else {
            Runnable runnable2 = new Runnable() { // from class: i1.v$$a
                @Override // java.lang.Runnable
                public final void run() {
                    v.m308setRippleState$lambda2(this.f266171d);
                }
            };
            this.f266169g = runnable2;
            postDelayed(runnable2, 50L);
        }
        this.f266168f = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* renamed from: setRippleState$lambda-2 */
    public static final void m308setRippleState$lambda2(v this$0) {
        kotlin.jvm.internal.o.g(this$0, "this$0");
        f0 f0Var = this$0.f266166d;
        if (f0Var != null) {
            f0Var.setState(f266165m);
        }
        this$0.f266169g = null;
    }

    public final void b(y0.r interaction, boolean z16, long j16, int i16, long j17, float f16, di5.a onInvalidateRipple) {
        kotlin.jvm.internal.o.g(interaction, "interaction");
        kotlin.jvm.internal.o.g(onInvalidateRipple, "onInvalidateRipple");
        if (this.f266166d == null || !kotlin.jvm.internal.o.b(Boolean.valueOf(z16), this.f266167e)) {
            f0 f0Var = new f0(z16);
            setBackground(f0Var);
            this.f266166d = f0Var;
            this.f266167e = Boolean.valueOf(z16);
        }
        f0 f0Var2 = this.f266166d;
        kotlin.jvm.internal.o.d(f0Var2);
        this.f266170h = onInvalidateRipple;
        e(j16, i16, j17, f16);
        if (z16) {
            long j18 = interaction.f428562a;
            f0Var2.setHotspot(z1.e.c(j18), z1.e.d(j18));
        } else {
            f0Var2.setHotspot(f0Var2.getBounds().centerX(), f0Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f266170h = null;
        Runnable runnable = this.f266169g;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.f266169g;
            kotlin.jvm.internal.o.d(runnable2);
            runnable2.run();
        } else {
            f0 f0Var = this.f266166d;
            if (f0Var != null) {
                f0Var.setState(f266165m);
            }
        }
        f0 f0Var2 = this.f266166d;
        if (f0Var2 == null) {
            return;
        }
        f0Var2.setVisible(false, false);
        unscheduleDrawable(f0Var2);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j16, int i16, long j17, float f16) {
        f0 f0Var = this.f266166d;
        if (f0Var == null) {
            return;
        }
        Integer num = f0Var.f266113f;
        if (num == null || num.intValue() != i16) {
            f0Var.f266113f = Integer.valueOf(i16);
            e0.f266110a.a(f0Var, i16);
        }
        float f17 = Build.VERSION.SDK_INT < 28 ? 2 * f16 : f16;
        long jB = a2.y.b(j17, f17 > 1.0f ? 1.0f : f17, 0.0f, 0.0f, 0.0f, 14, null);
        a2.y yVar = f0Var.f266112e;
        if (!(yVar == null ? false : a2.y.c(yVar.f779a, jB))) {
            f0Var.f266112e = new a2.y(jB);
            f0Var.setColor(ColorStateList.valueOf(a2.a0.h(jB)));
        }
        Rect rectA = t0.a(z1.h.a(z1.e.f441007b, j16));
        setLeft(rectA.left);
        setTop(rectA.top);
        setRight(rectA.right);
        setBottom(rectA.bottom);
        f0Var.setBounds(rectA);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable who) {
        kotlin.jvm.internal.o.g(who, "who");
        di5.a aVar = this.f266170h;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
    }
}
