package com.tencent.mm.ui.widget.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;

/* loaded from: classes12.dex */
public class MMProgressWheel extends View {
    public boolean A;

    /* renamed from: d */
    public int f198950d;

    /* renamed from: e */
    public int f198951e;

    /* renamed from: f */
    public int f198952f;

    /* renamed from: g */
    public boolean f198953g;

    /* renamed from: h */
    public double f198954h;

    /* renamed from: i */
    public double f198955i;

    /* renamed from: m */
    public float f198956m;

    /* renamed from: n */
    public boolean f198957n;

    /* renamed from: o */
    public long f198958o;

    /* renamed from: p */
    public int f198959p;

    /* renamed from: q */
    public int f198960q;

    /* renamed from: r */
    public final Paint f198961r;

    /* renamed from: s */
    public final Paint f198962s;

    /* renamed from: t */
    public RectF f198963t;

    /* renamed from: u */
    public float f198964u;

    /* renamed from: v */
    public long f198965v;

    /* renamed from: w */
    public boolean f198966w;

    /* renamed from: x */
    public float f198967x;

    /* renamed from: y */
    public float f198968y;

    /* renamed from: z */
    public boolean f198969z;

    public static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new c();

        /* renamed from: d */
        public float f198970d;

        /* renamed from: e */
        public float f198971e;

        /* renamed from: f */
        public boolean f198972f;

        /* renamed from: g */
        public float f198973g;

        /* renamed from: h */
        public int f198974h;

        /* renamed from: i */
        public int f198975i;

        /* renamed from: m */
        public int f198976m;

        /* renamed from: n */
        public int f198977n;

        /* renamed from: o */
        public int f198978o;

        /* renamed from: p */
        public boolean f198979p;

        /* renamed from: q */
        public boolean f198980q;

