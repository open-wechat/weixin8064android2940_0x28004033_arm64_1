package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class u implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ v f324068a;

    public u(v vVar) {
        this.f324068a = vVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        v vVar = this.f324068a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                vVar.f324070e.a(0, 0, "ok", jSONObject);
            } else {
                vVar.f324070e.a(1, iOptInt, String.format("editorRemove failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            vVar.f324070e.a(1, -1, "editorRemove error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            vVar.f324070e.a(1, -1, "editorRemove error: " + e17.getMessage(), null);
        }
    }
}
