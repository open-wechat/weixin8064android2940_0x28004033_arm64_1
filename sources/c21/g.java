package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class g implements a {
    @Override // c21.a
    public boolean a(Path path, BasePathActionArg basePathActionArg) {
        path.close();
        return true;
    }

    @Override // c21.a
    public boolean b(Path path, JSONArray jSONArray) {
        path.close();
        return true;
    }

    @Override // c21.a
    public String getMethod() {
        return "closePath";
    }
}
