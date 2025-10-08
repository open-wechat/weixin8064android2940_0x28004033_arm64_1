package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SeMiterLimitActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class e0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 1) {
            return false;
        }
        float fOptDouble = (float) jSONArray.optDouble(0);
        iVar.f388313b.setStrokeMiter(fOptDouble);
        iVar.f388312a.setStrokeMiter(fOptDouble);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SeMiterLimitActionArg seMiterLimitActionArg = (SeMiterLimitActionArg) drawActionArg;
        if (seMiterLimitActionArg == null) {
            return false;
        }
        float f16 = seMiterLimitActionArg.f72683e;
        iVar.f388313b.setStrokeMiter(f16);
        iVar.f388312a.setStrokeMiter(f16);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setMiterLimit";
    }
}
