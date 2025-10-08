package k61;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.report.quality.x;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import fd.b0;
import hd.p;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "getGamePerformance";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        QualitySessionRuntime qualitySessionRuntimeB;
        fg.a aVar;
        t8 t8Var = (t8) lVar;
        if (t8Var == null || (qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(t8Var.getAppId(), true)) == null) {
            return;
        }
        int i17 = b0.INST.h().f227805a;
        int i18 = i17 - qualitySessionRuntimeB.f83060x;
        MagicBrush magicBrushY = ((hd.a) ((p) ((c0) qualitySessionRuntimeB.f83052p.f70473p).H0(p.class))).y();
        fg.h hVar = magicBrushY.f30024h;
        synchronized (hVar.f228814a) {
            aVar = hVar.f228816c;
        }
        float f16 = aVar.f228768a;
        fg.f fVarA = magicBrushY.f30024h.a();
        int i19 = fVarA.f228800c;
        int i26 = fVarA.f228801d;
        float f17 = fVarA.f228802e * 10000;
        int iRound = (int) Math.round(x.INST.f83296d.b());
        HashMap map = new HashMap();
        map.put("cpu", String.valueOf(iRound));
        map.put("memory", String.valueOf(i17));
        map.put("memoryDiff", String.valueOf(i18));
        map.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, String.valueOf(f16));
        map.put("jank", String.valueOf(i19));
        map.put("bigJank", String.valueOf(i26));
        map.put("stutter", String.valueOf(f17));
        m2.j("MicroMsg.JsApiGetGamePerformance", "jMap:" + map, null);
        t8Var.a(i16, r("ok", map));
    }
}