        public WheelSavedState(Parcel parcel, a aVar) {
            super(parcel);
            this.f198970d = parcel.readFloat();
            this.f198971e = parcel.readFloat();
            this.f198972f = parcel.readByte() != 0;
            this.f198973g = parcel.readFloat();
            this.f198974h = parcel.readInt();
            this.f198975i = parcel.readInt();
            this.f198976m = parcel.readInt();
            this.f198977n = parcel.readInt();
            this.f198978o = parcel.readInt();
            this.f198979p = parcel.readByte() != 0;
            this.f198980q = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeFloat(this.f198970d);
            parcel.writeFloat(this.f198971e);
            parcel.writeByte(this.f198972f ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.f198973g);
            parcel.writeInt(this.f198974h);
            parcel.writeInt(this.f198975i);
            parcel.writeInt(this.f198976m);
            parcel.writeInt(this.f198977n);
            parcel.writeInt(this.f198978o);
            parcel.writeByte(this.f198979p ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f198980q ? (byte) 1 : (byte) 0);
        }
    }

    public MMProgressWheel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198950d = 28;
        this.f198951e = 4;
        this.f198952f = 4;
        this.f198953g = false;
        this.f198954h = 0.0d;
        this.f198955i = 460.0d;
        this.f198956m = 0.0f;
        this.f198957n = true;
        this.f198958o = 0L;
        this.f198959p = -1442840576;
        this.f198960q = 16777215;
        this.f198961r = new Paint();
        this.f198962s = new Paint();
        this.f198963t = new RectF();
        this.f198964u = 230.0f;
        this.f198965v = 0L;
        this.f198967x = 0.0f;
        this.f198968y = 0.0f;
        this.f198969z = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352110l);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f198951e = (int) TypedValue.applyDimension(1, this.f198951e, displayMetrics);
        this.f198952f = (int) TypedValue.applyDimension(1, this.f198952f, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.f198950d, displayMetrics);
        this.f198950d = iApplyDimension;
        this.f198950d = (int) typedArrayObtainStyledAttributes.getDimension(3, iApplyDimension);
        this.f198953g = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f198951e = (int) typedArrayObtainStyledAttributes.getDimension(2, this.f198951e);
        this.f198952f = (int) typedArrayObtainStyledAttributes.getDimension(8, this.f198952f);
        this.f198964u = typedArrayObtainStyledAttributes.getFloat(9, this.f198964u / 360.0f) * 360.0f;
        this.f198955i = typedArrayObtainStyledAttributes.getInt(1, (int) this.f198955i);
        this.f198959p = typedArrayObtainStyledAttributes.getColor(0, this.f198959p);
        this.f198960q = typedArrayObtainStyledAttributes.getColor(7, this.f198960q);
        this.f198966w = typedArrayObtainStyledAttributes.getBoolean(5, false);
        if (typedArrayObtainStyledAttributes.getBoolean(6, false)) {
            this.f198965v = SystemClock.uptimeMillis();
            this.f198969z = true;
            invalidate();
        }
        typedArrayObtainStyledAttributes.recycle();
        this.A = Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public final void a() {
        Paint paint = this.f198961r;
        paint.setColor(this.f198959p);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f198951e);
        Paint paint2 = this.f198962s;
        paint2.setColor(this.f198960q);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.f198952f);
    }

    public int getBarColor() {
        return this.f198959p;
    }

    public int getBarWidth() {
        return this.f198951e;
    }

    public int getCircleRadius() {
        return this.f198950d;
    }

    public float getProgress() {
        if (this.f198969z) {
            return -1.0f;
        }
        return this.f198967x / 360.0f;
    }

    public int getRimColor() {
        return this.f198960q;
    }

    public int getRimWidth() {
        return this.f198952f;
    }

    public float getSpinSpeed() {
        return this.f198964u / 360.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f16;
        float f17;
        super.onDraw(canvas);
        canvas.drawArc(this.f198963t, 360.0f, 360.0f, false, this.f198962s);
        if (this.A) {
            boolean z16 = this.f198969z;
            Paint paint = this.f198961r;
            float fPow = 0.0f;
            boolean z17 = true;
            if (z16) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f198965v;
                float f18 = (jUptimeMillis * this.f198964u) / 1000.0f;
                long j16 = this.f198958o;
                if (j16 >= 200) {
                    double d16 = this.f198954h + jUptimeMillis;
                    this.f198954h = d16;
                    double d17 = this.f198955i;
                    if (d16 > d17) {
                        this.f198954h = d16 - d17;
                        this.f198958o = 0L;
                        this.f198957n = !this.f198957n;
                    }
                    float fCos = (((float) Math.cos(((this.f198954h / d17) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
                    if (this.f198957n) {
                        this.f198956m = fCos * 254.0f;
                    } else {
                        float f19 = (1.0f - fCos) * 254.0f;
                        this.f198967x += this.f198956m - f19;
                        this.f198956m = f19;
                    }
                } else {
                    this.f198958o = j16 + jUptimeMillis;
                }
                float f26 = this.f198967x + f18;
                this.f198967x = f26;
                if (f26 > 360.0f) {
                    this.f198967x = f26 - 360.0f;
                }
                this.f198965v = SystemClock.uptimeMillis();
                float f27 = this.f198967x - 90.0f;
                float f28 = this.f198956m + 16.0f;
                if (isInEditMode()) {
                    f16 = 135.0f;
                    f17 = 0.0f;
                } else {
                    f16 = f28;
                    f17 = f27;
                }
                canvas.drawArc(this.f198963t, f17, f16, false, paint);
            } else {
                if (this.f198967x != this.f198968y) {
                    this.f198967x = Math.min(this.f198967x + (((SystemClock.uptimeMillis() - this.f198965v) / 1000.0f) * this.f198964u), this.f198968y);
                    this.f198965v = SystemClock.uptimeMillis();
                } else {
                    z17 = false;
                }
                float fPow2 = this.f198967x;
                if (!this.f198966w) {
                    fPow = ((float) (1.0d - Math.pow(1.0f - (fPow2 / 360.0f), 4.0f))) * 360.0f;
                    fPow2 = ((float) (1.0d - Math.pow(1.0f - (this.f198967x / 360.0f), 2.0f))) * 360.0f;
                }
                canvas.drawArc(this.f198963t, fPow - 90.0f, isInEditMode() ? 360.0f : fPow2, false, paint);
            }
            if (z17) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int paddingLeft = this.f198950d + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f198950d + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i17);
        if (mode == 1073741824) {
            paddingLeft = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingLeft = Math.min(paddingLeft, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingTop = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingTop = Math.min(paddingTop, size2);
        }
        setMeasuredDimension(paddingLeft, paddingTop);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WheelSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        WheelSavedState wheelSavedState = (WheelSavedState) parcelable;
        super.onRestoreInstanceState(wheelSavedState.getSuperState());
        this.f198967x = wheelSavedState.f198970d;
        this.f198968y = wheelSavedState.f198971e;
        this.f198969z = wheelSavedState.f198972f;
        this.f198964u = wheelSavedState.f198973g;
        this.f198951e = wheelSavedState.f198974h;
        this.f198959p = wheelSavedState.f198975i;
        this.f198952f = wheelSavedState.f198976m;
        this.f198960q = wheelSavedState.f198977n;
        this.f198950d = wheelSavedState.f198978o;
        this.f198966w = wheelSavedState.f198979p;
        this.f198953g = wheelSavedState.f198980q;
        this.f198965v = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.f198970d = this.f198967x;
        wheelSavedState.f198971e = this.f198968y;
        wheelSavedState.f198972f = this.f198969z;
        wheelSavedState.f198973g = this.f198964u;
        wheelSavedState.f198974h = this.f198951e;
        wheelSavedState.f198975i = this.f198959p;
        wheelSavedState.f198976m = this.f198952f;
        wheelSavedState.f198977n = this.f198960q;
        wheelSavedState.f198978o = this.f198950d;
        wheelSavedState.f198979p = this.f198966w;
        wheelSavedState.f198980q = this.f198953g;
        return wheelSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (this.f198953g) {
            int i26 = this.f198951e;
            this.f198963t = new RectF(paddingLeft + i26, paddingTop + i26, (i16 - paddingRight) - i26, (i17 - paddingBottom) - i26);
        } else {
            int i27 = (i16 - paddingLeft) - paddingRight;
            int iMin = Math.min(Math.min(i27, (i17 - paddingBottom) - paddingTop), (this.f198950d * 2) - (this.f198951e * 2));
            int i28 = ((i27 - iMin) / 2) + paddingLeft;
            int i29 = ((((i17 - paddingTop) - paddingBottom) - iMin) / 2) + paddingTop;
            int i36 = this.f198951e;
            this.f198963t = new RectF(i28 + i36, i29 + i36, (i28 + iMin) - i36, (i29 + iMin) - i36);
        }
        a();
        invalidate();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i16) {
        super.onVisibilityChanged(view, i16);
        if (i16 == 0) {
            this.f198965v = SystemClock.uptimeMillis();
        }
    }

    public void setBarColor(int i16) {
        this.f198959p = i16;
        a();
        if (this.f198969z) {
            return;
        }
        invalidate();
    }

    public void setBarWidth(int i16) {
        this.f198951e = i16;
        if (this.f198969z) {
            return;
        }
        invalidate();
    }

    public void setCallback(b bVar) {
    }

    public void setCircleRadius(int i16) {
        this.f198950d = i16;
        if (this.f198969z) {
            return;
        }
        invalidate();
    }

    public void setInstantProgress(float f16) {
        if (this.f198969z) {
            this.f198967x = 0.0f;
            this.f198969z = false;
        }
        if (f16 > 1.0f) {
            f16 -= 1.0f;
        } else if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        if (Math.abs(f16 - this.f198968y) <= 0.0f) {
            return;
        }
        float fMin = Math.min(f16 * 360.0f, 360.0f);
        this.f198968y = fMin;
        this.f198967x = fMin;
        this.f198965v = SystemClock.uptimeMillis();
        invalidate();
    }

    public void setLinearProgress(boolean z16) {
        this.f198966w = z16;
        if (this.f198969z) {
            return;
        }
        invalidate();
    }

    public void setProgress(float f16) {
        if (this.f198969z) {
            this.f198967x = 0.0f;
            this.f198969z = false;
        }
        if (f16 > 1.0f) {
            f16 -= 1.0f;
        } else if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        if (Math.abs(f16 - this.f198968y) <= 0.0f) {
            return;
        }
        if (this.f198967x == this.f198968y) {
            this.f198965v = SystemClock.uptimeMillis();
        }
        this.f198968y = Math.min(f16 * 360.0f, 360.0f);
        invalidate();
    }

    public void setRimColor(int i16) {
        this.f198960q = i16;
        a();
        if (this.f198969z) {
            return;
        }
        invalidate();
    }

    public void setRimWidth(int i16) {
        this.f198952f = i16;
        if (this.f198969z) {
            return;
        }
        invalidate();
    }

    public void setSpinSpeed(float f16) {
        this.f198964u = f16 * 360.0f;
    }
}
