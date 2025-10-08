package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import di5.p;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0004\b\f\u0010\rJ\"\u0010\u0006\u001a\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/SectionSeekBar;", "Landroid/view/View;", "Lkotlin/Function2;", "", "Loh5/f0;", "callback", "setOnProgressChanged", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SectionSeekBar extends View {
    public final int A;
    public int B;
    public p C;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f65364d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f65365e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f65366f;

    /* renamed from: g, reason: collision with root package name */
    public final float f65367g;

    /* renamed from: h, reason: collision with root package name */
    public final float f65368h;

    /* renamed from: i, reason: collision with root package name */
    public final float f65369i;

    /* renamed from: m, reason: collision with root package name */
    public final float f65370m;

    /* renamed from: n, reason: collision with root package name */
    public final int f65371n;

    /* renamed from: o, reason: collision with root package name */
    public final float f65372o;

    /* renamed from: p, reason: collision with root package name */
    public final float f65373p;

    /* renamed from: q, reason: collision with root package name */
    public final int f65374q;

    /* renamed from: r, reason: collision with root package name */
    public final int f65375r;

    /* renamed from: s, reason: collision with root package name */
    public final int f65376s;

    /* renamed from: t, reason: collision with root package name */
    public final int f65377t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f65378u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f65379v;

    /* renamed from: w, reason: collision with root package name */
    public float f65380w;

    /* renamed from: x, reason: collision with root package name */
    public float f65381x;

    /* renamed from: y, reason: collision with root package name */
    public final String[] f65382y;

    /* renamed from: z, reason: collision with root package name */
    public int f65383z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SectionSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(int i16) {
        String[] strArr = this.f65382y;
        int i17 = this.A;
        int length = strArr.length;
        if (i17 > 0) {
            length = Math.min(i17, length);
        }
        int iMax = Math.max(Math.min(length - 1, i16), 0);
        if (iMax == this.f65383z) {
            return;
        }
        this.f65383z = iMax;
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f65381x == 0.0f) {
            return;
        }
        Paint paint = this.f65364d;
        paint.setColor(-16777216);
        Paint paint2 = this.f65365e;
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        o.f(fontMetrics, "getFontMetrics(...)");
        float f16 = fontMetrics.bottom;
        float f17 = 2;
        float f18 = ((f16 - fontMetrics.top) / f17) - f16;
        String[] strArr = this.f65382y;
        int length = strArr.length;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            float f19 = this.f65372o;
            int i18 = this.f65371n;
            int i19 = this.f65375r;
            RectF rectF = this.f65366f;
            if (i16 >= length) {
                paint.setColor(i19);
                float f26 = 4;
                rectF.left = (this.f65381x / f17) - ((int) (m.a(a3.f181960a).getDisplayMetrics().density * f26));
                rectF.right = (getWidth() - (this.f65381x / f17)) + ((int) (m.a(a3.f181960a).getDisplayMetrics().density * f26));
                float f27 = rectF.bottom + i18;
                float f28 = this.f65373p;
                float f29 = f27 + f28;
                rectF.top = f29;
                rectF.bottom = f29 + this.f65367g;
                canvas.drawRoundRect(rectF, f19, f19, paint);
                paint.setColor(this.f65376s);
                canvas.drawCircle(this.f65381x * (this.f65383z + 0.5f), rectF.centerY(), f28, paint);
                return;
            }
            String str = strArr[i16];
            int i26 = i17 + 1;
            int i27 = this.f65383z;
            String[] strArr2 = strArr;
            int i28 = this.f65377t;
            paint.setColor(i27 == i17 ? i28 : i19);
            if (this.f65383z != i17) {
                i28 = this.f65374q;
            }
            paint2.setColor(i28);
            int i29 = this.A;
            if (1 <= i29 && i29 <= i17) {
                paint2.setColor(i19);
            }
            float f36 = this.f65368h;
            float f37 = i17 + 0.5f;
            canvas.drawText(str, this.f65381x * f37, (f36 / f17) + f18, paint2);
            float f38 = f36 + i18;
            rectF.top = f38;
            rectF.bottom = f38 + this.f65370m;
            float f39 = this.f65381x * f37;
            float f46 = this.f65369i;
            float f47 = f39 - (f46 / f17);
            rectF.left = f47;
            rectF.right = f47 + (f46 / f17);
            canvas.drawRoundRect(rectF, f19, f19, paint);
            i16++;
            i17 = i26;
            strArr = strArr2;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE) {
            int i18 = this.f65371n;
            setMeasuredDimension(View.MeasureSpec.getSize(i16), (int) (this.f65368h + i18 + this.f65370m + i18 + (this.f65373p * 2) + i18));
        } else {
            super.onMeasure(i16, i17);
        }
        this.f65381x = getMeasuredWidth() / this.f65382y.length;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p pVar;
        p pVar2;
        if (this.f65381x == 0.0f) {
            return super.onTouchEvent(motionEvent);
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            float x16 = motionEvent.getX();
            this.f65380w = x16;
            boolean z16 = Math.abs(x16 - ((((float) this.f65383z) + 0.5f) * this.f65381x)) < this.f65381x / ((float) 2);
            this.f65378u = z16;
            this.f65379v = !z16;
            this.B = this.f65383z;
            if (z16) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            float x17 = motionEvent.getX() - this.f65380w;
            if (this.f65378u) {
                if (Math.abs(x17) >= this.f65381x * 0.25f) {
                    float x18 = (motionEvent.getX() / this.f65381x) - 0.5f;
                    int iRound = Math.round(x18);
                    if (Math.abs(x18 - iRound) >= 0.3f) {
                        iRound = this.f65383z;
                    }
                    a(iRound);
                }
            } else if (this.f65379v) {
                this.f65379v = Math.abs(x17) < ((float) ((int) (m.a(a3.f181960a).getDisplayMetrics().density * ((float) 4))));
            }
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            int i16 = this.B;
            int i17 = this.f65383z;
            if (i16 != i17 && (pVar2 = this.C) != null) {
                pVar2.invoke(Integer.valueOf(i17), Integer.valueOf(this.B));
            }
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            if (this.f65379v) {
                float f16 = (this.f65380w / this.f65381x) - 0.5f;
                int iRound2 = Math.round(f16);
                if (Math.abs(f16 - iRound2) >= 0.3f) {
                    iRound2 = this.f65383z;
                }
                int i18 = this.A;
                if (i18 <= 0 || iRound2 < i18) {
                    a(iRound2);
                }
            }
            int i19 = this.B;
            int i26 = this.f65383z;
            if (i19 != i26 && (pVar = this.C) != null) {
                pVar.invoke(Integer.valueOf(i26), Integer.valueOf(this.B));
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setOnProgressChanged(p pVar) {
        this.C = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65364d = new Paint(1);
        Paint paint = new Paint(1);
        this.f65365e = paint;
        this.f65366f = new RectF();
        this.f65367g = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 1);
        this.f65368h = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 16);
        this.f65369i = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 4);
        this.f65370m = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 5);
        this.f65371n = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 8);
        this.f65372o = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 2);
        this.f65373p = (int) (m.a(a3.f181960a).getDisplayMetrics().density * r0);
        this.f65374q = getResources().getColor(R.color.ada);
        this.f65375r = getResources().getColor(R.color.ad_);
        this.f65376s = -1;
        this.f65377t = getResources().getColor(R.color.ad9);
        this.f65382y = new String[0];
        this.A = 2;
        paint.setTextSize(TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics()));
        paint.setTextAlign(Paint.Align.CENTER);
    }
}
