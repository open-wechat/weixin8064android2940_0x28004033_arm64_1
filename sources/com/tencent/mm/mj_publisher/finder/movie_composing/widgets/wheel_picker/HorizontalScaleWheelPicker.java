package com.tencent.mm.mj_publisher.finder.movie_composing.widgets.wheel_picker;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cp0.y6;
import di5.a;
import fi5.d;
import java.util.ArrayList;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ps0.l;
import wq0.b;
import wq0.c;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0014J\b\u0010\t\u001a\u00020\u0003H\u0014J\b\u0010\n\u001a\u00020\u0003H\u0014J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/wheel_picker/HorizontalScaleWheelPicker;", "Landroid/view/View;", "", "", "getItemWidth", "getGapWidth", "", "getSuggestedMinimumWidth", "getSuggestedMinimumHeight", "getLeftFadingEdgeStrength", "getRightFadingEdgeStrength", "getCurrentSpeed", "()Ljava/lang/Integer;", "Lwq0/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnScrollListener", "", TPReportKeys.Common.COMMON_NETWORK_SPEED, "setSpeed", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class HorizontalScaleWheelPicker extends View {
    public final int A;
    public final int B;
    public final int C;
    public final OverScroller D;
    public VelocityTracker E;
    public final int F;
    public final int G;
    public float H;
    public boolean I;

    /* renamed from: J */
    public float f65393J;
    public float K;
    public float L;
    public float M;
    public int N;
    public b P;
    public c Q;
    public final boolean R;
    public final int S;
    public final int T;
    public final int U;
    public int V;

    /* renamed from: d */
    public int f65394d;

    /* renamed from: e */
    public int f65395e;

    /* renamed from: f */
    public final float f65396f;

    /* renamed from: g */
    public final int f65397g;

    /* renamed from: h */
    public final int f65398h;

    /* renamed from: i */
    public final int f65399i;

    /* renamed from: m */
    public int f65400m;

    /* renamed from: n */
    public int f65401n;

    /* renamed from: o */
    public int f65402o;

    /* renamed from: p */
    public int f65403p;

    /* renamed from: q */
    public final int f65404q;

    /* renamed from: r */
    public final int f65405r;

    /* renamed from: s */
    public final ArrayList f65406s;

    /* renamed from: t */
    public final ArrayList f65407t;

    /* renamed from: u */
    public int f65408u;

    /* renamed from: v */
    public final Paint f65409v;

    /* renamed from: w */
    public final Paint f65410w;

    /* renamed from: x */
    public final Paint f65411x;

    /* renamed from: y */
    public final Paint f65412y;

    /* renamed from: z */
    public final Paint f65413z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalScaleWheelPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final float getGapWidth() {
        return getItemWidth() - ((int) (m.a(a3.f181960a).getDisplayMetrics().density * 1));
    }

    private final float getItemWidth() {
        return (getWidth() * 1.0f) / (this.f65398h - 2);
    }

    public final void a() {
        this.N = 0;
        float f16 = this.K - this.f65393J;
        float fAbs = Math.abs(f16);
        float f17 = this.M;
        if (fAbs > f17 / 2) {
            if (f16 > 0.0f) {
                f17 = -f17;
            }
            f16 += f17;
        }
        int iB = d.b(f16);
        if (iB != 0) {
            OverScroller overScroller = this.D;
            if (overScroller != null) {
                overScroller.startScroll(getScrollX(), getScrollY(), iB, 0, 800);
            }
            postInvalidateOnAnimation();
        }
        d(0);
    }

    public final int b(int i16, int i17, int i18) {
        int size = View.MeasureSpec.getSize(i18);
        int mode = View.MeasureSpec.getMode(View.MeasureSpec.getMode(i18));
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                return size;
            }
            if (i17 != -2 && i17 != -1) {
                i16 = i17;
            }
        } else {
            if (i17 != -2) {
                if (i17 == -1) {
                    return size;
                }
                if (i17 > size) {
                    i17 = size;
                }
                return i17;
            }
            if (i16 > size) {
                i16 = size;
            }
        }
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r6 = this;
            java.util.ArrayList r0 = r6.f65406s
            r0.clear()
            java.util.ArrayList r1 = r6.f65407t
            r1.clear()
            int r2 = r6.f65403p
            int r3 = r6.f65400m
            r4 = 0
            if (r2 >= r3) goto L16
            if (r3 > 0) goto L14
            goto L18
        L14:
            r2 = r3
            goto L19
        L16:
            if (r2 > 0) goto L19
        L18:
            r2 = r4
        L19:
            r6.f65408u = r2
            r2 = r4
        L1c:
            int r3 = r6.f65398h
            if (r2 >= r3) goto L44
            int r3 = r6.f65408u
            int r5 = r6.f65404q
            int r5 = r2 - r5
            int r3 = r3 + r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r0.add(r5)
            int r5 = r6.f65403p
            if (r3 >= r5) goto L33
            goto L37
        L33:
            int r5 = r6.f65402o
            if (r3 <= r5) goto L39
        L37:
            r3 = r4
            goto L3a
        L39:
            r3 = 1
        L3a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r1.add(r3)
            int r2 = r2 + 1
            goto L1c
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.widgets.wheel_picker.HorizontalScaleWheelPicker.c():void");
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        OverScroller overScroller = this.D;
        boolean z16 = false;
        if (overScroller != null && overScroller.computeScrollOffset()) {
            z16 = true;
        }
        if (!z16) {
            if (this.I) {
                return;
            }
            a();
            return;
        }
        int currX = overScroller.getCurrX();
        int currY = overScroller.getCurrY();
        if (this.N == 0) {
            this.N = overScroller.getStartX();
        }
        scrollBy(currX - this.N, currY);
        this.N = currX;
        invalidate();
    }

    public final void d(int i16) {
        a onSpeedChanged;
        if (this.V == i16) {
            return;
        }
        this.V = i16;
        b bVar = this.P;
        if (bVar != null) {
            y6 y6Var = (y6) bVar;
            if (i16 != 0 || (onSpeedChanged = y6Var.f205125a.getOnSpeedChanged()) == null) {
                return;
            }
            onSpeedChanged.invoke();
        }
    }

    public final Integer getCurrentSpeed() {
        c cVar = this.Q;
        if (cVar != null) {
            return Integer.valueOf(cVar.a(this.f65408u));
        }
        return null;
    }

    @Override // android.view.View
    /* renamed from: getLeftFadingEdgeStrength, reason: from getter */
    public float getF65396f() {
        return this.f65396f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        return this.f65396f;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        int suggestedMinimumWidth = super.getSuggestedMinimumWidth();
        int i16 = this.f65399i;
        if (i16 <= 0) {
            return suggestedMinimumWidth;
        }
        Paint.FontMetricsInt fontMetricsInt = this.f65409v.getFontMetricsInt();
        int i17 = (fontMetricsInt.descent - fontMetricsInt.ascent) * i16;
        return suggestedMinimumWidth < i17 ? i17 : suggestedMinimumWidth;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        int iMeasureText;
        int suggestedMinimumHeight = super.getSuggestedMinimumHeight();
        if (this.f65399i <= 0) {
            return suggestedMinimumHeight;
        }
        Paint paint = this.f65409v;
        float f16 = this.C;
        paint.setTextSize(1.3f * f16);
        if (this.Q != null) {
            if ("".length() > 0) {
                iMeasureText = (int) paint.measureText("");
                paint.setTextSize(f16 * 1.0f);
            } else {
                iMeasureText = (int) paint.measureText("0000");
                paint.setTextSize(f16 * 1.0f);
            }
        } else {
            iMeasureText = (int) paint.measureText(String.valueOf(this.f65400m));
            int iMeasureText2 = (int) paint.measureText(String.valueOf(this.f65401n));
            paint.setTextSize(f16 * 1.0f);
            if (iMeasureText <= iMeasureText2) {
                iMeasureText = iMeasureText2;
            }
        }
        return suggestedMinimumHeight < iMeasureText ? iMeasureText : suggestedMinimumHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0260 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0070  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.widgets.wheel_picker.HorizontalScaleWheelPicker.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            this.M = getItemWidth();
            this.L = getGapWidth();
            float width = (getWidth() / 2.0f) - (this.M * this.f65404q);
            this.K = width;
            this.f65393J = width;
            boolean z17 = this.R;
            setHorizontalFadingEdgeEnabled(z17);
            if (z17) {
                setFadingEdgeLength(this.S);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        setMeasuredDimension(b(getSuggestedMinimumWidth(), layoutParams.width, i16) + getPaddingLeft() + getPaddingRight(), b(getSuggestedMinimumHeight(), layoutParams.height, i17) + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int i16;
        o.g(event, "event");
        if (this.E == null) {
            this.E = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.E;
        if (velocityTracker != null) {
            velocityTracker.addMovement(event);
        }
        int actionMasked = event.getActionMasked();
        OverScroller overScroller = this.D;
        boolean z16 = false;
        if (actionMasked == 0) {
            if (overScroller != null && !overScroller.isFinished()) {
                z16 = true;
            }
            if (z16 && overScroller != null) {
                overScroller.forceFinished(true);
            }
            this.H = event.getX();
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                float x16 = event.getX() - this.H;
                if (!this.I) {
                    float f16 = 0;
                    if (Math.abs(x16) > f16) {
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        x16 = x16 > 0.0f ? x16 - f16 : x16 + f16;
                        d(1);
                        this.I = true;
                    }
                }
                if (this.I) {
                    scrollBy((int) x16, 0);
                    invalidate();
                    this.H = event.getX();
                }
            } else if (actionMasked == 3) {
                if (this.I) {
                    this.I = false;
                }
                a();
                VelocityTracker velocityTracker2 = this.E;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                }
                this.E = null;
            }
        } else if (this.I) {
            this.I = false;
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            VelocityTracker velocityTracker3 = this.E;
            if (velocityTracker3 != null) {
                velocityTracker3.computeCurrentVelocity(1000, this.F);
                int xVelocity = (int) velocityTracker3.getXVelocity();
                if (Math.abs(xVelocity) > this.G) {
                    this.N = 0;
                    if (overScroller != null) {
                        i16 = 2;
                        overScroller.fling(getScrollX(), getScrollY(), xVelocity, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0, (int) (getItemWidth() * 0.7d), 0);
                    } else {
                        i16 = 2;
                    }
                    postInvalidateOnAnimation();
                    d(i16);
                } else {
                    a();
                }
            } else {
                a();
            }
            VelocityTracker velocityTracker4 = this.E;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
            }
            this.E = null;
        } else {
            int iB = d.b(((int) event.getX()) / this.M) - this.f65405r;
            this.N = 0;
            if (overScroller != null) {
                overScroller.startScroll(0, 0, d.b((-this.M) * iB), 0, this.f65397g);
            }
            invalidate();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0032, code lost:
    
        if (((java.lang.Number) r7).intValue() <= r10.f65403p) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x007f, code lost:
    
        if (((java.lang.Number) r7).intValue() >= r10.f65402o) goto L138;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void scrollBy(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.widgets.wheel_picker.HorizontalScaleWheelPicker.scrollBy(int, int):void");
    }

    public final void setOnScrollListener(b listener) {
        o.g(listener, "listener");
        this.P = listener;
    }

    public final void setSpeed(double d16) {
        if (this.Q != null) {
            int iA = d.a(d16 * 100);
            if (iA < 25) {
                iA = 25;
            } else if (iA >= 100) {
                iA = ((iA - 100) / 10) + 100;
            }
            if (this.f65408u == iA) {
                return;
            }
            this.f65408u = iA;
            ArrayList arrayList = this.f65406s;
            arrayList.clear();
            for (int i16 = 0; i16 < this.f65398h; i16++) {
                arrayList.add(Integer.valueOf(this.f65408u + (i16 - this.f65404q)));
            }
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalScaleWheelPicker(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65394d = 5;
        this.f65395e = 10;
        this.f65396f = 1.0f;
        this.f65397g = 300;
        int dimensionPixelSize = m.a(context).getDimensionPixelSize(R.dimen.ag4);
        int dimensionPixelSize2 = m.a(context).getDimensionPixelSize(R.dimen.ag3);
        this.f65402o = Integer.MAX_VALUE;
        this.f65403p = Integer.MIN_VALUE;
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(R.color.ac_, null));
        this.f65409v = paint;
        Paint paint2 = new Paint();
        paint2.setColor(getResources().getColor(R.color.ac_, null));
        this.f65410w = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(m.a(a3.f181960a).getDisplayMetrics().density * 1.0f);
        this.f65411x = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        paint4.setColor(getResources().getColor(R.color.acw, null));
        paint4.setStrokeWidth(m.a(a3.f181960a).getDisplayMetrics().density * 2.0f);
        this.f65412y = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(getResources().getColor(R.color.acw, null));
        this.f65413z = paint5;
        this.R = true;
        this.S = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 64);
        this.T = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 11);
        this.U = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f330458b, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i17 = typedArrayObtainStyledAttributes.getInt(12, 30) + 2;
        this.f65398h = i17;
        this.f65404q = (i17 - 1) / 2;
        int i18 = i17 - 2;
        this.f65399i = i18;
        this.f65405r = (i18 - 1) / 2;
        this.f65406s = new ArrayList(i17);
        this.f65407t = new ArrayList(i17);
        this.f65400m = typedArrayObtainStyledAttributes.getInt(5, Integer.MIN_VALUE);
        this.f65401n = typedArrayObtainStyledAttributes.getInt(3, Integer.MAX_VALUE);
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            this.f65402o = typedArrayObtainStyledAttributes.getInt(4, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f65403p = typedArrayObtainStyledAttributes.getInt(6, 0);
        }
        typedArrayObtainStyledAttributes.getFloat(8, 0.3f);
        this.D = new OverScroller(context, new DecelerateInterpolator(2.5f));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.F = viewConfiguration.getScaledMaximumFlingVelocity() / 4;
        this.G = viewConfiguration.getScaledMinimumFlingVelocity();
        this.A = typedArrayObtainStyledAttributes.getColor(7, m.a(context).getColor(R.color.ac8, null));
        this.B = typedArrayObtainStyledAttributes.getColor(9, m.a(context).getColor(R.color.ac9, null));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        this.C = dimensionPixelSize3;
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize2);
        int i19 = typedArrayObtainStyledAttributes.getInt(0, 1);
        String str = i19 != 0 ? (i19 == 1 || i19 != 2) ? "CENTER" : "RIGHT" : "LEFT";
        this.R = typedArrayObtainStyledAttributes.getBoolean(2, true);
        int i26 = typedArrayObtainStyledAttributes.getInt(11, 0);
        paint.setAntiAlias(true);
        paint.setAntiAlias(true);
        paint.setTextSize(dimensionPixelSize3);
        paint.setTextAlign(Paint.Align.valueOf(str));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setTypeface(i26 != 0 ? i26 != 1 ? i26 != 2 ? Typeface.DEFAULT : Typeface.SERIF : Typeface.SANS_SERIF : Typeface.DEFAULT);
        paint2.setAntiAlias(true);
        paint2.setAntiAlias(true);
        paint2.setTextSize(dimensionPixelSize4);
        paint2.setTextAlign(Paint.Align.valueOf(str));
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setTypeface(i26 != 0 ? i26 != 1 ? i26 != 2 ? Typeface.DEFAULT : Typeface.SERIF : Typeface.SANS_SERIF : Typeface.DEFAULT);
        typedArrayObtainStyledAttributes.recycle();
        c();
    }
}
