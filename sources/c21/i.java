package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathMoveToActionArg;
import org.json.JSONArray;
import zc1.z;

/* loaded from: classes8.dex */
public class i implements a {
    @Override // c21.a
    public boolean a(Path path, BasePathActionArg basePathActionArg) {
        PathMoveToActionArg pathMoveToActionArg = (PathMoveToActionArg) basePathActionArg;
        if (pathMoveToActionArg == null) {
            return false;
        }
        path.moveTo(pathMoveToActionArg.f72733e, pathMoveToActionArg.f72734f);
        return true;
    }

    @Override // c21.a
    public boolean b(Path path, JSONArray jSONArray) {
        if (jSONArray.length() < 2) {
            return false;
        }
        path.moveTo(z.g(jSONArray, 0), z.g(jSONArray, 1));
        return true;
    }

    @Override // c21.a
    public String getMethod() {
        return "moveTo";
    }
}
