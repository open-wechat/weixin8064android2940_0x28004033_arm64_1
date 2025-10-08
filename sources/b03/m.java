package b03;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/m;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class m extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String liteAppId, JSONObject data, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        kotlin.jvm.internal.o.g(data, "data");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, data.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
            jSONObject.put("tipsWording", jSONObject2);
            try {
                f5 f5Var = (f5) n0.c(f5.class);
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((w6) f5Var).cb(context, null, jSONObject.toString(), true, new l(this));
            } catch (Exception e16) {
                this.f134947f.a("fail");
                m2.n("LiteAppJsApiOpenFinderCreateContactHalfVC", e16, "", new Object[0]);
            }
        } catch (JSONException e17) {
            this.f134947f.a("fail");
            m2.n("LiteAppJsApiOpenFinderCreateContactHalfVC", e17, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
