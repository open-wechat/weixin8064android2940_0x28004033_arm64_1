package vc;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c extends e {
    public c(long j16, int i16, String str, JSONObject jSONObject, boolean z16) {
        super(b.CALLBACK);
        HashMap map = new HashMap();
        map.put("callbackId", Integer.valueOf(i16));
        map.put("liteCallbackId", Long.valueOf(j16));
        if (!TextUtils.isEmpty(str)) {
            map.put("error", str);
        }
        if (jSONObject != null) {
            map.put("data", jSONObject);
        }
        map.put("keepCallback", Boolean.valueOf(z16));
        this.f380899b = new JSONObject(map);
    }
}
