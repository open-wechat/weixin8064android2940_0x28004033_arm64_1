package qk1;

import android.content.Context;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.d;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.plugin.webview.luggage.jsapi.q5;
import com.tencent.mm.plugin.webview.luggage.jsapi.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;
import lh4.k;
import lh4.y;
import org.json.JSONObject;
import ph5.b0;
import wk5.c;

/* loaded from: classes6.dex */
public final class b extends r5 {
    @Override // zc.c
    public String b() {
        return "savePageData";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        if (bVar == null) {
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String strOptString = jSONObject.optString("pageUrl");
        o.d(strOptString);
        if (strOptString.length() == 0) {
            bVar.c("pageUrl is empty", null);
            return;
        }
        if (d.j(strOptString).length() == 0) {
            bVar.c("host invalid", null);
            return;
        }
        String strOptString2 = jSONObject.optString("content");
        o.d(strOptString2);
        if (strOptString2.length() == 0) {
            bVar.c("content is empty", null);
            return;
        }
        String strI = d.i(strOptString, false);
        k kVar = y.I;
        lh4.b bVar2 = y.N;
        p2 p2Var = p2.f89035a;
        fl1.o oVar = new fl1.o(strOptString, strI, bVar2, p2.f89037c, null, null, null, null, false, null, null, 2032, null);
        lh4.b bVar3 = oVar.f231279c;
        o.d(bVar3);
        String strI2 = w6.i(bVar3.O(oVar.d()).t(), true);
        byte[] bytes = strOptString2.getBytes(c.f393260a);
        o.f(bytes, "getBytes(...)");
        int iT = w6.T(strI2, bytes, 0, bytes.length);
        m2.j("MicroMsg.GamePrefetchJsApiSavePageData", "[game-web-prefetch] savePageData content: " + strOptString2.length() + ", targetPath: " + strI2 + ", webId: " + oVar.f231278b + ", bizId: " + oVar.d() + ", url: " + strOptString + ", ret: " + iT, null);
        if (iT != 0) {
            bVar.c("save page data error", null);
            return;
        }
        String strOptString3 = jSONObject.optString("headers");
        o.d(strOptString3);
        if (strOptString3.length() > 0) {
            JSONObject jSONObject2 = new JSONObject(strOptString3);
            Integer numValueOf = Integer.valueOf(jSONObject2.optInt("x-wx-max-cache", -1));
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                oVar.l().put("x-wx-max-cache", b0.c(String.valueOf(numValueOf.intValue())));
            }
            Integer numValueOf2 = Integer.valueOf(jSONObject2.optInt("max-age", -1));
            if (!(numValueOf2.intValue() > 0)) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                oVar.l().put("max-age", b0.c(String.valueOf(numValueOf2.intValue())));
            }
            if (jSONObject2.has("status")) {
                oVar.l().put("status", b0.c(String.valueOf(jSONObject2.optInt("status", -1))));
            } else {
                oVar.l().put("status", b0.c("200"));
            }
            oVar.z(a2.f88818g, d.j(strOptString));
        }
        bVar.a();
    }
}
