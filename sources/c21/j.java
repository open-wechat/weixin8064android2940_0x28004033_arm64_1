package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathQuadraticCurveToActionArg;
import org.json.JSONArray;
import zc1.z;

/* loaded from: classes12.dex */
public class j implements a {
    @Override // c21.a
    public boolean a(Path path, BasePathActionArg basePathActionArg) {
        PathQuadraticCurveToActionArg pathQuadraticCurveToActionArg = (PathQuadraticCurveToActionArg) basePathActionArg;
        if (basePathActionArg == null) {
            return false;
        }
        path.quadTo(pathQuadraticCurveToActionArg.f72735e, pathQuadraticCurveToActionArg.f72736f, pathQuadraticCurveToActionArg.f72737g, pathQuadraticCurveToActionArg.f72738h);
        return true;
    }

    @Override // c21.a
    public boolean b(Path path, JSONArray jSONArray) {
        if (jSONArray.length() < 4) {
            return false;
        }
        path.quadTo(z.g(jSONArray, 0), z.g(jSONArray, 1), z.g(jSONArray, 2), z.g(jSONArray, 3));
        return true;
    }

    @Override // c21.a
    public String getMethod() {
        return "quadraticCurveTo";
    }
}
