package x11;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawTextActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class k implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 3) {
            return false;
        }
        c(iVar, canvas, jSONArray.optString(0), zc1.z.g(jSONArray, 1), zc1.z.g(jSONArray, 2), zc1.z.g(jSONArray, 3));
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        DrawTextActionArg drawTextActionArg = (DrawTextActionArg) drawActionArg;
        if (drawTextActionArg == null) {
            return false;
        }
        c(iVar, canvas, drawTextActionArg.f72646e, drawTextActionArg.f72647f, drawTextActionArg.f72648g, drawTextActionArg.f72649h);
        return true;
    }

    public final boolean c(w11.i iVar, Canvas canvas, String str, float f16, float f17, float f18) {
        float fAbs;
        b21.b bVar;
        Paint.FontMetrics fontMetrics = iVar.f388312a.getFontMetrics();
        b21.a aVar = iVar.f388312a.f11233d;
        if (aVar == b21.a.TOP) {
            fAbs = Math.abs(fontMetrics.ascent);
        } else {
            if (aVar != b21.a.MIDDLE) {
                if (aVar == b21.a.BOTTOM) {
                    f17 -= Math.abs(fontMetrics.descent);
                }
                bVar = iVar.f388312a;
                float fMeasureText = bVar.measureText(str);
                if (f18 > 0.0f || f18 >= fMeasureText) {
                    canvas.drawText(str, f16, f17, bVar);
                    return true;
                }
                canvas.save();
                canvas.translate(f16, f17);
                canvas.scale(f18 / fMeasureText, 1.0f);
                canvas.drawText(str, 0.0f, 0.0f, bVar);
                canvas.restore();
                return true;
            }
            float f19 = -fontMetrics.ascent;
            float f26 = fontMetrics.descent;
            fAbs = Math.abs(((f19 + f26) / 2.0f) - f26);
        }
        f17 += fAbs;
        bVar = iVar.f388312a;
        float fMeasureText2 = bVar.measureText(str);
        if (f18 > 0.0f) {
        }
        canvas.drawText(str, f16, f17, bVar);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "strokeText";
    }
}
