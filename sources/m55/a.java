package m55;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.style.ReplacementSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a extends ReplacementSpan {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f302737d;

    public a(boolean z16) {
        this.f302737d = z16;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        int i27;
        Paint paint2;
        Shader shader;
        o.g(canvas, "canvas");
        o.g(text, "text");
        o.g(paint, "paint");
        float fMeasureText = paint.measureText(text, i16, i16 + 1);
        float fMeasureText2 = paint.measureText(text, i16, i17);
        float f17 = fMeasureText / 2;
        float f18 = fMeasureText2 - f17;
        int color = paint.getColor();
        Shader shader2 = paint.getShader();
        if (this.f302737d) {
            float f19 = f16 - f17;
            float f26 = f18 + f16;
            LinearGradient linearGradient = new LinearGradient(f19, 0.0f, f26, 0.0f, new int[]{a3.a(R.color.BW_0_Alpha_0_1), a3.a(R.color.f35704ji)}, new float[]{0.25f, 1.0f}, Shader.TileMode.CLAMP);
            paint.setAlpha(255);
            paint.setShader(linearGradient);
            canvas.save();
            canvas.clipRect(f16, i18, f26, i26);
            canvas.drawText(text, i16, i17, f19, i19, paint);
            canvas.restore();
            i27 = color;
            paint2 = paint;
            shader = shader2;
        } else {
            i27 = color;
            LinearGradient linearGradient2 = new LinearGradient(f16, 0.0f, f16 + f18, 0.0f, new int[]{a3.a(R.color.f35704ji), a3.a(R.color.BW_0_Alpha_0_1)}, new float[]{0.0f, 0.75f}, Shader.TileMode.CLAMP);
            paint.setAlpha(255);
            paint.setShader(linearGradient2);
            canvas.save();
            canvas.clipRect(f16, i18, (f16 + fMeasureText2) - f17, i26);
            paint2 = paint;
            canvas.drawText(text, i16, i17, f16, i19, paint);
            canvas.restore();
            shader = shader2;
        }
        paint2.setShader(shader);
        paint2.setColor(i27);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        o.g(paint, "paint");
        o.g(text, "text");
        return (int) (paint.measureText(text, i16, i17) - (paint.measureText(text, i16, i16 + 1) / 2));
    }
}
