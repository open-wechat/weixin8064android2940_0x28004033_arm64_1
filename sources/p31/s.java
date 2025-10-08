package p31;

import com.hilive.mediasdk.MediaSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class s implements MediaSdk.MediaCallbacker {

    /* renamed from: a */
    public final /* synthetic */ t f324055a;

    public s(t tVar) {
        this.f324055a = tVar;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        t tVar = this.f324055a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            int iOptInt = jSONObject.optInt("errCode", 601);
            if (iOptInt == 0) {
                tVar.f324066e.a(0, 0, "ok", jSONObject);
            } else {
                tVar.f324066e.a(1, iOptInt, String.format("editorExport failed!: errCode: %d", Integer.valueOf(iOptInt)), jSONObject);
            }
        } catch (JSONException e16) {
            tVar.f324066e.a(1, -1, "editorExport error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            tVar.f324066e.a(1, -1, "editorExport error: " + e17.getMessage(), null);
        }
    }
}
