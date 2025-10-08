package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import org.json.JSONArray;

/* loaded from: classes12.dex */
public interface a {
    boolean a(Path path, BasePathActionArg basePathActionArg);

    boolean b(Path path, JSONArray jSONArray);

    String getMethod();
}
