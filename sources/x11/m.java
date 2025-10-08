package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.FillRectActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class m implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 4) {
            return false;
        }
        float fG = zc1.z.g(jSONArray, 0);
        float fG2 = zc1.z.g(jSONArray, 1);
        canvas.drawRect(fG, fG2, fG + zc1.z.g(jSONArray, 2), fG2 + zc1.z.g(jSONArray, 3), iVar.f388313b);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        FillRectActionArg fillRectActionArg = (FillRectActionArg) drawActionArg;
        if (fillRectActionArg == null) {
            return false;
        }
        float f16 = fillRectActionArg.f72650e;
        float f17 = fillRectActionArg.f72651f;
        canvas.drawRect(f16, f17, f16 + fillRectActionArg.f72652g, f17 + fillRectActionArg.f72653h, iVar.f388313b);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "fillRect";
    }
}
