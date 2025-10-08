package x11;

import android.graphics.Canvas;
import android.graphics.RectF;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawArcActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class e implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 5) {
            return false;
        }
        c(iVar, canvas, zc1.z.g(jSONArray, 0), zc1.z.g(jSONArray, 1), zc1.z.g(jSONArray, 2), (float) jSONArray.optDouble(3), (float) jSONArray.optDouble(4));
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        DrawArcActionArg drawArcActionArg = (DrawArcActionArg) drawActionArg;
        if (drawArcActionArg == null) {
            return false;
        }
        c(iVar, canvas, drawArcActionArg.f72627e, drawArcActionArg.f72628f, drawArcActionArg.f72629g, drawArcActionArg.f72630h, drawArcActionArg.f72631i);
        return true;
    }

    public final boolean c(w11.i iVar, Canvas canvas, float f16, float f17, float f18, float f19, float f26) {
        canvas.drawArc(new RectF(f16 - f18, f17 - f18, f16 + f18, f17 + f18), (float) ((f19 / 3.141592653589793d) * 180.0d), (float) ((f26 / 3.141592653589793d) * 180.0d), true, iVar.f388312a);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "arc";
    }
}
