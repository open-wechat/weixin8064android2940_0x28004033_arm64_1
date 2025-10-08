package ta1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import j11.p0;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final List f362812d;

    /* renamed from: e, reason: collision with root package name */
    public final String f362813e;

    public f(List multiSelectMaterials, String materialOrigin) {
        o.g(multiSelectMaterials, "multiSelectMaterials");
        o.g(materialOrigin, "materialOrigin");
        this.f362812d = multiSelectMaterials;
        this.f362813e = materialOrigin;
    }

    @Override // j11.p0
    public String a() throws JSONException {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (h hVar : this.f362812d) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", hVar.f362825a);
                jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, hVar.f362826b);
                jSONObject2.put(ConstantsKinda.INTENT_LITEAPP_PATH, hVar.f362827c);
                jSONObject2.put("size", hVar.f362828d);
                jSONObject2.put("content", hVar.f362829e);
                jSONObject2.put("talker", hVar.f362830f);
                jSONObject2.put("timeStamp", hVar.f362831g);
                jSONObject2.put("messageId", hVar.f362832h);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("multiSelectMaterials", jSONArray);
            jSONObject.put("materialOrigin", this.f362813e);
            string = jSONObject.toString();
        } catch (Exception e16) {
            m2.s("AppBrandOpenMaterialNativeExtraDataForOpenMsg", "toJsonString fail since " + e16, null);
            string = "{}";
        }
        o.d(string);
        return string;
    }

    public final Object b() throws JSONException {
        try {
            JSONArray jSONArray = new JSONArray();
            for (h hVar : this.f362812d) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", hVar.f362825a);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, hVar.f362826b);
                jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, hVar.f362827c);
                jSONObject.put("size", hVar.f362828d);
                jSONObject.put("content", hVar.f362829e);
                jSONObject.put("groupOpenID", hVar.f362833i);
                jSONObject.put("timeStamp", hVar.f362831g);
                jSONObject.put("messageId", hVar.f362832h);
                jSONArray.put(jSONObject);
            }
            jSONArray.toString();
            return jSONArray;
        } catch (Exception e16) {
            m2.s("AppBrandOpenMaterialNativeExtraDataForOpenMsg", "toJsonString fail since " + e16, null);
            return "{}";
        }
    }
}
