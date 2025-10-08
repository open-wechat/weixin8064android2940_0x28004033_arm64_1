package p61;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.n6;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiOperateRecentUsageList$Companion$Parameter;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiOperateRecentUsageList$Companion$Result;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lp61/o;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiOperateRecentUsageList$Companion$Parameter;", "Lcom/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiOperateRecentUsageList$Companion$Result;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class o implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiOperateRecentUsageList$Companion$Parameter jsApiOperateRecentUsageList$Companion$Parameter = (JsApiOperateRecentUsageList$Companion$Parameter) obj;
        if (jsApiOperateRecentUsageList$Companion$Parameter == null || rVar == null) {
            return;
        }
        int iOrdinal = jsApiOperateRecentUsageList$Companion$Parameter.f77993d.ordinal();
        String str = jsApiOperateRecentUsageList$Companion$Parameter.f77994e;
        int i16 = jsApiOperateRecentUsageList$Companion$Parameter.f77996g;
        if (iOrdinal == 0) {
            StringBuilder sb6 = new StringBuilder("REMOVE_FROM_RECENT_USAGE_LIST  appId=");
            String str2 = jsApiOperateRecentUsageList$Companion$Parameter.f77995f;
            sb6.append(str2);
            sb6.append("  versionType=");
            sb6.append(i16);
            m2.j("MicroMsg.operateRecentUsageList", sb6.toString(), null);
            n6.a(str, str2, i16, null);
            rVar.a(JsApiOperateRecentUsageList$Companion$Result.f77997g);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            m2.j("MicroMsg.operateRecentUsageList", "REMOVE_FROM_MY_COLLECTION username=" + str + "  versionType=" + i16, null);
            if (((w2) h9.Ma(w2.class)).O0(str, i16, true)) {
                rVar.a(JsApiOperateRecentUsageList$Companion$Result.f77997g);
                return;
            } else {
                rVar.a(JsApiOperateRecentUsageList$Companion$Result.f77998h);
                return;
            }
        }
        m2.j("MicroMsg.operateRecentUsageList", "ADD_TO_MY_COLLECTION   username=" + str + "  versionType=" + i16, null);
        int iE0 = ((w2) h9.Ma(w2.class)).e0(str, i16, true);
        if (iE0 == -3) {
            rVar.a(new JsApiOperateRecentUsageList$Companion$Result(false, l.f324594h, "action be blocked"));
            return;
        }
        if (iE0 == -2) {
            rVar.a(new JsApiOperateRecentUsageList$Companion$Result(false, l.f324593g, "star app's count reached maximum limit"));
            return;
        }
        if (iE0 == -1) {
            rVar.a(JsApiOperateRecentUsageList$Companion$Result.f77998h);
        } else if (iE0 != 0) {
            rVar.a(JsApiOperateRecentUsageList$Companion$Result.f77998h);
        } else {
            rVar.a(JsApiOperateRecentUsageList$Companion$Result.f77997g);
        }
    }
}
