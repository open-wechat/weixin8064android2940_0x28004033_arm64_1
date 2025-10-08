package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import com.tencent.mm.R;
import y45.p1;

/* loaded from: classes12.dex */
public class MMPinProgressBtn extends CompoundButton {

    /* renamed from: d */
    public int f197931d;

    /* renamed from: e */
    public int f197932e;

    /* renamed from: f */
    public int f197933f;

    /* renamed from: g */
    public Paint f197934g;

    /* renamed from: h */
    public Paint f197935h;

    /* renamed from: i */
    public final RectF f197936i;

    /* renamed from: m */
    public int f197937m;

    /* renamed from: n */
    public final Runnable f197938n;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: d */
        public int f197939d;

        /* renamed from: e */
        public int f197940e;

        public SavedState(Parcel parcel, p1 p1Var) {
            super(parcel);
            this.f197939d = parcel.readInt();
            this.f197940e = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f197939d);
            parcel.writeInt(this.f197940e);
        }
    }

    public MMPinProgressBtn(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f197936i = new RectF();
        this.f197938n = new p1(this);
        b(context, attributeSet, 0);
    }

    public void a() {
        Runnable runnable = this.f197938n;
        removeCallbacks(runnable);
        post(runnable);
    }

    public final void b(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        this.f197931d = 100;
        this.f197932e = 0;
        Resources resources = getResources();
        int color = resources.getColor(R.color.a15);
        int color2 = resources.getColor(R.color.a16);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = null;
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261588r, i16, 0);
                this.f197931d = typedArrayObtainStyledAttributes.getInteger(2, this.f197931d);
                this.f197932e = typedArrayObtainStyledAttributes.getInteger(4, this.f197932e);
                color = typedArrayObtainStyledAttributes.getColor(0, color);
                color2 = typedArrayObtainStyledAttributes.getColor(5, color2);
                this.f197933f = typedArrayObtainStyledAttributes.getInteger(6, 0);
                this.f197937m = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, resources.getDimensionPixelSize(R.dimen.a7m));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th6) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th6;
            }
        }
        Paint paint = new Paint();
        this.f197934g = paint;
        paint.setColor(color);
        this.f197934g.setStyle(Paint.Style.STROKE);
        this.f197934g.setStrokeWidth(4.0f);
        this.f197934g.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f197935h = paint2;
        paint2.setColor(color2);
        this.f197935h.setAntiAlias(true);
        setClickable(false);
    }

    public int getMax() {
        return this.f197931d;
    }

    public int getProgress() {
        return this.f197932e;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i16 = this.f197937m;
        RectF rectF = this.f197936i;
        rectF.set(2.0f, 2.0f, i16 - 2.0f, i16 - 2.0f);
        rectF.offset((getWidth() - this.f197937m) / 2, (getHeight() - this.f197937m) / 2);
        canvas.drawArc(this.f197936i, 0.0f, 360.0f, true, this.f197934g);
        int i17 = this.f197933f;
        if (i17 == 0) {
            int i18 = this.f197937m;
            rectF.set(8.0f, 8.0f, i18 - 8.0f, i18 - 8.0f);
            rectF.offset((getWidth() - this.f197937m) / 2, (getHeight() - this.f197937m) / 2);
            canvas.drawArc(this.f197936i, -90.0f, ((this.f197932e * 1.0f) / this.f197931d) * 360.0f, true, this.f197935h);
            return;
        }
        if (i17 != 1) {
            return;
        }
        int i19 = this.f197937m;
        rectF.set(2.0f, 2.0f, i19 - 2.0f, i19 - 2.0f);
        rectF.offset((getWidth() - this.f197937m) / 2, (getHeight() - this.f197937m) / 2);
        canvas.drawArc(this.f197936i, 270.0f, (((this.f197932e * 1.0f) / this.f197931d) * 360.0f) - 360.0f, true, this.f197935h);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(View.resolveSize(this.f197937m, i16), View.resolveSize(this.f197937m, i17));
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f197931d = savedState.f197940e;
        this.f197932e = savedState.f197939d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (!isSaveEnabled()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.f197940e = this.f197931d;
        savedState.f197939d = this.f197932e;
        return savedState;
    }

    public void setCircleColor(int i16) throws Resources.NotFoundException {
        this.f197934g.setColor(getResources().getColor(i16));
    }

    public void setInnerPixSize(int i16) {
        this.f197937m = i16;
    }

    public void setMax(int i16) {
        this.f197931d = Math.max(0, i16);
        invalidate();
    }

    public void setProgress(int i16) {
        this.f197932e = Math.max(0, i16);
        this.f197932e = Math.min(i16, this.f197931d);
        invalidate();
    }

    public void setProgressColor(int i16) throws Resources.NotFoundException {
        this.f197935h.setColor(getResources().getColor(i16));
    }

    public void setStyle(int i16) {
        if (i16 == 1 || i16 == 0) {
            this.f197933f = i16;
        }
    }

    public MMPinProgressBtn(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f197936i = new RectF();
        this.f197938n = new p1(this);
        b(context, attributeSet, i16);
    }
}
