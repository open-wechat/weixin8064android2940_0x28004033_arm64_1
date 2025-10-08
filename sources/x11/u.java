package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetFontSizeActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class u implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 1) {
            return false;
        }
        float fI = zc1.z.i(jSONArray, 0);
        iVar.f388313b.setTextSize(fI);
        iVar.f388312a.setTextSize(fI);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetFontSizeActionArg setFontSizeActionArg = (SetFontSizeActionArg) drawActionArg;
        if (setFontSizeActionArg == null) {
            return false;
        }
        float f16 = setFontSizeActionArg.f72688e;
        iVar.f388313b.setTextSize(f16);
        iVar.f388312a.setTextSize(f16);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setFontSize";
    }
}
