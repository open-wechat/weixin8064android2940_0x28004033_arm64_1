package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawRectActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class j implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 4) {
            return false;
        }
        float fG = zc1.z.g(jSONArray, 0);
        float fG2 = zc1.z.g(jSONArray, 1);
        canvas.drawRect(fG, fG2, fG + zc1.z.g(jSONArray, 2), fG2 + zc1.z.g(jSONArray, 3), iVar.f388312a);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        DrawRectActionArg drawRectActionArg = (DrawRectActionArg) drawActionArg;
        if (drawRectActionArg == null) {
            return false;
        }
        float f16 = drawRectActionArg.f72642e;
        float f17 = drawRectActionArg.f72643f;
        canvas.drawRect(f16, f17, f16 + drawRectActionArg.f72644g, f17 + drawRectActionArg.f72645h, iVar.f388312a);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "strokeRect";
    }
}
