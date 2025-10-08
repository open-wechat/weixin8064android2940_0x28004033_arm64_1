package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\b \u0010!J\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FadeNeatTextView;", "Lcom/tencent/mm/ui/widget/MMNeat7extView;", "", "getFadeWidth", ExifInterface.LONGITUDE_WEST, "F", "getDrawSize", "()F", "setDrawSize", "(F)V", "drawSize", "", "p0", "I", "getLimitLine", "()I", "setLimitLine", "(I)V", "limitLine", "", "value", "x0", "Z", "getEnableFade", "()Z", "setEnableFade", "(Z)V", "enableFade", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FadeNeatTextView extends MMNeat7extView {
    public final Paint V;

    /* renamed from: W, reason: from kotlin metadata */
    public float drawSize;

    /* renamed from: p0, reason: collision with root package name and from kotlin metadata */
    public int limitLine;

    /* renamed from: x0, reason: collision with root package name and from kotlin metadata */
    public boolean enableFade;

    /* renamed from: y0, reason: collision with root package name */
    public final RectF f123072y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FadeNeatTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        Paint paint = new Paint(1);
        this.V = paint;
        this.drawSize = s65.x.a(context, 32.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(new LinearGradient(0.0f, 0.0f, this.drawSize, 0.0f, new int[]{0, com.tencent.mm.sdk.platformtools.a3.a(R.color.aaw)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        this.limitLine = 4;
        this.f123072y0 = new RectF();
    }

    public final float getDrawSize() {
        return this.drawSize;
    }

    public final boolean getEnableFade() {
        return this.enableFade;
    }

    public final float getFadeWidth() {
        return this.f123072y0.width();
    }

    public final int getLimitLine() {
        return this.limitLine;
    }

    @Override // com.tencent.mm.ui.widget.MMNeat7extView, com.tencent.neattextview.textview.view.NeatTextView, android.view.View
    public void onDraw(Canvas canvas) throws Exception {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        StringBuilder sb6 = new StringBuilder("enableFade ");
        sb6.append(this.enableFade);
        sb6.append(" left ");
        RectF rectF = this.f123072y0;
        sb6.append(rectF.left);
        sb6.append(" right ");
        sb6.append(rectF.right);
        sb6.append(" top ");
        sb6.append(rectF.top);
        sb6.append(" bottom ");
        sb6.append(rectF.bottom);
        com.tencent.mm.sdk.platformtools.m2.j("FadeNeatTextView", sb6.toString(), null);
        if (!this.enableFade) {
            super.onDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRect(0.0f, 0.0f, rectF.width(), rectF.height(), this.V);
        canvas.restore();
        canvas.restoreToCount(iSaveLayer);
    }

    public final void setDrawSize(float f16) {
        this.drawSize = f16;
    }

    public final void setEnableFade(boolean z16) {
        boolean z17 = this.enableFade;
        this.enableFade = z16;
        if (z17 != z16) {
            postInvalidate();
        }
    }

    public final void setLimitLine(int i16) {
        this.limitLine = i16;
    }
}
