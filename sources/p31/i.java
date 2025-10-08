package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ j f324008a;

    public i(j jVar) {
        this.f324008a = jVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        j jVar = this.f324008a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                jVar.f324011e.a(0, 0, "ok", jSONObject);
            } else {
                jVar.f324011e.a(1, iOptInt, String.format("editorCreate failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            jVar.f324011e.a(1, -1, "editorCreate error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            jVar.f324011e.a(1, -1, "editorCreate error: " + e17.getMessage(), null);
        }
    }
}
