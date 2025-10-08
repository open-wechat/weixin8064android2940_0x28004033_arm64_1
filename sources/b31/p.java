package b31;

import com.tencent.luggage.sdk.jsapi.component.service.z;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p extends c0 {
    public p() {
        super(a.class);
    }

    public MBRuntime R0() {
        z zVar = this.L;
        if (zVar instanceof a) {
            return ((a) zVar).y();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.c0, com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.d0
    public void W(JSONObject jSONObject) throws JSONException {
        super.W(jSONObject);
        z zVar = this.L;
        if (zVar instanceof a) {
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = ((a) zVar).M;
            b0(jSONObject, "isSnapshoting", Boolean.FALSE);
            if (wxaPkgV8SnapshotInfo != null) {
                b0(jSONObject, "snapshotMetaInfo", wxaPkgV8SnapshotInfo.f85425p);
            }
        }
    }
}
