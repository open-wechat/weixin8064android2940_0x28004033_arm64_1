package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathRectActionArg;
import org.json.JSONArray;
import zc1.z;

/* loaded from: classes12.dex */
public class k implements a {
    @Override // c21.a
    public boolean a(Path path, BasePathActionArg basePathActionArg) {
        PathRectActionArg pathRectActionArg = (PathRectActionArg) basePathActionArg;
        if (pathRectActionArg == null) {
            return false;
        }
        float f16 = pathRectActionArg.f72739e;
        float f17 = pathRectActionArg.f72740f;
        path.addRect(f16, f17, f16 + pathRectActionArg.f72741g, f17 + pathRectActionArg.f72742h, Path.Direction.CW);
        return true;
    }

    @Override // c21.a
    public boolean b(Path path, JSONArray jSONArray) {
        if (jSONArray.length() < 4) {
            return false;
        }
        float fG = z.g(jSONArray, 0);
        float fG2 = z.g(jSONArray, 1);
        path.addRect(fG, fG2, fG + z.g(jSONArray, 2), fG2 + z.g(jSONArray, 3), Path.Direction.CW);
        return true;
    }

    @Override // c21.a
    public String getMethod() {
        return "rect";
    }
}
