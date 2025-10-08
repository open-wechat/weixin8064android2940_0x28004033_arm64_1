package ud2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public class q extends a {

    /* renamed from: e, reason: collision with root package name */
    public static final p f372339e = new p(null);

    /* renamed from: f, reason: collision with root package name */
    public static final u2 f372340f = new u2(10);

    /* renamed from: d, reason: collision with root package name */
    public o f372341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Drawable drawable) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
        this.f372341d = new o(0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, 0, false, null, 0, 0, 0, false, false, 524287, null);
    }

    @Override // ud2.c2
    public int a() {
        return this.f372341d.f372334t;
    }

    public void b(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        float fMeasureText = paint.measureText(this.f372341d.f372324j.toString());
        o oVar = this.f372341d;
        float f17 = oVar.f372315a + f16;
        float f18 = oVar.f372317c + f17 + oVar.f372329o + oVar.f372319e + fMeasureText + oVar.f372318d;
        int i19 = i18 - i16;
        int i26 = oVar.f372322h;
        float f19 = i16 + (i19 > i26 ? (i19 - i26) / 2 : 0);
        float f26 = i26 + f19;
        int i27 = oVar.f372320f;
        if (i27 != 0 || oVar.f372321g == 0) {
            paint.setColor(i27);
            RectF rectF = new RectF(f17, f19, f18, f26);
            int i28 = this.f372341d.f372323i;
            canvas.drawRoundRect(rectF, i28, i28, paint);
            return;
        }
        try {
            Drawable drawable = a3.f181960a.getResources().getDrawable(this.f372341d.f372321g, null);
            drawable.setBounds(new Rect((int) f17, (int) f19, (int) f18, (int) f26));
            drawable.draw(canvas);
        } catch (Throwable th6) {
            m2.n("FinderLiveLevelImageSpan", th6, "invalid bgDrawableId:" + this.f372341d.f372321g, new Object[0]);
        }
    }

    public void c(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
    }

    public final void d(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        oh5.f0 f0Var;
        o oVar = this.f372341d;
        Drawable drawable = oVar.f372328n;
        if (drawable != null) {
            if (oVar.f372333s) {
                drawable.setColorFilter(new PorterDuffColorFilter(this.f372341d.f372331q, PorterDuff.Mode.SRC_ATOP));
            } else {
                drawable.clearColorFilter();
            }
            float f17 = f16 + r7.f372315a + r7.f372317c;
            int i19 = i18 - i16;
            int i26 = this.f372341d.f372330p;
            int i27 = (i19 - i26) / 2;
            drawable.setBounds(new Rect((int) f17, i27, (int) (r7.f372329o + f17), i26 + i27));
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            drawable.draw(canvas);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("FinderLiveLevelImageSpan", "drawLeftIcon bitmap is empty!", null);
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        try {
            int color = paint.getColor();
            float textSize = paint.getTextSize();
            Typeface typeface = paint.getTypeface();
            paint.setTextSize(this.f372341d.f372326l);
            if (this.f372341d.f372332r) {
                b(canvas, f16, i18, i19, i26, paint);
            }
            d(canvas, f16, i18, i19, i26, paint);
            e(canvas, f16, i18, i19, i26, paint);
            c(canvas, f16, i18, i19, i26, paint);
            paint.setColor(color);
            paint.setTextSize(textSize);
            paint.setTypeface(typeface);
        } catch (Exception e16) {
            ah0.z.a(np2.b.f313277b, "liveInvalidBadgeTag", false, null, null, false, false, null, 124, null);
            j42.c.a(e16, "FinderLiveLevelImageSpan.draw");
        }
    }

    public final void e(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        if (this.f372341d.f372324j.length() == 0) {
            m2.e("FinderLiveLevelImageSpan", "drawRightText text is empty!", null);
            return;
        }
        oj.o0(paint, 0.8f);
        paint.setColor(this.f372341d.f372325k);
        canvas.drawText(this.f372341d.f372324j.toString(), f16 + r5.f372315a + r5.f372317c + r5.f372329o + r5.f372319e, (Math.abs(paint.ascent() + paint.descent()) / 2) + ((i18 - i16) / 2), paint);
        oj.q0(paint);
    }
}
