package ts2;

import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import mh4.i2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.a2;
import tb0.v0;

/* loaded from: classes9.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f366809a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f366810b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f366811c;

    /* renamed from: d, reason: collision with root package name */
    public final List f366812d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final List f366813e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean f366814f;

    public h() {
        this.f366809a = false;
        this.f366810b = false;
        this.f366811c = false;
        this.f366814f = false;
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONObject jSONObjectD = i2.d("globalSearchInput");
        this.f366809a = jSONObjectD.optInt("AIMergeSearch", 0) > 0;
        this.f366810b = jSONObjectD.optInt("hideSearchBar", 0) > 0;
        this.f366811c = jSONObjectD.optInt("hideNavBar", 0) > 0;
        jSONObjectD.optInt("newBtnMode", 0);
        try {
            JSONObject jSONObject = new JSONObject(jSONObjectD.optString("largeInputOption", ""));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("checkboxes");
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject != null) {
                        g gVar = new g();
                        gVar.f366806a = jSONObjectOptJSONObject.optString("key", "");
                        gVar.f366807b = jSONObjectOptJSONObject.optString(MimeTypes.BASE_TYPE_TEXT, "");
                        if (!x8.K0(gVar.f366806a) && !x8.K0(gVar.f366807b)) {
                            this.f366812d.add(gVar);
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("actionbuttons");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i17);
                    if (jSONObjectOptJSONObject2 != null) {
                        f fVar = new f();
                        List list = fVar.f366805f;
                        fVar.f366800a = jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                        fVar.f366801b = jSONObjectOptJSONObject2.optString("type", "");
                        fVar.f366802c = jSONObjectOptJSONObject2.optString("iconName", "");
                        fVar.f366803d = jSONObjectOptJSONObject2.optLong("timeout", 3L);
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("menus");
                        if (jSONArrayOptJSONArray3 != null) {
                            for (int i18 = 0; i18 < jSONArrayOptJSONArray3.length(); i18++) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i18);
                                if (jSONObjectOptJSONObject3 != null) {
                                    i iVar = new i();
                                    iVar.f366815a = jSONObjectOptJSONObject3.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                                    iVar.f366816b = jSONObjectOptJSONObject3.optString("type", "");
                                    iVar.f366818d = jSONObjectOptJSONObject3.optString("liteAppId", "");
                                    iVar.f366817c = jSONObjectOptJSONObject3.optString("liteAppPath", "");
                                    iVar.f366821g = jSONObjectOptJSONObject3.optString("minVersion", "");
                                    iVar.f366820f = jSONObjectOptJSONObject3.optBoolean("isTransparent", false);
                                    iVar.f366819e = jSONObjectOptJSONObject3.optJSONObject("liteAppQuery");
                                    if (!x8.K0(iVar.f366815a) && !x8.K0(iVar.f366816b) && !x8.K0(iVar.f366818d) && !x8.K0(iVar.f366817c) && !x8.K0(iVar.f366821g)) {
                                        if (fVar.f366804e == null) {
                                            fVar.f366804e = iVar;
                                        }
                                        ((ArrayList) list).add(iVar);
                                    }
                                }
                            }
                        }
                        if (!x8.K0(fVar.f366800a) && !x8.K0(fVar.f366801b) && !x8.K0(fVar.f366802c) && !((ArrayList) list).isEmpty()) {
                            this.f366813e.add(fVar);
                        }
                    }
                }
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.FTSGlobalSearchInputConfig", e16, "", new Object[0]);
        }
        this.f366814f = true;
    }
}
