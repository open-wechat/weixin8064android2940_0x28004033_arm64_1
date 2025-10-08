package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.view.HardTouchableLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002R*\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderEdgeTransparentView;", "Lcom/tencent/mm/view/HardTouchableLayout;", "", "width", "Loh5/f0;", "setEdgeWidth", "", "position", "setEdgePosition", "fix", "setHorizontalShaderOffsetFix", "", "value", ExifInterface.LONGITUDE_EAST, "Z", "isEnable", "()Z", "setEnable", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderEdgeTransparentView extends HardTouchableLayout {
    public final int A;
    public int B;
    public int C;
    public float D;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean isEnable;
    public final int[] F;
    public final float[] G;

    /* renamed from: s, reason: collision with root package name */
    public Paint f123215s;

    /* renamed from: t, reason: collision with root package name */
    public int f123216t;

    /* renamed from: u, reason: collision with root package name */
    public int f123217u;

    /* renamed from: v, reason: collision with root package name */
    public int f123218v;

    /* renamed from: w, reason: collision with root package name */
    public float f123219w;

    /* renamed from: x, reason: collision with root package name */
    public final int f123220x;

    /* renamed from: y, reason: collision with root package name */
    public final int f123221y;

    /* renamed from: z, reason: collision with root package name */
    public final int f123222z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderEdgeTransparentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long j16) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(child, "child");
        if (!this.isEnable) {
            return super.drawChild(canvas, child, j16);
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, child, j16);
        int i16 = this.f123216t;
        if (i16 == 0 || (i16 & this.f123220x) != 0) {
            float f16 = this.B;
            float f17 = this.f123219w;
            Paint paint = this.f123215s;
            kotlin.jvm.internal.o.d(paint);
            canvas.drawRect(0.0f, 0.0f, f16, f17, paint);
        }
        int i17 = this.f123216t;
        if (i17 == 0 || (i17 & this.f123221y) != 0) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.B / 2.0f, this.C / 2.0f);
            float f18 = this.B;
            float f19 = this.f123219w;
            Paint paint2 = this.f123215s;
            kotlin.jvm.internal.o.d(paint2);
            canvas.drawRect(0.0f, 0.0f, f18, f19, paint2);
            canvas.restoreToCount(iSave);
        }
        int i18 = (this.C - this.B) / 2;
        int i19 = this.f123216t;
        if (i19 == 0 || (i19 & this.f123222z) != 0) {
            int iSave2 = canvas.save();
            canvas.rotate(90.0f, this.B / 2.0f, this.C / 2.0f);
            float f26 = i18;
            canvas.translate(0.0f, this.D + f26);
            float f27 = this.f123219w;
            Paint paint3 = this.f123215s;
            kotlin.jvm.internal.o.d(paint3);
            canvas.drawRect(0 - f26, 0.0f, this.B + f26, f27, paint3);
            canvas.restoreToCount(iSave2);
        }
        int i26 = this.f123216t;
        if (i26 == 0 || (i26 & this.A) != 0) {
            int iSave3 = canvas.save();
            canvas.rotate(270.0f, this.B / 2.0f, this.C / 2.0f);
            float f28 = i18;
            canvas.translate(0.0f, this.D + f28);
            float f29 = this.f123219w;
            Paint paint4 = this.f123215s;
            kotlin.jvm.internal.o.d(paint4);
            canvas.drawRect(0 - f28, 0.0f, this.B + f28, f29, paint4);
            canvas.restoreToCount(iSave3);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        Paint paint = this.f123215s;
        if (paint != null) {
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f123219w, this.F, this.G, Shader.TileMode.CLAMP));
        }
        this.B = getWidth();
        this.C = getHeight();
    }

    public final void setEdgePosition(int i16) {
        this.f123216t = i16;
    }

    public final void setEdgeWidth(float f16) {
        this.f123219w = f16;
        Paint paint = this.f123215s;
        if (paint != null) {
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f123219w, this.F, this.G, Shader.TileMode.CLAMP));
        }
        postInvalidate();
    }

    public final void setEnable(boolean z16) {
        this.isEnable = z16;
        postInvalidate();
    }

    public final void setHorizontalShaderOffsetFix(float f16) {
        this.D = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderEdgeTransparentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123220x = 1;
        this.f123221y = 1 << 1;
        this.f123222z = 1 << 2;
        this.A = 1 << 3;
        Paint paint = new Paint(1);
        this.f123215s = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f123215s;
        kotlin.jvm.internal.o.d(paint2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12.q2.f225564b);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f123216t = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f123217u = typedArrayObtainStyledAttributes.getColor(3, Color.parseColor("#d9d9d9"));
        this.f123218v = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.f123219w = typedArrayObtainStyledAttributes.getDimension(1, is4.a.a(context, 20.0f));
        typedArrayObtainStyledAttributes.recycle();
        this.F = new int[]{this.f123217u, this.f123218v};
        this.G = new float[]{0.3f, 1.0f};
    }
}
