package nv2;

import android.os.Bundle;
import com.tencent.mm.autogen.events.GameCommOperationEvent;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import dl.ke;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

@ve0.a
/* loaded from: classes.dex */
public class f implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) throws JSONException {
        Set<String> setKeySet;
        Bundle bundle = (Bundle) obj;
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
}
