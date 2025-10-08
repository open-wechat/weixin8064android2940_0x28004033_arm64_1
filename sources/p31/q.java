package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class q implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ r f324043a;

    public q(r rVar) {
        this.f324043a = rVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        r rVar = this.f324043a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                rVar.f324053e.a(0, 0, "ok", jSONObject);
            } else {
                rVar.f324053e.a(1, iOptInt, String.format("editorRemoveTrack failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            rVar.f324053e.a(1, -1, "editorRemoveTrack error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            rVar.f324053e.a(1, -1, "editorRemoveTrack error: " + e17.getMessage(), null);
        }
    }
}
