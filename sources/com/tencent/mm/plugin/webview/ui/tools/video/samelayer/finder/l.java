package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import kotlin.Metadata;
import org.json.JSONObject;
import pp2.f5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/l;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class l implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        IPCVoid iPCVoid = IPCVoid.f64407d;
        if (iPCString != null) {
            String str = iPCString.f64406d;
            if (!(str == null || str.length() == 0)) {
                try {
                    JSONObject jSONObject = new JSONObject(iPCString.f64406d);
                    String strOptString = jSONObject.optString("data");
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    if (jSONObject.has("isLike")) {
                        ((w6) ((f5) n0.c(f5.class))).rf(strOptString, 184, jSONObject.optBoolean("isLike", false));
                    }
                    if (jSONObject.has("isFav")) {
                        ((w6) ((f5) n0.c(f5.class))).Mb(strOptString, 184, jSONObject.optBoolean("isFav", false));
                    }
                    if (rVar != null) {
                        rVar.a(iPCVoid);
                        return;
                    }
                    return;
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebViewVideoFinderActionHandler", e16, "operateFinderVideo exception", new Object[0]);
                    if (rVar != null) {
                        rVar.a(iPCVoid);
                        return;
                    }
                    return;
                }
            }
        }
        m2.e("MicroMsg.WebViewVideoFinderActionHandler", "operateFinderVideo data invalid", null);
        if (rVar != null) {
            rVar.a(iPCVoid);
        }
    }
}
