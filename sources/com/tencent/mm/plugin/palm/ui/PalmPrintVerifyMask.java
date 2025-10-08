package com.tencent.mm.plugin.palm.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\b\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/palm/ui/PalmPrintVerifyMask;", "Landroid/view/View;", "", "d", "F", "getCircleRadius", "()F", "setCircleRadius", "(F)V", "circleRadius", "e", "getCirclePagWidth", "setCirclePagWidth", "circlePagWidth", "f", "getCircleX", "setCircleX", "circleX", "g", "getCircleY", "setCircleY", "circleY", "h", "getTipsLayoutY", "setTipsLayoutY", "tipsLayoutY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-face_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class PalmPrintVerifyMask extends View {

    /* renamed from: p */
    public static final /* synthetic */ int f144080p = 0;

    /* renamed from: d, reason: from kotlin metadata */
    public float circleRadius;

    /* renamed from: e, reason: from kotlin metadata */
    public float circlePagWidth;

    /* renamed from: f, reason: from kotlin metadata */
    public float circleX;

    /* renamed from: g, reason: from kotlin metadata */
    public float circleY;

    /* renamed from: h, reason: from kotlin metadata */
    public float tipsLayoutY;

    /* renamed from: i */
    public final Paint f144086i;

    /* renamed from: m */
    public final Paint f144087m;

    /* renamed from: n */
    public final Paint f144088n;

    /* renamed from: o */
    public volatile boolean f144089o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PalmPrintVerifyMask(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        Paint paint = new Paint(1);
        this.f144086i = paint;
        Paint paint2 = new Paint(1);
        this.f144087m = paint2;
        Paint paint3 = new Paint(1);
        this.f144088n = paint3;
        setAlpha(0.998f);
        paint.setColor(Color.parseColor("#80000000"));
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setColor(a.d(context, R.color.a9e));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(23.0f);
    }

    public final void a(boolean z16, boolean z17) {
        m2.j("MicroMsg.PalmPrintVerifyMask", "[showRing] isShow:" + z16 + ", isGreen:" + z17, null);
        this.f144089o = z16;
        if (this.f144089o) {
            this.f144088n.setColor(z17 ? a.d(getContext(), R.color.Brand_120) : a.d(getContext(), R.color.Orange_120));
        }
        invalidate();
    }

    public final float getCirclePagWidth() {
        return this.circlePagWidth;
    }

    public final float getCircleRadius() {
        return this.circleRadius;
    }

    public final float getCircleX() {
        return this.circleX;
    }

    public final float getCircleY() {
        return this.circleY;
    }

    public final float getTipsLayoutY() {
        return this.tipsLayoutY;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f144086i);
        this.circleRadius = getHeight() * 0.407f;
        this.circleX = getWidth() * 0.5f;
        float height = getHeight() * 0.54f;
        this.circleY = height;
        canvas.drawCircle(this.circleX, height, this.circleRadius, this.f144087m);
        canvas.restoreToCount(iSaveLayer);
        if (this.f144089o) {
            canvas.drawCircle(this.circleX, this.circleY, this.circleRadius, this.f144088n);
        }
        this.tipsLayoutY = getHeight() * 0.52f;
        this.circlePagWidth = getHeight() * 0.474f * 2;
    }

    public final void setCirclePagWidth(float f16) {
        this.circlePagWidth = f16;
    }

    public final void setCircleRadius(float f16) {
        this.circleRadius = f16;
    }

    public final void setCircleX(float f16) {
        this.circleX = f16;
    }

    public final void setCircleY(float f16) {
        this.circleY = f16;
    }

    public final void setTipsLayoutY(float f16) {
        this.tipsLayoutY = f16;
    }
}
