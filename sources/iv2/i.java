package iv2;

import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.sdk.platformtools.m2;
import gx.v1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        long jOptLong = jSONObject.optLong("download_id");
        if (jOptLong <= 0) {
            m2.e("LiteAppJsApiCancelDownloadTask", "fail, invalid downloadId = " + jOptLong, null);
            this.f134947f.a("invalid_downloadid");
            return;
        }
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        if (r0.i().t(jOptLong) > 0) {
            this.f134947f.b();
        } else {
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
