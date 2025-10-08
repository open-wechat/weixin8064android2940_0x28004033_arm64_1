package vh4;

import com.tencent.mm.plugin.websearch.jsapi.OpenWXSearchHalfPageJSApi$RequestParams;
import com.tencent.mm.plugin.websearch.jsapi.OpenWXSearchHalfPageJSApi$ResponseWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.Metadata;
import mh4.l2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lvh4/q;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/websearch/jsapi/OpenWXSearchHalfPageJSApi$RequestParams;", "Lcom/tencent/mm/plugin/websearch/jsapi/OpenWXSearchHalfPageJSApi$ResponseWrapper;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class q implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        OpenWXSearchHalfPageJSApi$RequestParams requestParams = (OpenWXSearchHalfPageJSApi$RequestParams) obj;
        kotlin.jvm.internal.o.g(requestParams, "requestParams");
        StringBuilder sb6 = new StringBuilder("start GenFTSParamsTask ");
        int i16 = requestParams.f171551d;
        sb6.append(i16);
        sb6.append(", ");
        int i17 = requestParams.f171552e;
        sb6.append(i17);
        m2.j("MicroMsg.WebSearch.OpenWXSearchHalfPageJSApi", sb6.toString(), null);
        Map mapB = l2.b(i16, true, i17);
        if (rVar != null) {
            rVar.a(new OpenWXSearchHalfPageJSApi$ResponseWrapper(mapB));
        }
    }
}
