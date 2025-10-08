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
import y45.e4;
import y45.h4;

/* loaded from: classes3.dex */
public class WeSwitch extends View implements View.OnClickListener {
    public static final /* synthetic */ int N = 0;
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
    public Vibrator f198101J;
    public final Context K;
    public final h4 L;
    public e4 M;

    /* renamed from: d */
    public float f198102d;

    /* renamed from: e */
    public float f198103e;

    /* renamed from: f */
    public long f198104f;

    /* renamed from: g */
    public int f198105g;

    /* renamed from: h */
    public int f198106h;

    /* renamed from: i */
    public int f198107i;

    /* renamed from: m */
    public int f198108m;

    /* renamed from: n */
    public int f198109n;

    /* renamed from: o */
    public boolean f198110o;

    /* renamed from: p */
    public boolean f198111p;

    /* renamed from: q */
    public int f198112q;

    /* renamed from: r */
    public int f198113r;

    /* renamed from: s */
    public float f198114s;

    /* renamed from: t */
    public float f198115t;

    /* renamed from: u */
    public int f198116u;

    /* renamed from: v */
    public int f198117v;

    /* renamed from: w */
    public int f198118w;

    /* renamed from: x */
    public boolean f198119x;

    /* renamed from: y */
    public final Paint f198120y;

    /* renamed from: z */
    public final RectF f198121z;

    public WeSwitch(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f198110o = false;
        this.f198111p = false;
        this.f198119x = false;
        this.f198120y = new Paint(1);
        this.f198121z = new RectF();
        this.A = new RectF();
        this.G = false;
        this.H = false;
        this.I = true;
        this.L = new h4(this, null);
        this.K = context;
        c();
        d(context, attributeSet);
    }

    public final void a(boolean z16) {
        Vibrator vibrator = this.f198101J;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
        this.f198110o = true;
        h4 h4Var = this.L;
        h4Var.reset();
        RectF rectF = this.A;
        if (z16) {
            h4Var.f429848f = (this.f198106h - ((long) rectF.left)) + this.f198113r;
            h4Var.f429846d = 1;
        } else {
            h4Var.f429848f = (long) rectF.left;
            h4Var.f429846d = 0;
        }
        h4Var.f429847e = rectF.left;
        h4Var.setDuration((h4Var.f429848f * 150) / this.f198106h);
        startAnimation(h4Var);
    }

