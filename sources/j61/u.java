package j61;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.jsapi.page.JsApiNavigateToWC$LaunchArgs;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lj61/u;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/appbrand/jsapi/page/JsApiNavigateToWC$LaunchArgs;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
public final class u implements com.tencent.mm.ipcinvoker.i<JsApiNavigateToWC$LaunchArgs, IPCBoolean> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiNavigateToWC$LaunchArgs jsApiNavigateToWC$LaunchArgs = (JsApiNavigateToWC$LaunchArgs) obj;
        if (jsApiNavigateToWC$LaunchArgs != null) {
            s65.a1.f(new t(jsApiNavigateToWC$LaunchArgs, rVar));
            return;
        }
        m2.s("MicroMsg.JsApiNavigateToWC", "halfRestartAppBrandImpl data is empty.", null);
        if (rVar != null) {
            rVar.a(new IPCBoolean(false));
        }
    }
}
