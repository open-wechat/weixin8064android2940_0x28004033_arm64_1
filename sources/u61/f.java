package u61;

import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;
import p31.k0;
import p31.t0;

/* loaded from: classes6.dex */
public class f implements t0 {

    /* renamed from: a */
    public final /* synthetic */ String f370230a;

    /* renamed from: b */
    public final /* synthetic */ String f370231b;

    /* renamed from: c */
    public final /* synthetic */ int f370232c;

    /* renamed from: d */
    public final /* synthetic */ g f370233d;

    public f(g gVar, String str, String str2, int i16) {
        this.f370233d = gVar;
        this.f370230a = str;
        this.f370231b = str2;
        this.f370232c = i16;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        k0 k0Var = (k0) obj;
        g gVar = this.f370233d;
        try {
            if (i17 != 0) {
                gVar.f370235b.a(i16, i17, str, new JSONObject());
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.f370230a);
                jSONObject.put("thumbPath", this.f370231b);
                jSONObject.put("chosenId", this.f370232c);
                jSONObject.put("duration", k0Var.f324017a);
                jSONObject.put("size", k0Var.f324018b);
                gVar.f370235b.a(0, 0, "ok", jSONObject);
            }
        } catch (JSONException e16) {
            gVar.f370235b.a(1, -1, e16.getMessage(), new JSONObject());
        }
    }
}
