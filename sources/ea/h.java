package ea;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class h extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f219926d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f219927e;

    /* renamed from: f, reason: collision with root package name */
    public final GradientDrawable f219928f;

    /* renamed from: g, reason: collision with root package name */
    public int f219929g;

    /* renamed from: h, reason: collision with root package name */
    public float f219930h;

    /* renamed from: i, reason: collision with root package name */
    public int f219931i;

    /* renamed from: m, reason: collision with root package name */
    public int f219932m;

    /* renamed from: n, reason: collision with root package name */
    public ValueAnimator f219933n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TabLayout f219934o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TabLayout tabLayout, Context context) {
        super(context);
        this.f219934o = tabLayout;
        this.f219929g = -1;
        this.f219931i = -1;
        this.f219932m = -1;
        setWillNotDraw(false);
        this.f219927e = new Paint();
        this.f219928f = new GradientDrawable();
    }

    public void a(int i16, int i17) {
        ValueAnimator valueAnimator = this.f219933n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f219933n.cancel();
        }
        View childAt = getChildAt(i16);
        if (childAt == null) {
            c();
            return;
        }
        int left = childAt.getLeft();
        int right = childAt.getRight();
        TabLayout tabLayout = this.f219934o;
        if (!tabLayout.H && (childAt instanceof k)) {
            b((k) childAt, tabLayout.f26174f);
            RectF rectF = tabLayout.f26174f;
            left = (int) rectF.left;
            right = (int) rectF.right;
        }
        int i18 = left;
        int i19 = right;
        int i26 = this.f219931i;
        int i27 = this.f219932m;
        if (i26 == i18 && i27 == i19) {
            return;
        }
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.f219933n = valueAnimator2;
        valueAnimator2.setInterpolator(m9.a.f303589b);
        valueAnimator2.setDuration(i17);
        valueAnimator2.setFloatValues(0.0f, 1.0f);
        valueAnimator2.addUpdateListener(new f(this, i26, i18, i27, i19));
        valueAnimator2.addListener(new g(this, i16));
        valueAnimator2.start();
    }

    public final void b(k kVar, RectF rectF) {
        View[] viewArr = {kVar.f219948e, kVar.f219949f, kVar.f219950g};
        int iMax = 0;
        int iMin = 0;
        boolean z16 = false;
        for (int i16 = 0; i16 < 3; i16++) {
            View view = viewArr[i16];
            if (view != null && view.getVisibility() == 0) {
                iMin = z16 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z16 ? Math.max(iMax, view.getRight()) : view.getRight();
                z16 = true;
            }
        }
        int i17 = iMax - iMin;
        TabLayout tabLayout = this.f219934o;
        if (i17 < tabLayout.i(24)) {
            i17 = tabLayout.i(24);
        }
        int left = (kVar.getLeft() + kVar.getRight()) / 2;
        int i18 = i17 / 2;
        rectF.set(left - i18, 0.0f, left + i18, 0.0f);
    }

    public final void c() {
        int i16;
        View childAt = getChildAt(this.f219929g);
        int i17 = -1;
        if (childAt == null || childAt.getWidth() <= 0) {
            i16 = -1;
        } else {
            int left = childAt.getLeft();
            int right = childAt.getRight();
            TabLayout tabLayout = this.f219934o;
            boolean z16 = tabLayout.H;
            RectF rectF = tabLayout.f26174f;
            if (!z16 && (childAt instanceof k)) {
                b((k) childAt, rectF);
                left = (int) rectF.left;
                right = (int) rectF.right;
            }
            if (this.f219930h <= 0.0f || this.f219929g >= getChildCount() - 1) {
                i17 = left;
                i16 = right;
            } else {
                View childAt2 = getChildAt(this.f219929g + 1);
                int left2 = childAt2.getLeft();
                int right2 = childAt2.getRight();
                if (!tabLayout.H && (childAt2 instanceof k)) {
                    b((k) childAt2, rectF);
                    left2 = (int) rectF.left;
                    right2 = (int) rectF.right;
                }
                float f16 = this.f219930h;
                float f17 = 1.0f - f16;
                i17 = (int) ((left2 * f16) + (left * f17));
                i16 = (int) ((right2 * f16) + (f17 * right));
            }
        }
        if (i17 == this.f219931i && i16 == this.f219932m) {
            return;
        }
        this.f219931i = i17;
        this.f219932m = i16;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i16;
        TabLayout tabLayout = this.f219934o;
        Drawable drawable = tabLayout.f26184s;
        int height = 0;
        int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
        int i17 = this.f219926d;
        if (i17 >= 0) {
            intrinsicHeight = i17;
        }
        int i18 = tabLayout.E;
        if (i18 == 0) {
            height = getHeight() - intrinsicHeight;
            intrinsicHeight = getHeight();
        } else if (i18 == 1) {
            height = (getHeight() - intrinsicHeight) / 2;
            intrinsicHeight = (getHeight() + intrinsicHeight) / 2;
        } else if (i18 != 2) {
            intrinsicHeight = i18 != 3 ? 0 : getHeight();
        }
        int i19 = this.f219931i;
        if (i19 >= 0 && (i16 = this.f219932m) > i19) {
            Drawable drawable2 = tabLayout.f26184s;
            if (drawable2 == null) {
                drawable2 = this.f219928f;
            }
            drawable2.setBounds(i19, height, i16, intrinsicHeight);
            Paint paint = this.f219927e;
            if (paint != null) {
                y3.b.g(drawable2, paint.getColor());
            }
            drawable2.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        ValueAnimator valueAnimator = this.f219933n;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            c();
            return;
        }
        this.f219933n.cancel();
        a(this.f219929g, Math.round((1.0f - this.f219933n.getAnimatedFraction()) * this.f219933n.getDuration()));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (View.MeasureSpec.getMode(i16) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.f219934o;
        boolean z16 = true;
        if (tabLayout.F == 1 && tabLayout.C == 1) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt = getChildAt(i18);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (tabLayout.i(16) * 2)) {
                boolean z17 = false;
                for (int i19 = 0; i19 < childCount; i19++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i19).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z17 = true;
                    }
                }
                z16 = z17;
            } else {
                tabLayout.C = 0;
                tabLayout.v(false);
            }
            if (z16) {
                super.onMeasure(i16, i17);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i16) {
        super.onRtlPropertiesChanged(i16);
    }
}
