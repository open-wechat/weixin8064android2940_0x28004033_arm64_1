package vb1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface q {
    static String b(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String string = new JSONObject(str).getString("appId");
            return ym5.l.r(string, "CARD_") ? ym5.l.s(string, 5) : string;
        } catch (JSONException e16) {
            m2.j("MicroMsg.WAMagicBrushFrameMBJsApiWrapper", "extraAppIdFromPrivateData get exception:%s", e16);
            return null;
        }
    }

    static l23.a0 d(f51.d dVar) {
        try {
            return (l23.a0) new l23.a0().put("errno", dVar.f225937a).put("errMsg", dVar.f225938b);
        } catch (Exception unused) {
            return new l23.a0();
        }
    }
}
