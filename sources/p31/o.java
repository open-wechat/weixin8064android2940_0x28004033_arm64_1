package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ p f324032a;

    public o(p pVar) {
        this.f324032a = pVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        p pVar = this.f324032a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                pVar.f324039e.a(0, 0, "ok", jSONObject);
            } else {
                pVar.f324039e.a(1, iOptInt, String.format("editorUpdateTrack failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            pVar.f324039e.a(1, -1, "editorUpdateTrack error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            pVar.f324039e.a(1, -1, "editorUpdateTrack error: " + e17.getMessage(), null);
        }
    }
}
