package u61;

import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class e implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f370228a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f370229b;

    public e(h hVar, j jVar, t0 t0Var) {
        this.f370228a = jVar;
        this.f370229b = t0Var;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        j jVar = this.f370228a;
        if (i17 == 0) {
            try {
                jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, jVar.f370238a);
                jSONObject.put("wxaFilePath", jVar.f370239b);
            } catch (JSONException e16) {
                str = e16.getMessage();
                i16 = 1;
                i17 = -1;
            }
        }
        this.f370229b.a(i16, i17, str, jSONObject);
    }
}
