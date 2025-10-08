package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class k implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ l f324016a;

    public k(l lVar) {
        this.f324016a = lVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        l lVar = this.f324016a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                lVar.f324020e.a(0, 0, "ok", jSONObject);
            } else {
                lVar.f324020e.a(1, iOptInt, String.format("editorGetTrack failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            lVar.f324020e.a(1, -1, "editorGetTrack error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            lVar.f324020e.a(1, -1, "editorGetTrack error: " + e17.getMessage(), null);
        }
    }
}
