package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import is4.a;
import tw4.d5;
import tw4.n9;
import tw4.o9;

/* loaded from: classes12.dex */
public abstract class VerticalScrollBar extends View {
    public Context A;
    public int B;

    /* renamed from: d, reason: collision with root package name */
    public float f186108d;

    /* renamed from: e, reason: collision with root package name */
    public int f186109e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f186110f;

    /* renamed from: g, reason: collision with root package name */
    public int f186111g;

    /* renamed from: h, reason: collision with root package name */
    public float f186112h;

    /* renamed from: i, reason: collision with root package name */
    public float f186113i;

    /* renamed from: m, reason: collision with root package name */
    public float f186114m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f186115n;

    /* renamed from: o, reason: collision with root package name */
    public d5 f186116o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f186117p;

    /* renamed from: q, reason: collision with root package name */
    public o9 f186118q;

    /* renamed from: r, reason: collision with root package name */
    public Paint f186119r;

    /* renamed from: s, reason: collision with root package name */
    public int f186120s;

    /* renamed from: t, reason: collision with root package name */
    public int f186121t;

    /* renamed from: u, reason: collision with root package name */
    public int f186122u;

    /* renamed from: v, reason: collision with root package name */
    public int f186123v;

    /* renamed from: w, reason: collision with root package name */
    public int f186124w;

    /* renamed from: x, reason: collision with root package name */
    public int f186125x;

    /* renamed from: y, reason: collision with root package name */
    public int f186126y;

    /* renamed from: z, reason: collision with root package name */
    public View f186127z;

    public VerticalScrollBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186113i = 0.0f;
        this.f186115n = false;
        this.B = 0;
        c();
        this.A = context;
        setFocusable(true);
        setFocusableInTouchMode(true);
        j.d(context, 3.0f);
        this.f186127z = View.inflate(context, getToastLayoutId(), null);
        this.f186124w = j.d(context, this.f186109e);
        this.f186125x = this.A.getResources().getDisplayMetrics().widthPixels;
        this.f186126y = this.A.getResources().getDisplayMetrics().heightPixels;
        View view = this.f186127z;
        int i16 = this.f186124w;
        this.f186116o = new d5(view, i16, i16);
        this.f186117p = (TextView) this.f186127z.findViewById(R.id.mvd);
        this.f186120s = lk.c(this.A, R.attr.f34893a);
        this.f186121t = this.A.getResources().getColor(R.color.f36366ab0);
        this.f186122u = context.getResources().getColor(R.color.aaq);
        this.f186123v = lk.a(getContext(), 7);
        Paint paint = new Paint();
        this.f186119r = paint;
        paint.setAntiAlias(true);
        this.B = (int) (((((Math.max(this.f186126y, this.f186125x) - nk.a(this.A)) - nk.h(this.A)) - nk.c(this.A)) - ((int) (a.f(this.A, R.dimen.f36442b2) * a.m(this.A)))) / (this.f186110f.length * this.f186108d));
    }

    public void a(Canvas canvas, float f16, float f17, float f18, Paint paint, int i16) {
        canvas.drawCircle(f16, f17, f18, paint);
    }

    public void b(Canvas canvas, float f16, float f17, Paint paint, int i16, boolean z16) {
        String str = this.f186110f[i16];
        if (str == null) {
            return;
        }
        canvas.drawText(str, f16, f17, paint);
    }

    public abstract void c();

    public void d(String str) {
        this.f186117p.setText(str);
    }

    public abstract int getToastLayoutId();

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i16;
        super.onDraw(canvas);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int iA = lk.a(getContext(), 9);
        float fA = lk.a(getContext(), 11);
        this.f186112h = fA;
        int i17 = this.B;
        if (fA > i17) {
            fA = i17;
        }
        this.f186112h = fA;
        float f16 = iA;
        if (fA < f16) {
            fA = f16;
        }
        this.f186112h = fA;
        this.f186119r.setTextSize(fA);
        float f17 = this.f186113i;
        float f18 = this.f186112h;
        if (f17 != f18) {
            this.f186113i = f18;
            post(new n9(this, measuredHeight, measuredWidth));
        }
        if (this.f186115n && this.f186111g != 0) {
            this.f186119r.setStyle(Paint.Style.FILL);
            this.f186119r.setColor(this.f186122u);
            float f19 = this.f186112h;
            a(canvas, measuredWidth / 2.0f, (f19 / 2.0f) + (this.f186111g * f19 * this.f186108d) + lk.a(this.A, 1), this.f186123v, this.f186119r, this.f186111g);
        }
        this.f186119r.setTextAlign(Paint.Align.CENTER);
        int i18 = 0;
        while (i18 < this.f186110f.length) {
            boolean z16 = this.f186115n;
            boolean z17 = z16 && this.f186111g == i18;
            if (z16 && (i16 = this.f186111g) != 0 && i16 == i18) {
                this.f186119r.setColor(this.f186121t);
            } else {
                this.f186119r.setColor(this.f186120s);
            }
            float f26 = this.f186112h;
            b(canvas, measuredWidth / 2, f26 + (i18 * f26 * this.f186108d), this.f186119r, i18, z17);
            i18++;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            this.f186115n = true;
            float y16 = motionEvent.getY();
            this.f186114m = y16;
            if (y16 < 0.0f) {
                this.f186114m = 0.0f;
            }
            if (this.f186114m > getMeasuredHeight()) {
                this.f186114m = getMeasuredHeight();
            }
            int length = (int) (this.f186114m / (this.f186112h * this.f186108d));
            String[] strArr = this.f186110f;
            if (length >= strArr.length) {
                length = strArr.length - 1;
            }
            this.f186111g = length;
            if (length == -1) {
                d(getResources().getString(R.string.ibx));
            } else {
                d(strArr[length]);
            }
            int iA = this.f186125x - lk.a(getContext(), 120);
            getLocationInWindow(new int[2]);
            float f16 = this.f186112h;
            int i16 = (int) ((((f16 / 2.0f) + ((this.f186111g * f16) * this.f186108d)) - (this.f186124w / 2.0d)) + r4[1]);
            if (motionEvent.getAction() == 0) {
                this.f186116o.showAtLocation(this, 0, iA, i16);
            }
            if (motionEvent.getAction() == 2) {
                d5 d5Var = this.f186116o;
                int i17 = this.f186124w;
                d5Var.update(iA, i16, i17, i17);
            }
            o9 o9Var = this.f186118q;
            if (o9Var != null) {
                int i18 = this.f186111g;
                if (i18 == -1) {
                    o9Var.Q0(a.r(getContext(), R.string.ibx));
                } else {
                    o9Var.Q0(this.f186110f[i18]);
                }
            }
            invalidate();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f186116o.dismiss();
            this.f186115n = false;
        }
        return true;
    }

    public void setOnScrollBarTouchListener(o9 o9Var) {
        this.f186118q = o9Var;
    }
}
