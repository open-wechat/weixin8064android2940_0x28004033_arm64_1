package m94;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.x2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import rj1.f0;
import rn0.f1;
import rn0.q0;
import sj1.u;
import yt.q2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/p;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class p extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String str2;
        boolean z17;
        Intent intent;
        StringBuilder sb6 = new StringBuilder("startSearchItemDetailPage : ");
        sb6.append(jSONObject != null ? jSONObject.toString() : null);
        String str3 = "MicroMsg.LiteAppJsApiStartSearchItemDetailPage";
        m2.j("MicroMsg.LiteAppJsApiStartSearchItemDetailPage", sb6.toString(), null);
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("jumpUrl", "");
            String strOptString2 = jSONObject.optString("publishId", "");
            Intent intent2 = new Intent();
            intent2.putExtra("KPublisherId", strOptString2);
            intent2.putExtra("srcUsername", jSONObject.optString("srcUserName"));
            intent2.putExtra("geta8key_scene", 64);
            int iOptInt = jSONObject.optInt("openScene", 10000);
            int iOptInt2 = jSONObject.optInt("subScene", -1);
            int iOptInt3 = jSONObject.optInt("itemType", -1);
            intent2.putExtra(x2.f199141j, iOptInt3);
            intent2.putExtra("KWebPrefetcherId", jSONObject.optString("prefetchId", ""));
            u uVar = (u) j1.s(u.class);
            int iCurrentTimeMillis = ((int) System.currentTimeMillis()) / 1000;
            ((f0) uVar).getClass();
            String strA = rn0.f0.a(strOptString, iOptInt, iOptInt2, iCurrentTimeMillis);
            intent2.putExtra("rawUrl", strA);
            m2.j("MicroMsg.LiteAppJsApiStartSearchItemDetailPage", "jump url = %s, publishId = %s", strA, strOptString2);
            if (iOptInt3 == 5) {
                try {
                    Bundle bundle = new Bundle();
                    try {
                        ((xt.i) ((q2) n0.c(q2.class))).getClass();
                        f1 f1Var = new f1();
                        f1Var.f347360m = jSONObject.optString("srcUserName");
                        f1Var.f347361n = jSONObject.optString("srcDisplayName");
                        q0 q0Var = f1Var.f347364q;
                        q0Var.f347509e = strA;
                        q0Var.f347508d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        f1Var.f347364q.f347515n = jSONObject.optString("digest");
                        f1Var.f347364q.f347513i = jSONObject.optString("cover");
                        q0 q0Var2 = f1Var.f347364q;
                        q0Var2.f347516o = iOptInt3;
                        str2 = "MicroMsg.LiteAppJsApiStartSearchItemDetailPage";
                        try {
                            q0Var2.f347512h = jSONObject.optInt("pubTime");
                            f1Var.f347364q.f347519q = jSONObject.optInt("duration");
                            f1Var.f347364q.E = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
                            f1Var.f347364q.F = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
                            f1Var.f347364q.G = jSONObject.optString(TPReportKeys.Common.COMMON_VID);
                            f1Var.b(bundle);
                            intent2.putExtras(bundle);
                            z17 = true;
                        } catch (Exception e16) {
                            e = e16;
                            str3 = str2;
                            m2.n(str3, e, "reportSearchRealTimeReport", new Object[0]);
                            this.f134947f.a("Error");
                            return;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        str2 = "MicroMsg.LiteAppJsApiStartSearchItemDetailPage";
                        str3 = str2;
                        m2.n(str3, e, "reportSearchRealTimeReport", new Object[0]);
                        this.f134947f.a("Error");
                        return;
                    }
                } catch (Exception e18) {
                    e = e18;
                    m2.n(str3, e, "reportSearchRealTimeReport", new Object[0]);
                    this.f134947f.a("Error");
                    return;
                }
            } else {
                str2 = "MicroMsg.LiteAppJsApiStartSearchItemDetailPage";
                z17 = false;
            }
            str3 = str2;
            m2.j(str3, "openScene:%s, subScene:%s, itemType:%s", Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt3));
            ((f0) ((u) j1.s(u.class))).getClass();
            if (p1.e(7)) {
                boolean z18 = z17;
                intent = intent2;
                if (((f0) ((u) j1.s(u.class))).M(c(), strA, iOptInt3, z18, iOptInt, iOptInt2, intent)) {
                    m2.j(str3, "startSearchItemDetailPage jump to TmplWebview", null);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("retCode", 0);
                this.f134947f.d(jSONObject2, false);
            }
            intent = intent2;
            m2.j(str3, "startSearchItemDetailPage jump to WebViewUI", null);
            oq4.l.j(c(), "webview", ".ui.tools.WebViewUI", intent, null);
            JSONObject jSONObject22 = new JSONObject();
            jSONObject22.put("retCode", 0);
            this.f134947f.d(jSONObject22, false);
        } catch (Exception e19) {
            e = e19;
        }
    }
}
