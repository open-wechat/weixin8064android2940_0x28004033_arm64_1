package dr3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes10.dex */
public final class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final String f215672a;

    /* renamed from: b, reason: collision with root package name */
    public final float f215673b;

    /* renamed from: c, reason: collision with root package name */
    public final float f215674c;

    /* renamed from: d, reason: collision with root package name */
    public final int f215675d;

    /* renamed from: e, reason: collision with root package name */
    public final TextPaint f215676e;

    /* renamed from: f, reason: collision with root package name */
    public final g f215677f;

    public b(String text, int i16, int i17, float f16, float f17, int i18, int i19, i iVar) {
        f17 = (i19 & 16) != 0 ? 0.0f : f17;
        i18 = (i19 & 32) != 0 ? 10 : i18;
        o.g(text, "text");
        this.f215672a = text;
        this.f215673b = f16;
        this.f215674c = f17;
        this.f215675d = i18;
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(i16 * 1.0f);
        textPaint.setColor(i17);
        textPaint.setAntiAlias(true);
        this.f215676e = textPaint;
        this.f215677f = h.a(new a(this));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("draw", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        o.g(canvas, "canvas");
        int i16 = this.f215675d;
        if (i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
            return;
        }
        float fWidth = getBounds().width();
        float fHypot = (float) Math.hypot(fWidth * 1.0d, getBounds().height() * 1.0d);
        SnsMethodCalculate.markStartTimeMs("getTextBound", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        g gVar = this.f215677f;
        Rect rect = (Rect) ((n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getTextBound", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        float fWidth2 = rect.width();
        canvas.save();
        canvas.rotate(this.f215673b);
        float f16 = fHypot / i16;
        int i17 = 0;
        float fHeight = f16;
        while (fHeight <= fHypot) {
            float f17 = -fWidth;
            int i18 = i17 + 1;
            float f18 = (i17 % 2) * fWidth2;
            while (true) {
                f17 += f18;
                if (f17 < fWidth) {
                    canvas.drawText(this.f215672a, f17, fHeight, this.f215676e);
                    f18 = (2 * fWidth2) + this.f215674c;
                }
            }
            SnsMethodCalculate.markStartTimeMs("getTextBound", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
            Rect rect2 = (Rect) ((n) gVar).getValue();
            SnsMethodCalculate.markEndTimeMs("getTextBound", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
            fHeight += rect2.height() + f16;
            i17 = i18;
        }
        canvas.restore();
        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        SnsMethodCalculate.markStartTimeMs("getOpacity", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        SnsMethodCalculate.markEndTimeMs("getOpacity", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        SnsMethodCalculate.markStartTimeMs("setAlpha", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        SnsMethodCalculate.markEndTimeMs("setAlpha", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        SnsMethodCalculate.markStartTimeMs("setColorFilter", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        SnsMethodCalculate.markEndTimeMs("setColorFilter", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
    }
}
