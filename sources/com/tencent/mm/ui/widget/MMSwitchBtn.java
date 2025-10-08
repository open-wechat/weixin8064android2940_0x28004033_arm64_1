package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import y45.u1;
import y45.x1;

/* loaded from: classes10.dex */
public class MMSwitchBtn extends View implements View.OnClickListener {
    public static final /* synthetic */ int Q = 0;
    public final RectF A;
    public int B;
    public int C;
    public int D;
    public String E;
    public String F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public Vibrator f197949J;
    public final Context K;
    public boolean L;
    public final x1 M;
    public u1 N;
    public boolean P;

    /* renamed from: d */
    public float f197950d;

    /* renamed from: e */
    public float f197951e;

    /* renamed from: f */
    public long f197952f;

    /* renamed from: g */
    public int f197953g;

    /* renamed from: h */
    public int f197954h;

    /* renamed from: i */
    public int f197955i;

    /* renamed from: m */
    public int f197956m;

    /* renamed from: n */
    public int f197957n;

    /* renamed from: o */
    public boolean f197958o;

    /* renamed from: p */
    public boolean f197959p;

    /* renamed from: q */
    public int f197960q;

    /* renamed from: r */
    public int f197961r;

    /* renamed from: s */
    public float f197962s;

    /* renamed from: t */
    public float f197963t;

    /* renamed from: u */
    public int f197964u;

    /* renamed from: v */
    public int f197965v;

    /* renamed from: w */
    public int f197966w;

    /* renamed from: x */
    public boolean f197967x;

    /* renamed from: y */
    public final Paint f197968y;

    /* renamed from: z */
    public final RectF f197969z;

    public MMSwitchBtn(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f197958o = false;
        this.f197959p = false;
        this.f197967x = false;
        this.f197968y = new Paint(1);
        this.f197969z = new RectF();
        this.A = new RectF();
        this.G = false;
        this.H = false;
        this.I = true;
        this.L = true;
        this.M = new x1(this, null);
        this.P = false;
        this.K = context;
        c();
        e(context, attributeSet);
    }

    public final void a(boolean z16) {
        Vibrator vibrator = this.f197949J;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
        boolean z17 = this.L;
        x1 x1Var = this.M;
        if (!z17) {
            this.f197967x = z16;
            this.f197958o = false;
            x1Var.reset();
            x1Var.f429961d = z16 ? 1 : 0;
            f();
            invalidate();
            u1 u1Var = this.N;
            if (u1Var != null) {
                u1Var.onStatusChange(this.f197967x);
                return;
            }
            return;
        }
        this.f197958o = true;
        x1Var.reset();
        RectF rectF = this.A;
        if (z16) {
            x1Var.f429963f = (this.f197954h - ((long) rectF.left)) + this.f197961r;
            x1Var.f429961d = 1;
        } else {
            x1Var.f429963f = (long) rectF.left;
            x1Var.f429961d = 0;
        }
        x1Var.f429962e = rectF.left;
        x1Var.setDuration((x1Var.f429963f * 150) / this.f197954h);
        startAnimation(x1Var);
    }

    public final void b(boolean z16) {
        RectF rectF = this.A;
        float f16 = rectF.left;
        int i16 = this.f197961r;
        if (f16 < i16) {
            rectF.left = i16;
        }
        float dimensionPixelSize = this.f197954h + i16;
        if (z16) {
            dimensionPixelSize -= getResources().getDimensionPixelSize(R.dimen.aho) - getResources().getDimensionPixelSize(R.dimen.ahn);
        }
        if (rectF.left > dimensionPixelSize) {
            rectF.left = dimensionPixelSize;
        }
        if (this.G) {
            rectF.right = rectF.left + ((int) (this.f197963t * 2.0f));
        } else {
            rectF.right = rectF.left + getResources().getDimensionPixelSize(R.dimen.aho);
        }
        float f17 = this.f197955i - this.f197961r;
        if (rectF.right > f17) {
            rectF.right = f17;
        }
    }

    public final void c() throws Resources.NotFoundException {
        this.f197961r = getResources().getDimensionPixelSize(R.dimen.j_);
        this.f197962s = getResources().getDimensionPixelSize(R.dimen.ahm) / 2.0f;
        this.f197963t = getResources().getDimensionPixelSize(R.dimen.ahn) / 2.0f;
        this.f197964u = getResources().getColor(R.color.ags);
        this.f197965v = getResources().getColor(R.color.adn);
        this.f197966w = getResources().getColor(R.color.ado);
        getResources().getColor(R.color.adn);
        this.C = this.f197966w;
        this.B = this.f197965v;
        this.D = this.f197964u;
        this.f197960q = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnClickListener(this);
        this.f197949J = (Vibrator) this.K.getSystemService("vibrator");
    }

