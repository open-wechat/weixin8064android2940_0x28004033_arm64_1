package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathActionArgWrapper;
import org.json.JSONArray;

/* loaded from: classes12.dex */
public class i implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        canvas.drawPath(c21.e.f19094a.c(jSONArray), iVar.f388312a);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        canvas.drawPath(c21.e.f19094a.b((PathActionArgWrapper) drawActionArg), iVar.f388312a);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "strokePath";
    }
}
