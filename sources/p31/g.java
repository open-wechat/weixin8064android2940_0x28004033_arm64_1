package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ h f324000a;

    public g(h hVar) {
        this.f324000a = hVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        h hVar = this.f324000a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                hVar.f324004e.a(0, 0, "ok", jSONObject);
            } else {
                hVar.f324004e.a(1, iOptInt, String.format("remux failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            hVar.f324004e.a(1, -1, "remux error: " + e16.getMessage(), new JSONObject());
        } catch (Exception e17) {
            hVar.f324004e.a(1, -1, "remux error: " + e17.getMessage(), new JSONObject());
        }
    }
}
