package p31;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f324013d;

    /* renamed from: e */
    public final /* synthetic */ t0 f324014e;

    /* renamed from: f */
    public final /* synthetic */ q0 f324015f;

    public j0(q0 q0Var, String str, t0 t0Var) {
        this.f324015f = q0Var;
        this.f324013d = str;
        this.f324014e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String str = this.f324013d;
        t0 t0Var = this.f324014e;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: requestAnalyze %s", str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str);
            this.f324015f.f324048c.analysis(jSONObject.toString().getBytes(), new i0(this));
        } catch (JSONException e16) {
            t0Var.a(1, -1, "analysis error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            t0Var.a(1, -1, "analysis error: " + e17.getMessage(), null);
        }
    }
}
