package gj4;

import android.os.Bundle;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y2 extends a {

    /* renamed from: b */
    public String f247557b;

    /* renamed from: c */
    public String f247558c;

    /* renamed from: d */
    public JSONObject f247559d;

    /* renamed from: e */
    public Bundle f247560e;

    /* renamed from: f */
    public JsapiPermissionWrapper f247561f;

    /* renamed from: g */
    public e f247562g;

    /* renamed from: h */
    public final Map f247563h = new HashMap();

    /* renamed from: i */
    public String f247564i;

    public static Bundle b(Map map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof String[]) {
                bundle.putStringArray(str, (String[]) obj);
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else {
                bundle.putString(str, String.valueOf(obj));
            }
        }
        return bundle;
    }

    public Map c() {
        return this.f247563h;
    }
}
