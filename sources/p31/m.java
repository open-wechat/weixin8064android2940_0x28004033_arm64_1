package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class m implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ n f324022a;

    public m(n nVar) {
        this.f324022a = nVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        n nVar = this.f324022a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                nVar.f324027e.a(0, 0, "ok", jSONObject);
            } else {
                nVar.f324027e.a(1, iOptInt, String.format("editorCreateTrack failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            nVar.f324027e.a(1, -1, "editorCreateTrack error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            nVar.f324027e.a(1, -1, "editorCreateTrack error: " + e17.getMessage(), null);
        }
    }
}
