package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 8;
    public static final String NAME = "setNavigationBarTitle";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (!jSONObject.has(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        g1 g1Var = new g1(this, yVar, i16, jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        if ((yVar instanceof p5) || !yVar.getRuntime().o1()) {
            g1Var.run();
        } else {
            yVar.getRuntime().e1(g1Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