    public boolean d() {
        return this.f197967x;
    }

    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352112n);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s55.a.f352102d);
        this.C = typedArrayObtainStyledAttributes.getColor(2, this.f197966w);
        this.B = typedArrayObtainStyledAttributes.getColor(0, this.f197965v);
        this.D = typedArrayObtainStyledAttributes.getColor(4, this.f197964u);
        this.E = typedArrayObtainStyledAttributes.getString(3);
        this.F = typedArrayObtainStyledAttributes.getString(1);
        this.H = typedArrayObtainStyledAttributes2.getBoolean(0, false);
        this.I = typedArrayObtainStyledAttributes2.getBoolean(1, true);
        this.f197967x = this.H;
        typedArrayObtainStyledAttributes.recycle();
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void f() {
        int i16 = this.f197957n;
        int i17 = this.f197956m;
        RectF rectF = this.A;
        if (i16 < i17) {
            float f16 = ((i17 - i16) / 2) + this.f197961r;
            rectF.top = f16;
            rectF.bottom = (f16 + i16) - (r3 * 2);
        } else {
            rectF.top = this.f197961r;
            rectF.bottom = i17 - r0;
        }
        if (this.f197967x) {
            float f17 = this.f197955i - this.f197961r;
            rectF.right = f17;
            rectF.left = f17 - (this.f197963t * 2.0f);
        } else {
            rectF.left = this.f197961r;
            rectF.right = ((int) (this.f197963t * 2.0f)) + r0;
        }
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.I;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/MMSwitchBtn", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a(!this.f197967x);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        this.f197959p = false;
        ie0.a.h(this, "com/tencent/mm/ui/widget/MMSwitchBtn", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean zIsEnabled = isEnabled();
        RectF rectF = this.A;
        RectF rectF2 = this.f197969z;
        Paint paint = this.f197968y;
        if (zIsEnabled) {
            int i16 = this.B;
            paint.setAlpha(255);
            paint.setColor(i16);
            float f16 = this.f197962s;
            canvas.drawRoundRect(rectF2, f16, f16, paint);
            paint.setColor(this.C);
            paint.setAlpha(Math.min(255, (int) (((rectF.left - this.f197961r) / this.f197954h) * 255.0f)));
            float f17 = this.f197962s;
            canvas.drawRoundRect(rectF2, f17, f17, paint);
        } else {
            paint.setColor(this.f197967x ? this.C : this.B);
            paint.setAlpha(this.f197967x ? 76 : 7);
            float f18 = this.f197962s;
            canvas.drawRoundRect(rectF2, f18, f18, paint);
        }
        paint.setColor(this.D);
        float f19 = this.f197963t;
        canvas.drawRoundRect(rectF, f19, f19, paint);
        if (this.E == null || this.F == null) {
            return;
        }
        Paint paint2 = new Paint();
        paint2.setTextSize(getResources().getDimension(R.dimen.j4));
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setColor(getResources().getColor(R.color.ab0));
        paint2.setAntiAlias(true);
        int iMin = Math.min(255, (int) (((rectF.left - this.f197961r) / this.f197954h) * 255.0f));
        Rect rect = new Rect();
        String str = this.E;
        paint2.getTextBounds(str, 0, str.length(), rect);
        paint2.setAlpha(iMin);
        float fA = (((rectF2.left + rectF2.right) / 2.0f) - this.f197963t) + lk.a(getContext(), 1);
        float fHeight = (((rectF2.top + rectF2.bottom) / 2.0f) + (rect.height() / 2.0f)) - lk.a(getContext(), 1);
        canvas.drawText(this.E, fA, fHeight, paint2);
        float fA2 = (((rectF2.left + rectF2.right) / 2.0f) + this.f197963t) - lk.a(getContext(), 1);
        paint2.setAlpha(255 - iMin);
        canvas.drawText(this.F, fA2, fHeight, paint2);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        super.onLayout(z16, i16, i17, i18, i19);
        this.f197955i = i18 - i16;
        this.f197956m = i19 - i17;
        float fMin = Math.min((Math.min(r5, r4) - (this.f197961r * 2)) / 2, this.f197963t);
        this.f197963t = fMin;
        int i26 = (this.f197955i - ((int) (fMin * 2.0f))) - (this.f197961r * 2);
        this.f197954h = i26;
        this.f197953g = i26 / 2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.je);
        this.f197957n = dimensionPixelSize;
        int i27 = this.f197956m;
        RectF rectF = this.f197969z;
        if (dimensionPixelSize < i27) {
            float f16 = (i27 - dimensionPixelSize) / 2;
            rectF.top = f16;
            rectF.bottom = f16 + dimensionPixelSize;
        } else {
            rectF.top = 0.0f;
            rectF.bottom = i27;
        }
        rectF.left = 0.0f;
        rectF.right = this.f197955i;
        f();
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f197968y;
        paint.setStyle(style);
        paint.setColor(this.f197965v);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f197958o || !isEnabled()) {
            return true;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.A;
        boolean z16 = false;
        if (action == 0) {
            clearAnimation();
            this.f197950d = motionEvent.getX();
            this.f197951e = motionEvent.getY();
            this.f197952f = SystemClock.elapsedRealtime();
            this.f197959p = false;
            if (this.f197967x) {
                rectF.left -= getResources().getDimensionPixelSize(R.dimen.aho) - getResources().getDimensionPixelSize(R.dimen.ahn);
            } else {
                rectF.right += getResources().getDimensionPixelSize(R.dimen.aho) - getResources().getDimensionPixelSize(R.dimen.ahn);
            }
            invalidate();
        } else if (action == 1) {
            if (SystemClock.elapsedRealtime() - this.f197952f >= 300 && !this.f197967x) {
                this.G = false;
            } else {
                this.G = true;
            }
            a(!this.f197967x);
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            this.f197959p = false;
        } else if (action == 2) {
            if (this.f197959p) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                rectF.left += motionEvent.getX() - this.f197950d;
                this.G = false;
                b(true);
            } else {
                float x16 = motionEvent.getX() - this.f197950d;
                float y16 = motionEvent.getY() - this.f197951e;
                if (Math.abs(x16) >= this.f197960q / 10.0f) {
                    if (y16 == 0.0f) {
                        y16 = 1.0f;
                    }
                    if (Math.abs(x16 / y16) > 3.0f) {
                        z16 = true;
                    }
                }
                if (z16) {
                    this.f197959p = true;
                    ViewParent parent3 = getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            this.f197950d = motionEvent.getX();
            this.f197951e = motionEvent.getY();
        } else if (action == 3) {
            this.G = true;
            if (rectF.left > this.f197953g) {
                a(true);
            } else {
                a(false);
            }
            ViewParent parent4 = getParent();
            if (parent4 != null) {
                parent4.requestDisallowInterceptTouchEvent(false);
            }
            this.f197959p = false;
        }
        if (this.f197959p) {
            invalidate();
        }
        return true;
    }

    public void setCheck(boolean z16) {
        if (this.f197967x != z16) {
            clearAnimation();
            this.f197967x = z16;
            f();
            this.f197958o = false;
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        this.I = z16;
    }

    public void setOffColor(int i16) {
        this.B = i16;
    }

    public void setRemoveAnimateEndPost(boolean z16) {
        this.P = z16;
    }

    public void setSlideAnimationEnabled(boolean z16) {
        if (this.L != z16) {
            this.L = z16;
            if (z16) {
                return;
            }
            if (this.f197958o) {
                this.f197967x = this.M.f429961d == 1;
            }
            clearAnimation();
            f();
            this.f197958o = false;
            invalidate();
        }
    }

    public void setSwitchListener(u1 u1Var) {
        this.N = u1Var;
    }

    public MMSwitchBtn(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f197958o = false;
        this.f197959p = false;
        this.f197967x = false;
        this.f197968y = new Paint(1);
        this.f197969z = new RectF();
        this.A = new RectF();
        this.G = false;
        this.H = false;
        this.I = true;
        this.L = true;
        this.M = new x1(this, null);
        this.P = false;
        this.K = context;
        c();
        e(context, attributeSet);
    }

    public MMSwitchBtn(Context context) throws Resources.NotFoundException {
        super(context);
        this.f197958o = false;
        this.f197959p = false;
        this.f197967x = false;
        this.f197968y = new Paint(1);
        this.f197969z = new RectF();
        this.A = new RectF();
        this.G = false;
        this.H = false;
        this.I = true;
        this.L = true;
        this.M = new x1(this, null);
        this.P = false;
        this.K = context;
        c();
    }
}
