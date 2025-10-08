package p61;

import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Parameter;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Result;
import com.tencent.wcdb.core.Database;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lp61/f;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiGetRecentUsageList$Companion$Parameter;", "Lcom/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiGetRecentUsageList$Companion$Result;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
public final class f implements com.tencent.mm.ipcinvoker.i<JsApiGetRecentUsageList$Companion$Parameter, JsApiGetRecentUsageList$Companion$Result> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiGetRecentUsageList$Companion$Parameter jsApiGetRecentUsageList$Companion$Parameter = (JsApiGetRecentUsageList$Companion$Parameter) obj;
        if (jsApiGetRecentUsageList$Companion$Parameter == null || rVar == null) {
            return;
        }
        c cVar = new c(jsApiGetRecentUsageList$Companion$Parameter, rVar, this);
        e eVar = new e(jsApiGetRecentUsageList$Companion$Parameter, cVar, rVar);
        long j16 = jsApiGetRecentUsageList$Companion$Parameter.f77988e;
        if (0 != j16) {
            eVar.invoke(Boolean.FALSE, Long.valueOf(j16));
        } else {
            cVar.invoke(Long.valueOf(Database.DictDefaultMatchValue));
            eVar.invoke(Boolean.TRUE, Long.valueOf(Database.DictDefaultMatchValue));
        }
    }
}
