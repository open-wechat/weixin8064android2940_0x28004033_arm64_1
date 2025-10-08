package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.TranslateActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class m0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 2) {
            return false;
        }
        canvas.translate(zc1.z.g(jSONArray, 0), zc1.z.g(jSONArray, 1));
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        TranslateActionArg translateActionArg = (TranslateActionArg) drawActionArg;
        if (translateActionArg == null) {
            return false;
        }
        canvas.translate(translateActionArg.f72716e, translateActionArg.f72717f);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "translate";
    }
}
