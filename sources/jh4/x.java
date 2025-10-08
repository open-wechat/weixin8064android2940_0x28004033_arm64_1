package jh4;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.m0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class x extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y context) {
        super("wxVideoPrefetcher", context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @JavascriptInterface
    public final void cacheVideo(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        ((m0) ((y) this.f280076b)).getClass();
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.q qVar = com.tencent.mm.plugin.brandservice.ui.timeline.preload.q.f89041a;
        try {
            g0.INSTANCE.idkeyStat(1379L, 51L, 1L, false);
            lf0.e eVar = new lf0.e(data);
            int length = eVar.length();
            for (int i16 = 0; i16 < length; i16++) {
                lf0.g jSONObject = eVar.getJSONObject(i16);
                String strOptString = jSONObject.optString("url");
                long jOptLong = jSONObject.optLong("position");
                int iOptInt = jSONObject.optInt("preloadType");
                long jOptLong2 = jSONObject.optLong("length");
                if (jOptLong2 > 10485760) {
                    jOptLong2 = 10485760;
                }
                int iOptInt2 = jSONObject.optInt("videoType", 0);
                if (jOptLong2 < 512000) {
                    jOptLong2 = 512000;
                }
                if (x8.K0(strOptString)) {
                    m2.s("MicroMsg.BizVideoPreloadLogic", "cacheVideo url is null", null);
                    return;
                }
                String str = t3.b() ? z9.f182649a : z9.f182651c;
                if (iOptInt != 0) {
                    str = z9.f182654f;
                }
                String str2 = str;
                kotlin.jvm.internal.o.d(str2);
                kotlin.jvm.internal.o.d(strOptString);
                qVar.b(str2, strOptString, jOptLong, jOptLong2, iOptInt2);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.BizVideoPreloadLogic", "cacheVideo ex " + e16.getMessage(), null);
        }
    }
}
