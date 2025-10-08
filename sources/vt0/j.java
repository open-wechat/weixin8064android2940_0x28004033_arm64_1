package vt0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final List f385979d;

    /* renamed from: e, reason: collision with root package name */
    public final JSONObject f385980e;

    public j(List personalCreatorExtraDataList, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(personalCreatorExtraDataList, "personalCreatorExtraDataList");
        this.f385979d = personalCreatorExtraDataList;
        this.f385980e = jSONObject;
    }

    @Override // j11.p0
    public String a() throws JSONException {
        String string;
        try {
            JSONArray jSONArray = new JSONArray();
            for (v0 v0Var : this.f385979d) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mimeType", v0Var.f385997a);
                jSONObject.put("imagePath", v0Var.f385998b);
                jSONObject.put("imageWidth", v0Var.f385999c);
                jSONObject.put("imageHeight", v0Var.f386000d);
                jSONObject.put("isLivePhoto", v0Var.f386001e);
                jSONObject.put("livePhotoVideoPath", v0Var.f386002f);
                jSONObject.put("imageName", v0Var.f386003g);
                jSONObject.put("imageSize", v0Var.f386004h);
                jSONObject.put("livePhotoFileName", v0Var.f386005i);
                jSONObject.put("livePhotoFileSize", v0Var.f386006j);
                jSONObject.put("latitude", v0Var.f386007k);
                jSONObject.put("longitude", v0Var.f386008l);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = this.f385980e;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("personalCenterPublishPic", jSONArray);
            string = jSONObject2.toString();
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandProfileNativeExtraData", "toJsonString fail since " + e16, null);
            string = "{}";
        }
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    @Override // j11.p0
    public j11.o0 creator() {
        return new k();
    }
}
