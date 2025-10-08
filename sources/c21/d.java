package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathBezierCurveToActionArg;
import org.json.JSONArray;
import zc1.z;

/* loaded from: classes12.dex */
public class d implements a {
    @Override // c21.a
    public boolean a(Path path, BasePathActionArg basePathActionArg) {
        PathBezierCurveToActionArg pathBezierCurveToActionArg = (PathBezierCurveToActionArg) basePathActionArg;
        if (pathBezierCurveToActionArg == null) {
            return false;
        }
        path.cubicTo(pathBezierCurveToActionArg.f72725e, pathBezierCurveToActionArg.f72726f, pathBezierCurveToActionArg.f72727g, pathBezierCurveToActionArg.f72728h, pathBezierCurveToActionArg.f72729i, pathBezierCurveToActionArg.f72730m);
        return true;
    }

    @Override // c21.a
    public boolean b(Path path, JSONArray jSONArray) {
        if (jSONArray.length() < 6) {
            return false;
        }
        path.cubicTo(z.g(jSONArray, 0), z.g(jSONArray, 1), z.g(jSONArray, 2), z.g(jSONArray, 3), z.g(jSONArray, 4), z.g(jSONArray, 5));
        return true;
    }

    @Override // c21.a
    public String getMethod() {
        return "bezierCurveTo";
    }
}
