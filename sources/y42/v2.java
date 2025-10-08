package y42;

import com.tencent.mm.protocal.protobuf.NativeInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class v2 extends x0 {
    @Override // y42.k
    public JSONObject o(l0 infoEx) throws JSONException {
        String necessary_params;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        JSONObject jSONObject = new JSONObject();
        try {
            NativeInfo native_info = infoEx.f429607a.getNative_info();
            if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
                necessary_params = "";
            }
            JSONObject jSONObject2 = new JSONObject(necessary_params);
            Object string = null;
            try {
                boolean z16 = true;
                if (!jSONObject2.has("topic_id")) {
                    z16 = false;
                }
                if (z16) {
                    string = jSONObject2.getString("topic_id");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            if (string == null) {
                string = 0L;
            }
            jSONObject.put("music_profile_id", string);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // y42.k
    public String p() {
        return "link_music_profile";
    }
}
