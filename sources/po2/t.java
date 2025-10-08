package po2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class t extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f329234d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f329235e;

    /* renamed from: f, reason: collision with root package name */
    public final GradientDrawable f329236f;

    /* renamed from: g, reason: collision with root package name */
    public int f329237g;

    /* renamed from: h, reason: collision with root package name */
    public float f329238h;

    /* renamed from: i, reason: collision with root package name */
    public int f329239i;

    /* renamed from: m, reason: collision with root package name */
    public int f329240m;

    /* renamed from: n, reason: collision with root package name */
    public ValueAnimator f329241n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f329242o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ FinderTabLayout f329243p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FinderTabLayout finderTabLayout, Context context) {
        super(context);
        this.f329243p = finderTabLayout;
        this.f329237g = -1;
        this.f329239i = -1;
        this.f329240m = -1;
        this.f329242o = false;
        setWillNotDraw(false);
        this.f329235e = new Paint();
        this.f329236f = new GradientDrawable();
    }

    public void a(int i16, int i17) {
        int left;
        int right;
        float f16;
        ValueAnimator valueAnimator = this.f329241n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f329241n.cancel();
        }
        View childAt = getChildAt(i16);
        if (childAt == null) {
            d();
            return;
        }
        boolean z16 = childAt instanceof w;
        boolean z17 = z16 && (((w) childAt).f329259g.getTag() instanceof c);
        FinderTabLayout finderTabLayout = this.f329243p;
        if (z17) {
            if (finderTabLayout.H) {
                left = childAt.getLeft();
                right = childAt.getRight();
            } else {
                w wVar = (w) childAt;
                if (!b(wVar, finderTabLayout.f125058f)) {
                    c(wVar, finderTabLayout.f125058f);
                }
                RectF rectF = finderTabLayout.f125058f;
                left = (int) rectF.left;
                f16 = rectF.right;
                right = (int) f16;
            }
        } else if (finderTabLayout.H || !z16) {
            left = childAt.getLeft();
            right = childAt.getRight();
        } else {
            c((w) childAt, finderTabLayout.f125058f);
            RectF rectF2 = finderTabLayout.f125058f;
            left = (int) rectF2.left;
            f16 = rectF2.right;
            right = (int) f16;
        }
        int i18 = right;
        int i19 = left;
        childAt.getLeft();
        childAt.getRight();
        int i26 = this.f329239i;
        int i27 = this.f329240m;
        if (i26 == i19 && i27 == i18) {
            return;
        }
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.f329241n = valueAnimator2;
        valueAnimator2.setInterpolator(finderTabLayout.V);
        valueAnimator2.setDuration(i17);
        valueAnimator2.setFloatValues(0.0f, 1.0f);
        valueAnimator2.addUpdateListener(new r(this, i26, i19, i27, i18));
        valueAnimator2.addListener(new s(this, i16));
        valueAnimator2.start();
    }

    public final boolean b(w wVar, RectF rectF) {
        oh5.l lVar;
        if (wVar != null && (wVar.f329259g.getTag() instanceof c)) {
            c cVar = (c) wVar.f329259g.getTag();
            View view = cVar.f329193k;
            if (view != null) {
                int[] iArr = {0, 0};
                view.getLocationOnScreen(iArr);
                int[] iArr2 = {0, 0};
                int[] iArr3 = {0, 0};
                View viewO = cVar.o();
                View viewM = cVar.m();
                if (viewO != null) {
                    viewO.getLocationOnScreen(iArr2);
                }
                if (viewM != null) {
                    viewM.getLocationOnScreen(iArr3);
                }
                int i16 = iArr2[0];
                int i17 = iArr[0];
                if (i16 < i17) {
                    i16 = i17;
                }
                int width = iArr3[0] + (viewM != null ? viewM.getWidth() : 0);
                if (width > iArr[0] + view.getWidth()) {
                    width = iArr[0] + view.getWidth();
                }
                int[] iArrN = cVar.n();
                int i18 = width - i16;
                if (i18 <= 0) {
                    i18 = 0;
                }
                int i19 = iArrN[0];
                int i26 = (i18 - i19) - iArrN[1];
                if (i26 > 0) {
                    i16 += i19;
                    i18 = i26;
                }
                int left = view.getLeft() + (i16 - iArr[0]);
                int right = i18 + left;
                if (right > view.getRight()) {
                    right = view.getRight();
                }
                lVar = new oh5.l(Integer.valueOf(left), Integer.valueOf(right));
            } else {
                lVar = null;
            }
            if (lVar != null) {
                rectF.set(((Integer) lVar.f319907d).intValue(), 0.0f, ((Integer) lVar.f319908e).intValue(), 0.0f);
                return true;
            }
        }
        return false;
    }

    public final void c(w wVar, RectF rectF) {
        int contentWidth = wVar.getContentWidth();
        FinderTabLayout finderTabLayout = this.f329243p;
        if (contentWidth < finderTabLayout.f(24)) {
            contentWidth = finderTabLayout.f(24);
        }
        int left = (wVar.getLeft() + wVar.getRight()) / 2;
        int i16 = contentWidth / 2;
        rectF.set(left - i16, 0.0f, left + i16, 0.0f);
    }

    public final void d() {
        int i16;
        View childAt = getChildAt(this.f329237g);
        int i17 = -1;
        if (childAt == null || childAt.getWidth() <= 0) {
            i16 = -1;
        } else {
            int left = childAt.getLeft();
            int right = childAt.getRight();
            FinderTabLayout finderTabLayout = this.f329243p;
            boolean z16 = finderTabLayout.H;
            RectF rectF = finderTabLayout.f125058f;
            if (!z16 && (childAt instanceof w)) {
                w wVar = (w) childAt;
                if (!b(wVar, rectF)) {
                    c(wVar, rectF);
                }
                left = (int) rectF.left;
                right = (int) rectF.right;
            }
            if (this.f329238h <= 0.0f || this.f329237g >= getChildCount() - 1) {
                i17 = left;
                i16 = right;
            } else {
                View childAt2 = getChildAt(this.f329237g + 1);
                int left2 = childAt2.getLeft();
                int right2 = childAt2.getRight();
                if (!finderTabLayout.H && (childAt2 instanceof w)) {
                    c((w) childAt2, rectF);
                    left2 = (int) rectF.left;
                    right2 = (int) rectF.right;
                }
                float f16 = this.f329238h;
                float f17 = 1.0f - f16;
                i17 = (int) ((left2 * f16) + (left * f17));
                i16 = (int) ((right2 * f16) + (f17 * right));
            }
        }
        if (i17 == this.f329239i && i16 == this.f329240m) {
            return;
        }
        this.f329239i = i17;
        this.f329240m = i16;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i16;
        FinderTabLayout finderTabLayout = this.f329243p;
        Drawable drawable = finderTabLayout.f125068s;
        int height = 0;
        int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
        int i17 = this.f329234d;
        if (i17 >= 0) {
            intrinsicHeight = i17;
        }
        int i18 = finderTabLayout.E;
        if (i18 == 0) {
            height = getHeight() - intrinsicHeight;
            intrinsicHeight = getHeight();
        } else if (i18 == 1) {
            height = (getHeight() - intrinsicHeight) / 2;
            intrinsicHeight = (getHeight() + intrinsicHeight) / 2;
        } else if (i18 != 2) {
            intrinsicHeight = i18 != 3 ? 0 : getHeight();
        }
        int i19 = this.f329239i;
        if (i19 >= 0 && (i16 = this.f329240m) > i19) {
            Drawable drawable2 = finderTabLayout.f125068s;
            if (drawable2 == null) {
                drawable2 = this.f329236f;
            }
            drawable2.setBounds(i19, height, i16, intrinsicHeight);
            Paint paint = this.f329235e;
            if (paint != null) {
                y3.b.g(drawable2, paint.getColor());
            }
            drawable2.draw(canvas);
        }
        super.draw(canvas);
    }

    public float getIndicatorPosition() {
        return this.f329237g + this.f329238h;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        ValueAnimator valueAnimator = this.f329241n;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            d();
        } else {
            this.f329241n.cancel();
            a(this.f329237g, Math.round((1.0f - this.f329241n.getAnimatedFraction()) * this.f329241n.getDuration()));
        }
        if (this.f329242o) {
            return;
        }
        post(new q(this));
        this.f329242o = true;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (View.MeasureSpec.getMode(i16) == 1073741824) {
            FinderTabLayout finderTabLayout = this.f329243p;
            boolean z16 = true;
            if (finderTabLayout.F == 1 && finderTabLayout.C == 1) {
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
                if (iMax * childCount > getMeasuredWidth() - (finderTabLayout.f(16) * 2)) {
                    finderTabLayout.C = 0;
                    finderTabLayout.p(false);
                } else {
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
                }
                if (z16) {
                    super.onMeasure(i16, i17);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i16) {
        super.onRtlPropertiesChanged(i16);
    }

    public void setSelectedIndicatorColor(int i16) {
        Paint paint = this.f329235e;
        if (paint.getColor() != i16) {
            paint.setColor(i16);
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }

    public void setSelectedIndicatorHeight(int i16) {
        if (this.f329234d != i16) {
            this.f329234d = i16;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }
}
