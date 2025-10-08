package kk4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("report_data");
        String string2 = bundle.getString("page_key");
        if (x8.K0(string)) {
            return;
        }
        try {
            b0.b(string2, b0.a(new JSONObject(string)));
        } catch (JSONException unused) {
        }
    }
}
