package ud2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import x52.nl;

/* loaded from: classes3.dex */
public final class i1 extends a {

    /* renamed from: f */
    public static final /* synthetic */ int f372279f = 0;

    /* renamed from: d */
    public final oh5.g f372280d;

    /* renamed from: e */
    public h1 f372281e;

    static {
        new f1(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Drawable drawable) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
        this.f372280d = oh5.h.a(g1.f372229d);
        this.f372281e = new h1(null, null, 0, 0, false, 0, 0, false, 0, 0, 0, 0, 0, 0, 0.0f, null, null, 131071, null);
    }

    @Override // ud2.c2
    public int a() {
        return this.f372281e.f372257s;
    }

    public final void b(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        int i19;
        paint.setColor(this.f372281e.f372251m);
        paint.setTextSize(this.f372281e.f372242d);
        if (this.f372281e.f372256r <= 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append((Object) this.f372281e.f372239a);
            sb6.append((Object) this.f372281e.f372240b);
            String string = sb6.toString();
            h1 h1Var = this.f372281e;
            float fMeasureText = h1Var.f372248j + paint.measureText(string, 0, string.length());
            h1 h1Var2 = this.f372281e;
            h1Var.f372256r = (int) (fMeasureText + h1Var2.f372250l + h1Var2.f372249k);
        }
        h1 h1Var3 = this.f372281e;
        float f17 = 2;
        float f18 = h1Var3.f372252n / f17;
        float f19 = (i18 - i16) / f17;
        float f26 = h1Var3.f372244f + f16;
        float f27 = f19 - f18;
        float f28 = f26 + h1Var3.f372256r;
        float f29 = f19 + f18;
        float f36 = h1Var3.f372253o;
        if (f36 > 0.0f) {
            f18 = f36;
        }
        Bitmap bitmap = h1Var3.f372254p;
        if (bitmap != null) {
            if (bitmap != null) {
                canvas.drawBitmap(com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, 200.0f, false, null), (Rect) null, new RectF(f26, f27, f28, f29), (Paint) null);
                return;
            }
            return;
        }
        if (h1Var3.f372255q == null) {
            canvas.drawRoundRect(new RectF(f26, f27, f28, f29), f18, f18, paint);
            return;
        }
        int alpha = paint.getAlpha();
        int[] iArr = this.f372281e.f372255q;
        Integer numP = iArr != null ? ph5.z.P(iArr, 0) : null;
        int[] iArr2 = this.f372281e.f372255q;
        Integer numP2 = iArr2 != null ? ph5.z.P(iArr2, 1) : null;
        paint.setAlpha(255);
        if (numP == null || numP2 == null) {
            i19 = alpha;
        } else {
            paint.setShader(new LinearGradient(f26, f19, f28, f19, numP.intValue(), numP2.intValue(), Shader.TileMode.CLAMP));
            canvas.drawRoundRect(new RectF(f26, f27, f28, f29), f18, f18, paint);
            paint.setShader(null);
            i19 = alpha;
        }
        paint.setAlpha(i19);
    }

    public final void c(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        h1 h1Var = this.f372281e;
        if (h1Var.f372246h) {
            float fMeasureText = paint.measureText(h1Var.f372239a.toString());
            oh5.g gVar = this.f372280d;
            float fIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
            float fIntValue2 = ((Number) ((oh5.n) gVar).getValue()).intValue();
            float f17 = r2.f372244f + f16 + fIntValue;
            float f18 = r2.f372248j + f17 + fMeasureText + r2.f372249k + fIntValue;
            int i19 = (i18 - i16) - ((int) (2 * fIntValue2));
            int i26 = this.f372281e.f372252n;
            float f19 = i16 + (i19 > i26 ? (i19 - i26) / 2 : 0) + fIntValue2;
            Paint paint2 = new Paint();
            paint2.setColor(a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_1));
            paint2.setStrokeWidth(((Number) ((oh5.n) gVar).getValue()).intValue());
            paint2.setStyle(Paint.Style.STROKE);
            canvas.drawRoundRect(new RectF(f17, f19, f18, i26 + f19), a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bk), a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bk), paint2);
        }
    }

    public final void d(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        oj.o0(paint, 0.8f);
        paint.setColor(this.f372281e.f372241c);
        paint.setAlpha(this.f372281e.f372245g);
        paint.setTextSize(this.f372281e.f372242d);
        float f17 = 2;
        float f18 = (i18 - i16) / 2;
        float fAbs = (Math.abs(paint.ascent() + paint.descent()) / f17) + f18;
        h1 h1Var = this.f372281e;
        float f19 = f16 + h1Var.f372244f + h1Var.f372248j;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        kotlin.jvm.internal.o.f(fontMetrics, "getFontMetrics(...)");
        float f26 = fontMetrics.bottom;
        float f27 = (f18 + ((f26 - fontMetrics.top) / f17)) - f26;
        nl nlVar = nl.f420402a;
        if (((Boolean) nl.M5.p()).booleanValue()) {
            canvas.drawText(this.f372281e.f372239a.toString(), f19, f27, paint);
        } else {
            canvas.drawText(this.f372281e.f372239a.toString(), f19, fAbs, paint);
        }
        if (this.f372281e.f372240b.length() > 0) {
            CharSequence charSequence = this.f372281e.f372239a;
            float fMeasureText = f19 + paint.measureText(charSequence, 0, charSequence.length());
            canvas.drawText(this.f372281e.f372240b.toString(), fMeasureText + r5.f372250l, fAbs, paint);
        }
        oj.q0(paint);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        try {
            int color = paint.getColor();
            float textSize = paint.getTextSize();
            Typeface typeface = paint.getTypeface();
            b(canvas, f16, i18, i19, i26, paint);
            d(canvas, f16, i18, i19, i26, paint);
            c(canvas, f16, i18, i19, i26, paint);
            paint.setColor(color);
            paint.setTextSize(textSize);
            paint.setTypeface(typeface);
        } catch (Exception e16) {
            ah0.z.a(np2.b.f313277b, "liveInvalidBadgeTag", false, null, null, false, false, null, 124, null);
            j42.c.a(e16, "FinderLiveTagImageSpan.draw");
        }
    }
}
