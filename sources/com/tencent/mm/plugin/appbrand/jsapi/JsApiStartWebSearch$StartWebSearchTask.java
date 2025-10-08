package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.net.URLDecoder;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0013\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0004\b\r\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0016\u00a8\u0006\u0012"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/JsApiStartWebSearch$StartWebSearchTask", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", "Landroid/os/Parcel;", "dest", "", "flags", "writeToParcel", "in", "q", "Lorg/json/JSONObject;", "data", "<init>", "(Lorg/json/JSONObject;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/ud", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiStartWebSearch$StartWebSearchTask extends MainProcessTask {
    public static final ud CREATOR = new ud(null);

    /* renamed from: f, reason: collision with root package name */
    public JSONObject f74224f;

    public JsApiStartWebSearch$StartWebSearchTask(JSONObject jSONObject) {
        this.f74224f = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        String string = in6.readString();
        JSONObject jSONObject = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStartWebSearch", "parseFromParcel " + string, null);
        try {
            jSONObject = new JSONObject(string);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiStartWebSearch", e16, "parseFromParcel", new Object[0]);
        }
        this.f74224f = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        boolean z16;
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStartWebSearch", "runInMainProcess " + this.f74224f, null);
        JSONObject jSONObject = this.f74224f;
        if (jSONObject != null) {
            if (jSONObject.optInt("actionType") == 6) {
                ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).ga(jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 53), jSONObject.optInt("subScene", 5), com.tencent.mm.sdk.platformtools.a3.f181960a);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStartWebSearch", "[startWebSearch] data = " + this.f74224f, null);
            JSONObject jSONObject2 = this.f74224f;
            String strOptString = jSONObject2 != null ? jSONObject2.optString("query") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            JSONObject jSONObject3 = this.f74224f;
            Integer numValueOf = jSONObject3 != null ? Integer.valueOf(jSONObject3.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) : null;
            JSONObject jSONObject4 = this.f74224f;
            Integer numValueOf2 = jSONObject4 != null ? Integer.valueOf(jSONObject4.optInt("type")) : null;
            JSONObject jSONObject5 = this.f74224f;
            String strOptString2 = jSONObject5 != null ? jSONObject5.optString("sessionId") : null;
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            JSONObject jSONObject6 = this.f74224f;
            if (jSONObject6 != null) {
                jSONObject6.optString("searchId");
            }
            JSONObject jSONObject7 = this.f74224f;
            if (jSONObject7 != null) {
                jSONObject7.optString("subSessionId");
            }
            JSONObject jSONObject8 = this.f74224f;
            Integer numValueOf3 = jSONObject8 != null ? Integer.valueOf(jSONObject8.optInt("ftsNeedHideKeyBoard", 0)) : null;
            JSONObject jSONObject9 = this.f74224f;
            String strOptString3 = jSONObject9 != null ? jSONObject9.optString("extParams") : null;
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            JSONObject jSONObject10 = this.f74224f;
            String strOptString4 = jSONObject10 != null ? jSONObject10.optString("searchPlaceHolder") : null;
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            JSONObject jSONObject11 = this.f74224f;
            Integer numValueOf4 = jSONObject11 != null ? Integer.valueOf(jSONObject11.optInt("isHomePage", 0)) : null;
            JSONObject jSONObject12 = this.f74224f;
            boolean zOptBoolean2 = jSONObject12 != null ? jSONObject12.optBoolean("needPreGet", false) : false;
            JSONObject jSONObject13 = this.f74224f;
            boolean zOptBoolean3 = jSONObject13 != null ? jSONObject13.optBoolean("enableRestoreEducatePage", false) : false;
            JSONObject jSONObject14 = this.f74224f;
            String strOptString5 = jSONObject14 != null ? jSONObject14.optString("forceUseThemeMode", "") : null;
            if (strOptString5 == null) {
                strOptString5 = "";
            }
            JSONObject jSONObject15 = this.f74224f;
            JSONObject jSONObjectOptJSONObject2 = jSONObject15 != null ? jSONObject15.optJSONObject("customNavBarParams") : null;
            if (jSONObjectOptJSONObject2 != null) {
                z16 = false;
                zOptBoolean = jSONObjectOptJSONObject2.optBoolean("hideSearchBar", false);
            } else {
                z16 = false;
                zOptBoolean = false;
            }
            boolean zOptBoolean4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("hideNavBar", z16) : false;
            String strOptString6 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("nativeConfig")) == null) ? null : jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (strOptString6 == null) {
                strOptString6 = "";
            }
            boolean z17 = zOptBoolean2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStartWebSearch", "[startWebSearch] startWebSearch queryStr: " + strOptString + ", scene: " + numValueOf + ", type = " + numValueOf2 + ", ftsNeedKeyboard = " + numValueOf3, null);
            mh4.d2 d2Var = new mh4.d2();
            d2Var.f305098x = URLDecoder.decode(strOptString3, rv.f32703b);
            d2Var.f305075a = com.tencent.mm.sdk.platformtools.a3.f181960a;
            d2Var.f305076b = numValueOf != null ? numValueOf.intValue() : 0;
            d2Var.f305078d = strOptString;
            d2Var.f305077c = numValueOf2 != null ? numValueOf2.intValue() : 0;
            d2Var.f305079e = strOptString2;
            d2Var.f305080f = numValueOf4 != null && numValueOf4.intValue() == 1;
            d2Var.f305085k = zOptBoolean3;
            d2Var.f305086l = strOptString5;
            d2Var.f305082h = true;
            d2Var.f305083i = zOptBoolean;
            d2Var.f305084j = zOptBoolean4;
            d2Var.f305091q = strOptString6;
            if ((numValueOf3 != null && numValueOf3.intValue() == 1) || (numValueOf3 != null && numValueOf3.intValue() == 2)) {
                d2Var.A = numValueOf3 != null && numValueOf3.intValue() == 1;
            }
            d2Var.f305095u = false;
            d2Var.f305089o = is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.aaw);
            d2Var.f305090p = false;
            d2Var.f305100z = strOptString4;
            d2Var.f305097w = z17;
            ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        String string;
        kotlin.jvm.internal.o.g(dest, "dest");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStartWebSearch", "writeToParcel " + this.f74224f, null);
        JSONObject jSONObject = this.f74224f;
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "{}";
        }
        dest.writeString(string);
    }

    public JsApiStartWebSearch$StartWebSearchTask(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        q(in6);
    }
}
