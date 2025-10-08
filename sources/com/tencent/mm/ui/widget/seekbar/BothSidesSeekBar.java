package com.tencent.mm.ui.widget.seekbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.tencent.mm.ui.lk;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/ui/widget/seekbar/BothSidesSeekBar;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "", "g", "Z", "isBothSidesMode", "()Z", "setBothSidesMode", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BothSidesSeekBar extends AppCompatSeekBar {

    /* renamed from: e, reason: collision with root package name */
    public int f199036e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f199037f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean isBothSidesMode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BothSidesSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(int i16) {
        this.f199036e = i16;
        this.f199037f.setStrokeWidth(i16);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        this.f199037f.setColor(1308622847);
        this.f199037f.setShader(null);
        canvas.drawLine(getThumbOffset() + 0.0f, getHeight() / 2.0f, getWidth() - getThumbOffset(), getHeight() / 2.0f, this.f199037f);
        if (this.isBothSidesMode) {
            int max = getMax() / 2;
            if (getProgress() > max) {
                float thumbOffset = getThumbOffset() + (getWidth() / 2.0f);
                float height = getHeight() / 2.0f;
                float thumbOffset2 = getThumbOffset() + (getWidth() / 2.0f) + (((getWidth() - (getThumbOffset() * 2)) / getMax()) * (getProgress() - max));
                float height2 = getHeight() / 2.0f;
                Paint paint = this.f199037f;
                paint.reset();
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(this.f199036e);
                this.f199037f.setShader(new LinearGradient(thumbOffset, height, thumbOffset2, height2, new int[]{Color.parseColor("#63E7A0"), Color.parseColor("#2AAE67")}, (float[]) null, Shader.TileMode.CLAMP));
                canvas.drawLine(thumbOffset, height, thumbOffset2, height2, this.f199037f);
            }
            if (getProgress() < max) {
                float width = ((getWidth() / 2.0f) - (((getWidth() - (getThumbOffset() * 2)) / getMax()) * (max - getProgress()))) - getThumbOffset();
                float height3 = getHeight() / 2.0f;
                float width2 = getWidth() / 2.0f;
                float height4 = getHeight() / 2.0f;
                Paint paint2 = this.f199037f;
                paint2.reset();
                paint2.setStrokeCap(Paint.Cap.ROUND);
                paint2.setStrokeWidth(this.f199036e);
                this.f199037f.setShader(new LinearGradient(width, height3, width2, height4, new int[]{Color.parseColor("#63E7A0"), Color.parseColor("#2AAE67")}, (float[]) null, Shader.TileMode.CLAMP));
                canvas.drawLine(width, height3, width2, height4, this.f199037f);
            }
        } else {
            float thumbOffset3 = getThumbOffset() + 0.0f;
            float height5 = getHeight() / 2.0f;
            float thumbOffset4 = getThumbOffset() + ((getWidth() - (getThumbOffset() * 2)) * (getProgress() / getMax()));
            float height6 = getHeight() / 2.0f;
            Paint paint3 = this.f199037f;
            paint3.reset();
            paint3.setStrokeCap(Paint.Cap.ROUND);
            paint3.setStrokeWidth(this.f199036e);
            this.f199037f.setShader(new LinearGradient(thumbOffset3, height5, thumbOffset4, height6, new int[]{Color.parseColor("#63E7A0"), Color.parseColor("#2AAE67")}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawLine(thumbOffset3, height5, thumbOffset4, height6, this.f199037f);
        }
        super.onDraw(canvas);
    }

    public final void setBothSidesMode(boolean z16) {
        this.isBothSidesMode = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BothSidesSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f199036e = lk.a(getContext(), 4);
        Paint paint = new Paint();
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(this.f199036e);
        this.f199037f = paint;
    }
}
