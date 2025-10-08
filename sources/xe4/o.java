package xe4;

import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import gl.d4;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rf4.m1;
import wq4.d96;
import wq4.g86;
import wq4.gc0;
import wq4.jh5;
import wq4.z76;

/* loaded from: classes4.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f422922a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public g86 f422923b;

    /* renamed from: c, reason: collision with root package name */
    public g86 f422924c;

    public static o a(JSONObject jSONObject) {
        o oVar = new o();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("extra_labels");
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    oVar.f422922a.add(b(jSONArrayOptJSONArray.getJSONObject(i16)));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
            if (jSONObjectOptJSONObject != null) {
                oVar.f422923b = d(jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
            if (jSONObjectOptJSONObject2 != null) {
                oVar.f422924c = d(jSONObjectOptJSONObject2);
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.NetSceneTenpayPayManager", " PayManageExtraSectionsData dcreateFromJSONObject Exception:%s", e16.getMessage());
        }
        return oVar;
    }

    public static m1 b(JSONObject jSONObject) {
        m1 m1Var = new m1();
        if (jSONObject != null) {
            m1Var.field_is_show = jSONObject.optInt("show_label", 0);
            String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            m1Var.field_pref_title = strOptString;
            m1Var.field_pref_key = strOptString;
            m1Var.field_pref_desc = jSONObject.optString("desc");
            m1Var.field_logo_url = jSONObject.optString("logo_url");
            m1Var.field_jump_type = jSONObject.optInt("jump_type");
            m1Var.field_pref_url = jSONObject.optString("jump_h5_url");
            m1Var.field_tinyapp_username = jSONObject.optString("tinyapp_username");
            m1Var.field_tinyapp_path = jSONObject.optString("tinyapp_path");
            ((a3) n0.c(a3.class)).Ca().x0(m1Var.field_pref_key);
            ((a3) n0.c(a3.class)).Ca().insert(m1Var);
        }
        return m1Var;
    }

    public static z76 c(JSONObject jSONObject) {
        z76 z76Var = new z76();
        if (jSONObject != null) {
            z76Var.f415804d = jSONObject.optLong("color");
            z76Var.f415805e = jSONObject.optString("font");
            z76Var.f415806f = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
            z76Var.f415807g = jSONObject.optLong("size");
            z76Var.f415809i = jSONObject.optInt("text_attr");
            z76Var.f415810m = jSONObject.optString("view_id");
            jh5 jh5Var = new jh5();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route_info");
            if (jSONObjectOptJSONObject != null) {
                jh5Var.f402373d = jSONObjectOptJSONObject.optInt("type");
                jh5Var.f402374e = jSONObjectOptJSONObject.optString("url");
                d96 d96Var = new d96();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("tiny_app_uri");
                if (jSONObjectOptJSONObject2 != null) {
                    d96Var.f397241d = jSONObjectOptJSONObject2.optString(d4.COL_USERNAME);
                    d96Var.f397242e = jSONObjectOptJSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                    d96Var.f397243f = jSONObjectOptJSONObject2.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                    jh5Var.f402375f = d96Var;
                }
            }
            z76Var.f415808h = jh5Var;
            gc0 gc0Var = new gc0();
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("dynamic_color");
            if (jSONObjectOptJSONObject3 != null) {
                gc0Var.f399786d = jSONObjectOptJSONObject3.optLong("normal_color");
                gc0Var.f399787e = jSONObjectOptJSONObject3.optLong("dark_mode_color");
                z76Var.f415811n = gc0Var;
            }
        }
        return z76Var;
    }

    public static g86 d(JSONObject jSONObject) {
        g86 g86Var = new g86();
        if (jSONObject != null) {
            g86Var.f399720e = jSONObject.optString("view_id");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MimeTypes.BASE_TYPE_TEXT);
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    try {
                        g86Var.f399719d.add(c(jSONArrayOptJSONArray.getJSONObject(i16)));
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.NetSceneTenpayPayManager", "parseTextViewData Exception:%s", e16.getMessage());
                    }
                }
            }
        }
        return g86Var;
    }
}
