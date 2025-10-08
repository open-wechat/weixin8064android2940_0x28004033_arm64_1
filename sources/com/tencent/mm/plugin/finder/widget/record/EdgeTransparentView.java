package com.tencent.mm.plugin.finder.widget.record;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import f12.q2;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/widget/record/EdgeTransparentView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class EdgeTransparentView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Paint f128761d;

    /* renamed from: e, reason: collision with root package name */
    public int f128762e;

    /* renamed from: f, reason: collision with root package name */
    public float f128763f;

    /* renamed from: g, reason: collision with root package name */
    public final int f128764g;

    /* renamed from: h, reason: collision with root package name */
    public final int f128765h;

    /* renamed from: i, reason: collision with root package name */
    public final int f128766i;

    /* renamed from: m, reason: collision with root package name */
    public final int f128767m;

    /* renamed from: n, reason: collision with root package name */
    public int f128768n;

    /* renamed from: o, reason: collision with root package name */
    public int f128769o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f128770p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f128771q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EdgeTransparentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long j16) {
        o.g(canvas, "canvas");
        o.g(child, "child");
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, child, j16);
        int i16 = this.f128762e;
        if (i16 == 0 || (i16 & this.f128764g) != 0) {
            float f16 = this.f128768n;
            float f17 = this.f128763f;
            Paint paint = this.f128761d;
            o.d(paint);
            canvas.drawRect(0.0f, 0.0f, f16, f17, paint);
        }
        int i17 = this.f128762e;
        if (i17 == 0 || (i17 & this.f128765h) != 0) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.f128768n / 2.0f, this.f128769o / 2.0f);
            float f18 = this.f128768n;
            float f19 = this.f128763f;
            Paint paint2 = this.f128761d;
            o.d(paint2);
            canvas.drawRect(0.0f, 0.0f, f18, f19, paint2);
            canvas.restoreToCount(iSave);
        }
        int i18 = (this.f128769o - this.f128768n) / 2;
        int i19 = this.f128762e;
        if (i19 == 0 || (i19 & this.f128766i) != 0) {
            int iSave2 = canvas.save();
            canvas.rotate(90.0f, this.f128768n / 2.0f, this.f128769o / 2.0f);
            float f26 = i18;
            canvas.translate(0.0f, f26);
            float f27 = this.f128763f;
            Paint paint3 = this.f128761d;
            o.d(paint3);
            canvas.drawRect(0 - f26, 0.0f, this.f128768n + f26, f27, paint3);
            canvas.restoreToCount(iSave2);
        }
        int i26 = this.f128762e;
        if (i26 == 0 || (i26 & this.f128767m) != 0) {
            int iSave3 = canvas.save();
            canvas.rotate(270.0f, this.f128768n / 2.0f, this.f128769o / 2.0f);
            float f28 = i18;
            canvas.translate(0.0f, f28);
            float f29 = this.f128763f;
            Paint paint4 = this.f128761d;
            o.d(paint4);
            canvas.drawRect(0 - f28, 0.0f, this.f128768n + f28, f29, paint4);
            canvas.restoreToCount(iSave3);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        Paint paint = this.f128761d;
        o.d(paint);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f128763f, this.f128770p, this.f128771q, Shader.TileMode.CLAMP));
        this.f128768n = getWidth();
        this.f128769o = getHeight();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeTransparentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f128764g = 1;
        this.f128765h = 1 << 1;
        this.f128766i = 1 << 2;
        this.f128767m = 1 << 3;
        Paint paint = new Paint(1);
        this.f128761d = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f128761d;
        o.d(paint2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q2.f225564b);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f128762e = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f128763f = typedArrayObtainStyledAttributes.getDimension(1, a.a(context, 20.0f));
        typedArrayObtainStyledAttributes.recycle();
        this.f128770p = new int[]{-1, 0};
        this.f128771q = new float[]{0.0f, 1.0f};
    }
}