    public final void b(boolean z16) {
        RectF rectF = this.A;
        float f16 = rectF.left;
        int i16 = this.f198113r;
        if (f16 < i16) {
            rectF.left = i16;
        }
        float dimensionPixelSize = this.f198106h + i16;
        if (z16) {
            dimensionPixelSize -= getResources().getDimensionPixelSize(R.dimen.aho) - getResources().getDimensionPixelSize(R.dimen.ahn);
        }
        if (rectF.left > dimensionPixelSize) {
            rectF.left = dimensionPixelSize;
        }
        if (this.G) {
            rectF.right = rectF.left + ((int) (this.f198115t * 2.0f));
        } else {
            rectF.right = rectF.left + getResources().getDimensionPixelSize(R.dimen.aho);
        }
        float dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.ahp) - this.f198113r;
        if (rectF.right > dimensionPixelSize2) {
            rectF.right = dimensionPixelSize2;
        }
    }

    public final void c() throws Resources.NotFoundException {
        this.f198113r = getResources().getDimensionPixelSize(R.dimen.j_);
        this.f198114s = getResources().getDimensionPixelSize(R.dimen.ahm) / 2.0f;
        this.f198115t = getResources().getDimensionPixelSize(R.dimen.ahn) / 2.0f;
        this.f198116u = getResources().getColor(R.color.ags);
        this.f198117v = getResources().getColor(R.color.adn);
        this.f198118w = getResources().getColor(R.color.ado);
        getResources().getColor(R.color.adn);
        this.C = this.f198118w;
        this.B = this.f198117v;
        this.D = this.f198116u;
        this.f198112q = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnClickListener(this);
        this.f198101J = (Vibrator) this.K.getSystemService("vibrator");
    }

    public final void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352112n);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s55.a.f352102d);
        this.C = typedArrayObtainStyledAttributes.getColor(2, this.f198118w);
        this.B = typedArrayObtainStyledAttributes.getColor(0, this.f198117v);
        this.D = typedArrayObtainStyledAttributes.getColor(4, this.f198116u);
        this.E = typedArrayObtainStyledAttributes.getString(3);
        this.F = typedArrayObtainStyledAttributes.getString(1);
        this.H = typedArrayObtainStyledAttributes2.getBoolean(0, false);
        this.I = typedArrayObtainStyledAttributes2.getBoolean(1, true);
        this.f198119x = this.H;
        typedArrayObtainStyledAttributes.recycle();
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void e() {
        int i16 = this.f198109n;
        int i17 = this.f198108m;
        RectF rectF = this.A;
        if (i16 < i17) {
            float f16 = ((i17 - i16) / 2) + this.f198113r;
            rectF.top = f16;
            rectF.bottom = (f16 + i16) - (r3 * 2);
        } else {
            rectF.top = this.f198113r;
            rectF.bottom = i17 - r0;
        }
        if (!this.f198119x) {
            rectF.left = this.f198113r;
            rectF.right = ((int) (this.f198115t * 2.0f)) + r0;
        } else {
            int i18 = this.f198106h;
            int i19 = this.f198113r;
            rectF.left = i18 + i19;
            rectF.right = this.f198107i - i19;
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
        ie0.a.b("com/tencent/mm/ui/widget/WeSwitch", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a(!this.f198119x);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        this.f198111p = false;
        ie0.a.h(this, "com/tencent/mm/ui/widget/WeSwitch", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean zIsEnabled = isEnabled();
        RectF rectF = this.A;
        RectF rectF2 = this.f198121z;
        Paint paint = this.f198120y;
        if (zIsEnabled) {
            int i16 = this.B;
            paint.setAlpha(255);
            paint.setColor(i16);
            float f16 = this.f198114s;
            canvas.drawRoundRect(rectF2, f16, f16, paint);
            paint.setColor(this.C);
            paint.setAlpha(Math.min(255, (int) (((rectF.left - this.f198113r) / this.f198106h) * 255.0f)));
            float f17 = this.f198114s;
            canvas.drawRoundRect(rectF2, f17, f17, paint);
        } else {
            paint.setColor(this.f198119x ? this.C : this.B);
            paint.setAlpha(this.f198119x ? 76 : 7);
            float f18 = this.f198114s;
            canvas.drawRoundRect(rectF2, f18, f18, paint);
        }
        paint.setColor(this.D);
        float f19 = this.f198115t;
        canvas.drawRoundRect(rectF, f19, f19, paint);
        if (this.E == null || this.F == null) {
            return;
        }
        Paint paint2 = new Paint();
        paint2.setTextSize(getResources().getDimension(R.dimen.j4));
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setColor(getResources().getColor(R.color.ab0));
        paint2.setAntiAlias(true);
        int iMin = Math.min(255, (int) (((rectF.left - this.f198113r) / this.f198106h) * 255.0f));
        Rect rect = new Rect();
        String str = this.E;
        paint2.getTextBounds(str, 0, str.length(), rect);
        paint2.setAlpha(iMin);
        float fA = (((rectF2.left + rectF2.right) / 2.0f) - this.f198115t) + lk.a(getContext(), 1);
        float fHeight = (((rectF2.top + rectF2.bottom) / 2.0f) + (rect.height() / 2.0f)) - lk.a(getContext(), 1);
        canvas.drawText(this.E, fA, fHeight, paint2);
        float fA2 = (((rectF2.left + rectF2.right) / 2.0f) + this.f198115t) - lk.a(getContext(), 1);
        paint2.setAlpha(255 - iMin);
        canvas.drawText(this.F, fA2, fHeight, paint2);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i18 - i16;
        this.f198107i = i26;
        this.f198108m = i19 - i17;
        int i27 = (i26 - ((int) (this.f198115t * 2.0f))) - (this.f198113r * 2);
        this.f198106h = i27;
        this.f198105g = i27 / 2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.je);
        this.f198109n = dimensionPixelSize;
        int i28 = this.f198108m;
        RectF rectF = this.f198121z;
        if (dimensionPixelSize < i28) {
            float f16 = (i28 - dimensionPixelSize) / 2;
            rectF.top = f16;
            rectF.bottom = f16 + dimensionPixelSize;
        } else {
            rectF.top = 0.0f;
            rectF.bottom = i28;
        }
        rectF.left = 0.0f;
        rectF.right = this.f198107i;
        e();
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f198120y;
        paint.setStyle(style);
        paint.setColor(this.f198117v);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f198110o || !isEnabled()) {
            return true;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.A;
        boolean z16 = false;
        if (action == 0) {
            clearAnimation();
            this.f198102d = motionEvent.getX();
            this.f198103e = motionEvent.getY();
            this.f198104f = SystemClock.elapsedRealtime();
            this.f198111p = false;
            if (this.f198119x) {
                rectF.left -= getResources().getDimensionPixelSize(R.dimen.aho) - getResources().getDimensionPixelSize(R.dimen.ahn);
            } else {
                rectF.right += getResources().getDimensionPixelSize(R.dimen.aho) - getResources().getDimensionPixelSize(R.dimen.ahn);
            }
            invalidate();
        } else if (action == 1) {
            if (SystemClock.elapsedRealtime() - this.f198104f >= 300 && !this.f198119x) {
                this.G = false;
            } else {
                this.G = true;
            }
            a(!this.f198119x);
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            this.f198111p = false;
        } else if (action == 2) {
            if (this.f198111p) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                rectF.left += motionEvent.getX() - this.f198102d;
                this.G = false;
                b(true);
            } else {
                float x16 = motionEvent.getX() - this.f198102d;
                float y16 = motionEvent.getY() - this.f198103e;
                if (Math.abs(x16) >= this.f198112q / 10.0f) {
                    if (y16 == 0.0f) {
                        y16 = 1.0f;
                    }
                    if (Math.abs(x16 / y16) > 3.0f) {
                        z16 = true;
                    }
                }
                if (z16) {
                    this.f198111p = true;
                    ViewParent parent3 = getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            this.f198102d = motionEvent.getX();
            this.f198103e = motionEvent.getY();
        } else if (action == 3) {
            this.G = true;
            if (rectF.left > this.f198105g) {
                a(true);
            } else {
                a(false);
            }
            ViewParent parent4 = getParent();
            if (parent4 != null) {
                parent4.requestDisallowInterceptTouchEvent(false);
            }
            this.f198111p = false;
        }
        if (this.f198111p) {
            invalidate();
        }
        return true;
    }

    public void setCheck(boolean z16) {
        if (this.f198119x != z16) {
            clearAnimation();
            this.f198119x = z16;
            e();
            this.f198110o = false;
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

    public void setSwitchListener(e4 e4Var) {
        this.M = e4Var;
    }

    public WeSwitch(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f198110o = false;
        this.f198111p = false;
        this.f198119x = false;
        this.f198120y = new Paint(1);
        this.f198121z = new RectF();
        this.A = new RectF();
        this.G = false;
        this.H = false;
        this.I = true;
        this.L = new h4(this, null);
        this.K = context;
        c();
        d(context, attributeSet);
    }
}
