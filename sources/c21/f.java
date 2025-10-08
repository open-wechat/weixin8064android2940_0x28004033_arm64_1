package c21;

import android.graphics.Path;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathActionArgWrapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final Map f19095a = new HashMap();

    public f() {
        a(new i());
        a(new g());
        a(new h());
        a(new j());
        a(new d());
        a(new b());
        a(new c());
        a(new k());
    }

    public final void a(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f19095a.put(aVar.getMethod(), aVar);
    }

    public Path b(PathActionArgWrapper pathActionArgWrapper) {
        Path path = new Path();
        List<BasePathActionArg> list = pathActionArgWrapper.f72724e;
        if (list != null && list.size() != 0) {
            for (BasePathActionArg basePathActionArg : list) {
                if (basePathActionArg != null) {
                    a aVar = (a) ((HashMap) this.f19095a).get(basePathActionArg.f72619d);
                    if (aVar != null) {
                        aVar.a(path, basePathActionArg);
                    }
                }
            }
        }
        return path;
    }

    public Path c(JSONArray jSONArray) {
        Path path = new Path();
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(oa.b.METHOD);
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("data");
                    a aVar = (a) ((HashMap) this.f19095a).get(strOptString);
                    if (aVar != null) {
                        aVar.b(path, jSONArrayOptJSONArray);
                    }
                }
            }
        }
        return path;
    }
}
