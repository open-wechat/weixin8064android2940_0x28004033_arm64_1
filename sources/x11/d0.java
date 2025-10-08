package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetLineWidthActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class d0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 1) {
            return false;
        }
        float fG = zc1.z.g(jSONArray, 0);
        iVar.f388313b.setStrokeWidth(fG);
        iVar.f388312a.setStrokeWidth(fG);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetLineWidthActionArg setLineWidthActionArg = (SetLineWidthActionArg) drawActionArg;
        if (setLineWidthActionArg == null) {
            return false;
        }
        float f16 = setLineWidthActionArg.f72697e;
        iVar.f388313b.setStrokeWidth(f16);
        iVar.f388312a.setStrokeWidth(f16);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setLineWidth";
    }
}
