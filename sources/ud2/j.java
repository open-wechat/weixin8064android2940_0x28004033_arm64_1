package ud2;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class j extends a {

    /* renamed from: e */
    public static final h f372288e = new h(null);

    /* renamed from: f */
    public static final u2 f372289f = new u2(10);

    /* renamed from: d */
    public i f372290d;

    static {
        m2.j("FinderLiveFansSpan", "initMemoryTrim", null);
        rh.i.f345935c.c(new g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Drawable drawable) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
        this.f372290d = new i(null, 0, 0, null, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 524287, null);
    }

    @Override // ud2.c2
    public int a() {
        i iVar = this.f372290d;
        return iVar.a() + iVar.f372272o + iVar.f372273p;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        int color = paint.getColor();
        float textSize = paint.getTextSize();
        int i27 = i26 - i18;
        i iVar = this.f372290d;
        float f17 = f16 + iVar.f372272o;
        int i28 = iVar.f372271n;
        float f18 = i18 + (i27 > i28 ? (i27 - i28) / 2 : 0);
        float f19 = i28 + f18;
        if (!(Integer.valueOf(iVar.f372274q) != null) || this.f372290d.f372274q <= 0) {
            paint.setColor(this.f372290d.f372270m);
            canvas.drawRoundRect(new RectF(f17, f18, this.f372290d.a() + f17, f19), 45.0f, 45.0f, paint);
        } else {
            Drawable drawable = a3.f181960a.getResources().getDrawable(this.f372290d.f372274q);
            drawable.setBounds((int) f17, (int) f18, (int) (this.f372290d.a() + f17), (int) f19);
            drawable.draw(canvas);
        }
        i iVar2 = this.f372290d;
        Drawable drawable2 = iVar2.f372264g;
        if (drawable2 != null) {
            int i29 = i18 + ((i27 - iVar2.f372266i) / 2);
            i iVar3 = this.f372290d;
            int i36 = iVar3.f372276s;
            drawable2.setBounds(new Rect(((int) f17) + i36, i29, (int) (iVar3.f372265h + f17 + i36), iVar3.f372266i + i29));
            drawable2.draw(canvas);
        }
        oj.o0(paint, 0.8f);
        paint.setColor(this.f372290d.f372259b);
        paint.setTextSize(this.f372290d.f372260c);
        float f26 = 2;
        float fAbs = (Math.abs(paint.ascent() + paint.descent()) / f26) + (i27 / 2);
        String str = this.f372290d.f372258a;
        float fMeasureText = paint.measureText(str, 0, str.length());
        i iVar4 = this.f372290d;
        float f27 = iVar4.f372265h;
        canvas.drawText(iVar4.f372258a, (f27 > fMeasureText ? (f27 - fMeasureText) / f26 : 0.0f) + f17, fAbs, paint);
        oj.q0(paint);
        oj.o0(paint, 0.8f);
        paint.setColor(this.f372290d.f372262e);
        paint.setTextSize(this.f372290d.f372263f);
        int i37 = this.f372290d.f372271n;
        int i38 = i27 > i37 ? (i27 - i37) / 2 : 0;
        float fAbs2 = Math.abs(paint.ascent() + paint.descent()) / f26;
        i iVar5 = this.f372290d;
        float f28 = fAbs2 + (iVar5.f372271n / 2) + i38;
        float f29 = iVar5.f372265h + iVar5.f372276s + iVar5.f372275r;
        kotlin.jvm.internal.o.f(paint.getFontMetrics(), "getFontMetrics(...)");
        canvas.drawText(this.f372290d.f372261d, f29 + f17, f28, paint);
        oj.q0(paint);
        Drawable drawable3 = this.f372290d.f372267j;
        if (drawable3 != null) {
            paint.setTextSize(r6.f372263f);
            String str2 = this.f372290d.f372261d;
            float fMeasureText2 = paint.measureText(str2, 0, str2.length());
            float f36 = (((((f17 + r9.f372265h) + r9.f372276s) + r9.f372275r) + 1) + fMeasureText2) - (r9.f372268k / 2);
            int i39 = i18 + ((i27 - this.f372290d.f372269l) / 2);
            drawable3.setBounds(new Rect((int) f36, i39, (int) (f36 + r10.f372268k), this.f372290d.f372269l + i39));
            drawable3.draw(canvas);
        }
        paint.setColor(color);
        paint.setTextSize(textSize);
    }
}
