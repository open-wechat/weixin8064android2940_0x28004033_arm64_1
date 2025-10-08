package p31;

import com.hilive.mediasdk.MediaSdk;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i0 implements MediaSdk.MediaCallbacker {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f324009a;

    public i0(j0 j0Var) {
        this.f324009a = j0Var;
    }

    @Override // com.hilive.mediasdk.MediaSdk.MediaCallbacker
    public void onResult(byte[] bArr) {
        j0 j0Var = this.f324009a;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            k0 k0Var = new k0(j0Var.f324015f);
            k0Var.f324017a = jSONObject.optLong("duration", 0L);
            k0Var.f324018b = jSONObject.optLong("size", 0L);
            m2.j("MicroMsg.GameRecorderMgr", "hy: duration is %d, size is %d", Long.valueOf(k0Var.f324017a), Long.valueOf(k0Var.f324018b));
            j0Var.f324014e.a(0, 0, "ok", k0Var);
        } catch (JSONException e16) {
            j0Var.f324014e.a(1, -1, "analysis error: " + e16.getMessage(), null);
        } catch (Exception e17) {
            j0Var.f324014e.a(1, -1, "analysis error: " + e17.getMessage(), null);
        }
    }
}
