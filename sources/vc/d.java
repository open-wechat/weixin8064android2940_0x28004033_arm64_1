package vc;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d extends e {
    public d(String str, JSONObject jSONObject) {
        super(b.EVENT);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("event name can not be null or empty");
        }
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        HashMap map = new HashMap();
        map.put("event", str);
        map.put("data", jSONObject);
        this.f380899b = new JSONObject(map);
    }
}
