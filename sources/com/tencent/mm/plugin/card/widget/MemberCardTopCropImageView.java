package com.tencent.mm.plugin.card.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;

/* loaded from: classes3.dex */
public class MemberCardTopCropImageView extends ImageView {

    /* renamed from: d */
    public int f90092d;

    /* renamed from: e */
    public int f90093e;

    /* renamed from: f */
    public float f90094f;

    /* renamed from: g */
    public float f90095g;

    /* renamed from: h */
    public Path f90096h;

    /* renamed from: i */
    public RectF f90097i;

    public MemberCardTopCropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90092d = -1;
        this.f90093e = -1;
        a();
    }

    public void a() {
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f90092d = a.h(a3.f181960a, R.dimen.qk);
        this.f90093e = a.h(a3.f181960a, R.dimen.hx) * 2;
    }

    public float getShowScale() {
        return this.f90094f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f90097i;
        if (rectF != null && this.f90096h != null) {
            rectF.right = getWidth();
            this.f90097i.bottom = getHeight();
            Path path = this.f90096h;
            RectF rectF2 = this.f90097i;
            float f16 = this.f90095g;
            path.addRoundRect(rectF2, f16, f16, Path.Direction.CW);
            canvas.clipPath(this.f90096h);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i16, int i17, int i18, int i19) {
        if (getDrawable() == null) {
            return super.setFrame(i16, i17, i18, i19);
        }
        Matrix imageMatrix = getImageMatrix();
        int intrinsicWidth = getDrawable().getIntrinsicWidth();
        int intrinsicHeight = getDrawable().getIntrinsicHeight();
        int i26 = getContext().getResources().getDisplayMetrics().widthPixels - this.f90093e;
        int i27 = this.f90092d;
        if (intrinsicWidth * i27 > intrinsicHeight * i26) {
            this.f90094f = i27 / intrinsicHeight;
        } else {
            this.f90094f = i26 / intrinsicWidth;
        }
        float f16 = this.f90094f;
        imageMatrix.setScale(f16, f16);
        setImageMatrix(imageMatrix);
        return super.setFrame(i16, i17, i18, i19);
    }

    public void setRadius(float f16) {
        this.f90095g = f16;
        if (f16 > 0.0f) {
            this.f90096h = new Path();
            this.f90097i = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public MemberCardTopCropImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f90092d = -1;
        this.f90093e = -1;
        a();
    }
}
