package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class d implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f370224a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f370225b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f370226c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f370227d;

    public d(h hVar, c0 c0Var, int i16, JSONObject jSONObject) {
        this.f370227d = hVar;
        this.f370224a = c0Var;
        this.f370225b = i16;
        this.f370226c = jSONObject;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject jSONObject2 = this.f370226c;
        int i18 = this.f370225b;
        h hVar = this.f370227d;
        c0 c0Var = this.f370224a;
        try {
            if (i17 != 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("errCode", i17);
                jSONObject3.put("errMsg", hVar.k() + ":fail:" + str);
                m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "editForMediaSdk result, %s", jSONObject3.toString());
                c0Var.a(i18, jSONObject3.toString());
            } else {
                jSONObject2.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, jSONObject.optString("wxaFilePath", ""));
                hVar.J(c0Var, jSONObject2, new c(this));
            }
        } catch (JSONException e16) {
            c0Var.a(i18, hVar.o(String.format("fail: editForMediaSdk format result failed, %s", e16.getMessage())));
        }
    }
}
