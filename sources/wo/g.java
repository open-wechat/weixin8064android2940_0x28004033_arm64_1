package wo;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class g extends a {

    /* renamed from: b, reason: collision with root package name */
    public static final TextPaint f394065b = new TextPaint();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f394066c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f394067a = new TextPaint();

    @Override // wo.a
    public boolean a(uo.a aVar) {
        return true;
    }

    @Override // wo.a
    public uo.b b(uo.a aVar) {
        vo.i iVarD = vo.d.d();
        float f16 = iVarD.f385252l;
        String strValueOf = String.valueOf(aVar.f374547y);
        TextPaint textPaint = f394065b;
        textPaint.setTextSize(f16);
        float fMeasureText = textPaint.measureText(strValueOf);
        float f17 = iVarD.f385255o;
        float f18 = fMeasureText + f17 + f17;
        float f19 = iVarD.f385252l;
        textPaint.setTextSize(f19);
        HashMap map = (HashMap) f394066c;
        Float fValueOf = (Float) map.get(Float.valueOf(f19));
        if (fValueOf == null) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            fValueOf = Float.valueOf((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading);
            map.put(Float.valueOf(f19), fValueOf);
        }
        float fFloatValue = fValueOf.floatValue() + (iVarD.f385254n * 2.0f);
        aVar.f374544v = fFloatValue;
        aVar.f374543u = f18;
        return new uo.b(f18, fFloatValue);
    }

    @Override // wo.a
    public uo.b c(uo.a aVar, n nVar) {
        return b(aVar);
    }

    @Override // wo.a
    public void d(Canvas canvas, uo.a aVar, vo.d dVar, float f16, float f17) {
        vo.i iVarD = vo.d.d();
        TextPaint textPaint = this.f394067a;
        textPaint.setTextSize(iVarD.f385252l);
        textPaint.setColor(-1);
        canvas.drawText(String.valueOf(aVar.f374547y), f16 + iVarD.f385255o, (f17 + iVarD.f385254n) - textPaint.ascent(), textPaint);
    }

    @Override // wo.a
    public void e(uo.a aVar, vo.d dVar, float f16, float f17, View view) {
    }
}
