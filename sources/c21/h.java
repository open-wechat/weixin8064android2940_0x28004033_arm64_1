package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathLineToActionArg;
import org.json.JSONArray;
import zc1.z;

/* loaded from: classes8.dex */
public class h implements a {
    @Override // c21.a
    public boolean a(Path path, BasePathActionArg basePathActionArg) {
        PathLineToActionArg pathLineToActionArg = (PathLineToActionArg) basePathActionArg;
        if (pathLineToActionArg == null) {
            return false;
        }
        path.lineTo(pathLineToActionArg.f72731e, pathLineToActionArg.f72732f);
        return true;
    }

    @Override // c21.a
    public boolean b(Path path, JSONArray jSONArray) {
        if (jSONArray.length() < 2) {
            return false;
        }
        path.lineTo(z.g(jSONArray, 0), z.g(jSONArray, 1));
        return true;
    }

    @Override // c21.a
    public String getMethod() {
        return "lineTo";
    }
}
