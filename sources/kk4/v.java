package kk4;

import android.os.Bundle;
import com.tencent.mm.autogen.events.GameCommOperationEvent;
import dl.ke;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class v {

    /* renamed from: e */
    public Bundle f291107e;

    /* renamed from: a */
    public long f291103a = 0;

    /* renamed from: b */
    public long f291104b = 0;

    /* renamed from: c */
    public long f291105c = 0;

    /* renamed from: d */
    public long f291106d = 0;

    /* renamed from: f */
    public final u f291108f = new u(this);

    public static void a(Bundle bundle) throws JSONException {
        Set<String> setKeySet;
        if (bundle == null || (setKeySet = bundle.keySet()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : setKeySet) {
                jSONObject.put(str, bundle.get(str));
            }
            GameCommOperationEvent gameCommOperationEvent = new GameCommOperationEvent();
            ke keVar = gameCommOperationEvent.f51703g;
            keVar.f213413a = 4;
            keVar.f213414b = jSONObject.toString();
            gameCommOperationEvent.e();
        } catch (JSONException unused) {
        }
    }

    public void b(Bundle bundle) {
    }
}
